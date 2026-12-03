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

package com.techsenger.weaverbird.core.api.component;

/**
 * The default implementation of the repository configuration, for the repositories read from a component configuration
 * or created by code that resolves modules from given repositories.
 *
 * @author Pavel Castornii
 */
public class DefaultRepositoryConfig implements RepositoryConfig {

    private final String name;

    private final String url;

    /**
     * Creates the configuration of a repository.
     *
     * @param name the name of the repository.
     * @param url the URL of the repository.
     */
    public DefaultRepositoryConfig(String name, String url) {
        this.name = name;
        this.url = url;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getUrl() {
        return url;
    }
}
