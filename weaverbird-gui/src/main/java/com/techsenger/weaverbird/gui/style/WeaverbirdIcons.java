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

package com.techsenger.weaverbird.gui.style;

import com.techsenger.shellfx.material.icon.FontIcon;
import com.techsenger.shellfx.material.icon.StyleFontIcon;

/**
 *
 * @author Pavel Castornii
 */
public interface WeaverbirdIcons {

    FontIcon<?> CONSOLE = new StyleFontIcon("console-icon");

    FontIcon<?> MEMORY_LOG = new StyleFontIcon("memory-log-icon");

    FontIcon<?> FILE_LOG = new StyleFontIcon("file-log-icon");

    FontIcon<?> DEPENDENCY = new StyleFontIcon("dependency-icon");

    FontIcon<?> DIAGRAMS = new StyleFontIcon("diagrams-icon");

    FontIcon<?> LAYER_DIAGRAMS = new StyleFontIcon("layer-diagrams-icon");

    FontIcon<?> FILTER = new StyleFontIcon("filter-icon");

    FontIcon<?> FILTER_SETTINGS = new StyleFontIcon("filter-settings-icon");

    FontIcon<?> WEAVERBIRD = new StyleFontIcon("weaverbird-icon");

    FontIcon<?> NETWORK = new StyleFontIcon("network-icon");

    FontIcon<?> REFRESH = new StyleFontIcon("refresh-icon");

    FontIcon<?> DETACH_SESSION = new StyleFontIcon("detach-session-icon");

    FontIcon<?> COPY = new StyleFontIcon("copy-icon");

    FontIcon<?> PASTE = new StyleFontIcon("paste-icon");

    FontIcon<?> CLEAR = new StyleFontIcon("clear-icon");

    FontIcon<?> ZOOM_IN = new StyleFontIcon("zoom-in-icon");

    FontIcon<?> ZOOM_OUT = new StyleFontIcon("zoom-out-icon");
}
