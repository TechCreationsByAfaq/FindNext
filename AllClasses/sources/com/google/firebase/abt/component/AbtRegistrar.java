package com.google.firebase.abt.component;

import B3.G;
import T3.A;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import com.mapbox.common.module.cronet.a;
import e3.C1018a;
import f3.InterfaceC1111a;
import java.util.Arrays;
import java.util.List;
import k3.C1266a;
import k3.b;
import k3.c;
import k3.i;

/* loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public AbtRegistrar() {
    }

    public static /* synthetic */ C1018a a(G r02) {
        return lambda$getComponents$0(r02);
    }

    private static /* synthetic */ C1018a lambda$getComponents$0(c r32) {
        return new C1018a((Context) r32.b(Context.class), r32.h(InterfaceC1111a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        C1266a r02 = b.a(C1018a.class);
        r02.f12915a = LIBRARY_NAME;
        r02.a(i.b(Context.class));
        r02.a(i.a(InterfaceC1111a.class));
        r02.f12920f = new a(28);
        return Arrays.asList(new b[]{r02.b(), A.r(LIBRARY_NAME, "21.1.1")});
    }
}
