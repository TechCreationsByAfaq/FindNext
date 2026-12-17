package com.mapbox.common.core.module;

import I2.b;
import com.mapbox.common.module.LibraryLoader;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import m4.EnumC1377b;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class CommonSingletonModuleProvider {
    public static final CommonSingletonModuleProvider INSTANCE = null;
    private static final InterfaceC1505e loaderInstance$delegate = null;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[EnumC1377b.values().length];
            r02[1] = 1;     // Catch: NoSuchFieldError -> L8
        L10:
            r02[0] = 2;     // Catch: NoSuchFieldError -> L9
        L6:
            $EnumSwitchMapping$0 = r02;
        }
    }

    static {
        INSTANCE = new CommonSingletonModuleProvider();
        loaderInstance$delegate = b.L(CommonSingletonModuleProvider$loaderInstance$2.INSTANCE);
    }

    private CommonSingletonModuleProvider() {
    }

    public static final /* synthetic */ ModuleProviderArgument[] access$paramsProvider(CommonSingletonModuleProvider r02, EnumC1377b r12) {
        return r02.paramsProvider(r12);
    }

    private final ModuleProviderArgument[] paramsProvider(EnumC1377b r42) {
        int r02 = WhenMappings.$EnumSwitchMapping$0[r42.ordinal()];
        if (r02 == 1) goto L9;
        if (r02 == 2) goto L9;
        throw new IllegalArgumentException("unsupported module type - " + r42);
    L9:
        return new ModuleProviderArgument[0];
    }

    public final LibraryLoader getLoaderInstance() {
        return (LibraryLoader) loaderInstance$delegate.getValue();
    }
}
