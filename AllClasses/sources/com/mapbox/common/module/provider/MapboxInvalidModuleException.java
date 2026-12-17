package com.mapbox.common.module.provider;

import K5.g;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.l;
import m4.EnumC1377b;
import m4.InterfaceC1376a;

/* loaded from: classes.dex */
public final class MapboxInvalidModuleException extends RuntimeException {
    private final EnumC1377b type;

    public MapboxInvalidModuleException(EnumC1377b r6) {
        l.g(r6, "type");
        StringBuilder r22 = new StringBuilder("\n    ");
        r22.append(r6.name());
        r22.append(" has been excluded from build but a correct alternative was not provided.\n    Make sure that:\n    - Your custom module implements ");
        r22.append(r6.f13432b);
        r22.append('.');
        r22.append(r6.f13433c);
        r22.append(".\n    - Your custom module class is annotated with @");
        r22.append(InterfaceC1376a.class.getSimpleName());
        r22.append('(');
        r22.append(EnumC1377b.class.getSimpleName());
        r22.append('.');
        r22.append(r6.name());
        r22.append(").\n    - You've provided a `ModuleProvider` instance to ");
        r22.append(String.format("Mapbox_%sModuleConfiguration", Arrays.copyOf(new Object[]{r6.f13431a}, 1)));
        r22.append("#set");
        Locale r12 = Locale.getDefault();
        l.f(r12, "getDefault(...)");
        String r32 = "moduleProvider";
        char r02 = "moduleProvider".charAt(0);
        if (Character.isLowerCase(r02) == false) goto L9;
        StringBuilder r33 = new StringBuilder();
        char r42 = Character.toTitleCase(r02);
        if (r42 == Character.toUpperCase(r02)) goto L7;
        r33.append(r42);
    L8:
        r33.append("oduleProvider");
        r32 = r33.toString();
        goto L9
    L7:
        String r03 = "m".toUpperCase(r12);
        l.f(r03, "toUpperCase(...)");
        r33.append(r03);
    L9:
        r22.append(r32);
        r22.append(" before initializing the library,\n      unless `enableConfiguration` flag is set to false and your implementation has a public, non-arg constructor or is a Kotlin object.\n  ");
        super(g.b0(r22.toString()));
        this.type = r6;
    }

    private final EnumC1377b component1() {
        return this.type;
    }

    public static /* synthetic */ MapboxInvalidModuleException copy$default(MapboxInvalidModuleException r02, EnumC1377b r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L6;
        r12 = r02.type;
    L6:
        return r02.copy(r12);
    }

    public final MapboxInvalidModuleException copy(EnumC1377b r22) {
        l.g(r22, "type");
        return new MapboxInvalidModuleException(r22);
    }

    public boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof MapboxInvalidModuleException) == true) goto L9;
        return false;
    L9:
        if (this.type == ((MapboxInvalidModuleException) r42).type) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "MapboxInvalidModuleException(type=" + this.type + ')';
    }
}
