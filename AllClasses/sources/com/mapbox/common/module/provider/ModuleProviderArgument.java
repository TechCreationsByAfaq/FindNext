package com.mapbox.common.module.provider;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ModuleProviderArgument {
    private final Object argumentInstance;
    private final Class<?> expectedArgumentClass;

    public ModuleProviderArgument(Class<?> r22, Object r32) {
        l.g(r22, "expectedArgumentClass");
        this.expectedArgumentClass = r22;
        this.argumentInstance = r32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModuleProviderArgument copy$default(ModuleProviderArgument r02, Class r12, Object r22, int r32, Object r42) {
        if ((r32 & 1) == 0) goto L6;
        r12 = r02.expectedArgumentClass;
    L6:
        if ((r32 & 2) == 0) goto L9;
        r22 = r02.argumentInstance;
    L9:
        return r02.copy(r12, r22);
    }

    public final Class<?> component1() {
        return this.expectedArgumentClass;
    }

    public final Object component2() {
        return this.argumentInstance;
    }

    public final ModuleProviderArgument copy(Class<?> r22, Object r32) {
        l.g(r22, "expectedArgumentClass");
        return new ModuleProviderArgument(r22, r32);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof ModuleProviderArgument) == true) goto L8;
        return false;
    L8:
        ModuleProviderArgument r53 = (ModuleProviderArgument) r52;
        if (l.c(this.expectedArgumentClass, r53.expectedArgumentClass) == true) goto L12;
        return false;
    L12:
        if (l.c(this.argumentInstance, r53.argumentInstance) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final Object getArgumentInstance() {
        return this.argumentInstance;
    }

    public final Class<?> getExpectedArgumentClass() {
        return this.expectedArgumentClass;
    }

    public int hashCode() {
        int r02 = this.expectedArgumentClass.hashCode() * 31;
        Object r12 = this.argumentInstance;
        if (r12 != null) goto L5;
        int r13 = 0;
    L7:
        return r02 + r13;
    L5:
        r13 = r12.hashCode();
        goto L7
    }

    public String toString() {
        return "ModuleProviderArgument(expectedArgumentClass=" + this.expectedArgumentClass + ", argumentInstance=" + this.argumentInstance + ')';
    }
}
