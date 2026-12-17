package com.mapbox.common;

import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import m4.EnumC1377b;
import n4.InterfaceC1405a;

/* loaded from: classes.dex */
public final class BaseLogger$loggerInstance$2 extends m implements B5.a {
    public static final BaseLogger$loggerInstance$2 INSTANCE = null;

    /* renamed from: com.mapbox.common.BaseLogger$loggerInstance$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements B5.c {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        public AnonymousClass1() {
            super(1);
        }

        public final ModuleProviderArgument[] invoke(EnumC1377b r22) {
            l.g(r22, "it");
            return new ModuleProviderArgument[0];
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            return invoke((EnumC1377b) r12);
        }
    }

    static {
        INSTANCE = new BaseLogger$loggerInstance$2();
    }

    public BaseLogger$loggerInstance$2() {
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final InterfaceC1405a invoke() {
        return (InterfaceC1405a) MapboxModuleProvider.INSTANCE.createModule(EnumC1377b.f13428e, AnonymousClass1.INSTANCE);
    }
}
