package com.mapbox.common.core.module;

import B5.a;
import B5.c;
import com.mapbox.common.module.LibraryLoader;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import m4.EnumC1377b;

/* loaded from: classes.dex */
public final class CommonSingletonModuleProvider$loaderInstance$2 extends m implements a {
    public static final CommonSingletonModuleProvider$loaderInstance$2 INSTANCE = null;

    /* renamed from: com.mapbox.common.core.module.CommonSingletonModuleProvider$loaderInstance$2$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends j implements c {
        public AnonymousClass1(Object r8) {
            super(1, 0, CommonSingletonModuleProvider.class, r8, "paramsProvider", "paramsProvider(Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;");
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            return invoke((EnumC1377b) r12);
        }

        public final ModuleProviderArgument[] invoke(EnumC1377b r22) {
            l.g(r22, "p0");
            return CommonSingletonModuleProvider.access$paramsProvider((CommonSingletonModuleProvider) this.receiver, r22);
        }
    }

    static {
        INSTANCE = new CommonSingletonModuleProvider$loaderInstance$2();
    }

    public CommonSingletonModuleProvider$loaderInstance$2() {
        super(0);
    }

    @Override // B5.a
    public final LibraryLoader invoke() {
        return (LibraryLoader) MapboxModuleProvider.INSTANCE.createModule(EnumC1377b.f13427d, new AnonymousClass1(CommonSingletonModuleProvider.INSTANCE));
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }
}
