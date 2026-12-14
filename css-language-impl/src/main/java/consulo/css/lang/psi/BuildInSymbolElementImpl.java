/*
 * Copyright 2013-2017 must-be.org
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package consulo.css.lang.psi;

import consulo.util.concurrent.coroutine.Coroutine;
import consulo.navigation.NavigationResult;
import consulo.navigation.NavigationRequest;
import consulo.navigation.NavigateOptions;
import consulo.navigation.Navigatable;
import consulo.language.impl.psi.FakePsiElement;
import consulo.language.psi.PsiElement;
import consulo.xstylesheet.psi.reference.BuildInSymbolElement;

/**
 * @author VISTALL
 * @since 2017-08-20
 */
public class BuildInSymbolElementImpl extends FakePsiElement implements BuildInSymbolElement {
    private final PsiElement myParent;

    public BuildInSymbolElementImpl(PsiElement parent) {
        myParent = parent;
    }

    @Override
    public Coroutine<NavigationRequest, NavigationResult> navigateAsync() {
        return Navigatable.noNavigation();
    }

    @Override
    public NavigateOptions calcNavigateOptions() {
        return NavigateOptions.NONE;
    }

    @Override
    public PsiElement getParent() {
        return myParent;
    }
}
