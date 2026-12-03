/*
 * Copyright 2018-2026 Pavel Castornii.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.techsenger.weaverbird.repo.core;

import com.techsenger.reposium.core.MavenRepo;
import com.techsenger.toolkit.core.SingletonFactory;
import com.techsenger.weaverbird.core.api.Framework;
import com.techsenger.weaverbird.core.api.component.RepositoryConfig;
import com.techsenger.weaverbird.core.api.module.ArtifactEventListener;
import com.techsenger.weaverbird.core.api.module.DefaultModuleArtifact;
import com.techsenger.weaverbird.core.api.module.ModuleArtifact;
import com.techsenger.weaverbird.core.api.module.ModuleType;
import com.techsenger.weaverbird.core.spi.repo.RepoService;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.eclipse.aether.artifact.Artifact;
import org.eclipse.aether.artifact.DefaultArtifact;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author Pavel Castornii
 */
public class MavenRepoProvider implements RepoService {

    private static final Logger logger = LoggerFactory.getLogger(MavenRepoProvider.class);

    private static final SingletonFactory<RepoService> singletonFactory =
            new SingletonFactory<>(() -> new MavenRepoProvider());

    public static final RepoService provider() {
        return singletonFactory.singleton();
    }

    /**
     * Returns the real path of the directory a {@code file:} URL points to.
     *
     * @return the real path, or {@code null} if the URL is not a {@code file:} one or the directory does not exist.
     */
    private static Path toFilePath(String url) {
        var trimmed = url.trim();
        if (!trimmed.startsWith("file:")) {
            return null;
        }
        try {
            return toRealPath(Path.of(URI.create(trimmed))).orElse(null);
        } catch (IllegalArgumentException ex) {
            logger.warn("Invalid file URL {}", url, ex);
            return null;
        }
    }

    /**
     * Returns the real path of the directory, so the same directory reached through a link or {@code ..} is equal.
     *
     * @return the real path, or empty if the directory does not exist.
     */
    private static Optional<Path> toRealPath(Path path) {
        try {
            return Optional.of(path.toRealPath());
        } catch (IOException ex) {
            return Optional.empty();
        }
    }

    private final MavenRepo mavenRepo = new MavenRepo();

    private Framework framework;

    public MavenRepoProvider() {

    }

    @Override
    public boolean resolve(List<RepositoryConfig> repositories, ModuleArtifact artifact,
            ArtifactEventListener listener) {
        return this.resolve(repositories, List.of(artifact), listener);
    }

    @Override
    public boolean resolve(List<RepositoryConfig> repositories, List<ModuleArtifact> artifacts,
            ArtifactEventListener listener) {
        List<Artifact> rArtifacts = artifacts.stream()
                .map(d -> moduleToArtifact(d))
                .collect(Collectors.toList());
        //repositories without URL (for example, a variable was not set) are not used; order is kept.
        //a repository is local only if it is the local repository of Maven on this machine, otherwise it is remote.
        var mavenLocalRepo = MavenRepo.findLocalRepo().flatMap(MavenRepoProvider::toRealPath).orElse(null);
        Map<String, Path> localReposByName = new LinkedHashMap<>();
        Map<String, String> remoteReposByName = new LinkedHashMap<>();
        for (var repository : repositories) {
            var url = repository.getUrl();
            if (url == null || url.isBlank()) {
                logger.debug("Repository {} has no URL and is skipped", repository.getName());
            } else if (mavenLocalRepo != null && mavenLocalRepo.equals(toFilePath(url))) {
                localReposByName.put(repository.getName(), mavenLocalRepo);
            } else {
                remoteReposByName.put(repository.getName(), url);
            }
        }
        var checksumEnabled = framework.getSettings().isRepoChecksumEnabled();
        var targetRepo = framework.getPathManager().getRepositoryDirectory();
        return mavenRepo.resolve(targetRepo, localReposByName, remoteReposByName, checksumEnabled, rArtifacts,
                createListener(listener));
    }

    @Override
    public List<ModuleArtifact> scanRepo() throws IOException {
        var targetRepo = framework.getPathManager().getRepositoryDirectory();
        return mavenRepo.scanRepo(targetRepo)
                .stream()
                .map(a -> artifactToModule(a))
                .collect(Collectors.toList());
    }

    @Override
    public boolean unresolve(ModuleArtifact artifact, ArtifactEventListener listener) {
        return this.unresolve(List.of(artifact), listener);
    }

    @Override
    public boolean unresolve(List<ModuleArtifact> artifacts, ArtifactEventListener listener) {
        var targetRepo = framework.getPathManager().getRepositoryDirectory();
        List<Artifact> rArtifacts = artifacts.stream()
                .map(d -> moduleToArtifact(d))
                .collect(Collectors.toList());
        return mavenRepo.unresolve(targetRepo, rArtifacts, createListener(listener));
    }

    void setFramework(Framework framework) {
        this.framework = framework;
    }

    private Artifact moduleToArtifact(ModuleArtifact artifact) {
        return new DefaultArtifact(
                artifact.getGroupId(),
                artifact.getArtifactId(),
                artifact.getClassifier(),
                artifact.getType().toString().toLowerCase(),
                artifact.getVersion().toString());
    }

    private ModuleArtifact artifactToModule(Artifact artifact) {
        return new DefaultModuleArtifact(
                artifact.getGroupId(),
                artifact.getArtifactId(),
                artifact.getVersion(),
                artifact.getClassifier(),
                ModuleType.valueOf(artifact.getExtension().toUpperCase()));
    }

    private com.techsenger.reposium.core.ArtifactEventListener createListener(ArtifactEventListener l) {
        if (l == null) {
            return null;
        } else {
            return new com.techsenger.reposium.core.ArtifactEventListener() {
                @Override
                public void onStarted(Artifact artifact) {
                    l.onStarted(artifactToModule(artifact));
                }

                @Override
                public void onFinished(Artifact artifact) {
                    l.onFinished(artifactToModule(artifact));
                }
            };
        }
    }
}
