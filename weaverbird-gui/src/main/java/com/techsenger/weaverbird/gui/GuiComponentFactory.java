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

package com.techsenger.weaverbird.gui;

import com.techsenger.shellfx.core.ShellView;
import com.techsenger.shellfx.core.registries.StylesheetRegistry;
import com.techsenger.weaverbird.gui.console.CompletionPopupParams;
import com.techsenger.weaverbird.gui.console.CompletionPopupView;
import com.techsenger.weaverbird.gui.console.CompletionPopupViewModel;
import com.techsenger.weaverbird.gui.console.ConsoleTabParams;
import com.techsenger.weaverbird.gui.console.ConsoleTabView;
import com.techsenger.weaverbird.gui.console.ConsoleTabViewModel;
import com.techsenger.weaverbird.gui.console.ConsoleToolBarParams;
import com.techsenger.weaverbird.gui.console.ConsoleToolBarView;
import com.techsenger.weaverbird.gui.console.ConsoleToolBarViewModel;
import com.techsenger.weaverbird.gui.diagram.DiagramTabParams;
import com.techsenger.weaverbird.gui.diagram.DiagramTabView;
import com.techsenger.weaverbird.gui.diagram.DiagramTabViewModel;
import com.techsenger.weaverbird.gui.diagram.DiagramToolBarParams;
import com.techsenger.weaverbird.gui.diagram.DiagramToolBarView;
import com.techsenger.weaverbird.gui.diagram.DiagramToolBarViewModel;
import com.techsenger.weaverbird.gui.diagram.LayerDialogParams;
import com.techsenger.weaverbird.gui.diagram.LayerDialogView;
import com.techsenger.weaverbird.gui.diagram.LayerDialogViewModel;
import com.techsenger.weaverbird.gui.diagram.LayerPageParams;
import com.techsenger.weaverbird.gui.diagram.LayerPageView;
import com.techsenger.weaverbird.gui.diagram.LayerPageViewModel;

/**
 * Creates the components of this module with their default view models and views, already initialized, so that the
 * caller doesn't need to know how every view is built. A composer may use it in its {@code create*} methods.
 *
 * @author Pavel Castornii
 */
public final class GuiComponentFactory {

    /**
     * Creates the tab of the console, which executes the commands of the framework in a session.
     *
     * @param shell the shell the tab belongs to
     * @param params the params of the tab
     * @return the initialized view
     */
    public static ConsoleTabView<?> createConsoleTab(ShellView<?> shell, ConsoleTabParams params) {
        var viewModel = new ConsoleTabViewModel<>(params);
        var view = new ConsoleTabView<>(viewModel, shell);
        view.initialize();
        return view;
    }

    /**
     * Creates the tool bar of the console tab, which chooses the session the commands are executed in.
     *
     * @param params the params of the tool bar
     * @return the initialized view
     */
    public static ConsoleToolBarView<?> createConsoleToolBar(ConsoleToolBarParams params) {
        var viewModel = new ConsoleToolBarViewModel<>(params);
        var view = new ConsoleToolBarView<>(viewModel);
        view.initialize();
        return view;
    }

    /**
     * Creates the popup of the console tab, which offers the commands that complete the text being typed.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the popup
     * @return the initialized view
     */
    public static CompletionPopupView<?> createCompletionPopup(StylesheetRegistry stylesheetRegistry,
            CompletionPopupParams params) {
        var viewModel = new CompletionPopupViewModel<>(params);
        var view = new CompletionPopupView<>(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the tab that shows the diagram of the layers and the modules of a session.
     *
     * @param shell the shell the tab belongs to
     * @param params the params of the tab
     * @return the initialized view
     */
    public static DiagramTabView<?> createDiagramTab(ShellView<?> shell, DiagramTabParams params) {
        var viewModel = new DiagramTabViewModel<>(params);
        var view = new DiagramTabView<>(viewModel, shell);
        view.initialize();
        return view;
    }

    /**
     * Creates the tool bar of the diagram tab, which chooses the session whose diagram is shown.
     *
     * @param params the params of the tool bar
     * @return the initialized view
     */
    public static DiagramToolBarView<?> createDiagramToolBar(DiagramToolBarParams params) {
        var viewModel = new DiagramToolBarViewModel<>(params);
        var view = new DiagramToolBarView<>(viewModel);
        view.initialize();
        return view;
    }

    /**
     * Creates the dialog of the diagram tab, which chooses the modules of every layer that the diagram shows.
     *
     * @param stylesheetRegistry the registry of the stylesheets
     * @param params the params of the dialog
     * @return the initialized view
     */
    public static LayerDialogView<?> createLayerDialog(StylesheetRegistry stylesheetRegistry,
            LayerDialogParams params) {
        var viewModel = new LayerDialogViewModel<>(params);
        var view = new LayerDialogView<>(viewModel, stylesheetRegistry);
        view.initialize();
        return view;
    }

    /**
     * Creates the page of the layer dialog, which chooses the modules of one layer that the diagram shows.
     *
     * @param params the params of the page
     * @return the initialized view
     */
    public static LayerPageView<?> createLayerPage(LayerPageParams params) {
        var viewModel = new LayerPageViewModel<>(params);
        var view = new LayerPageView<>(viewModel);
        view.initialize();
        return view;
    }

    private GuiComponentFactory() {
        // empty
    }
}
