package com.google.firebase.firestore;

import B3.C0094t;
import B3.G;
import D3.h;
import L3.b;
import T3.A;
import android.content.Context;
import c3.C0794f;
import c3.C0798j;
import com.google.firebase.components.ComponentRegistrar;
import h3.InterfaceC1141a;
import j3.InterfaceC1230a;
import java.util.Arrays;
import java.util.List;
import k3.C1266a;
import k3.c;
import k3.i;
import k3.o;
import t3.C1729q;

/* loaded from: classes.dex */
public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    public FirestoreRegistrar() {
    }

    public static /* synthetic */ C1729q a(G r02) {
        return lambda$getComponents$0(r02);
    }

    private static /* synthetic */ C1729q lambda$getComponents$0(c r9) {
        return new C1729q((Context) r9.b(Context.class), (C0794f) r9.b(C0794f.class), r9.i(InterfaceC1230a.class), r9.i(InterfaceC1141a.class), new C0094t(r9.h(b.class), r9.h(h.class), (C0798j) r9.b(C0798j.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<k3.b> getComponents() {
        C1266a r22 = k3.b.a(C1729q.class);
        r22.f12915a = LIBRARY_NAME;
        r22.a(i.b(C0794f.class));
        r22.a(i.b(Context.class));
        r22.a(i.a(h.class));
        r22.a(i.a(b.class));
        r22.a(new i(0, 2, InterfaceC1230a.class));
        r22.a(new i(0, 2, InterfaceC1141a.class));
        r22.a(new i(0, 0, C0798j.class));
        r22.f12920f = new o(11);
        return Arrays.asList(new k3.b[]{r22.b(), A.r(LIBRARY_NAME, "26.0.2")});
    }
}
