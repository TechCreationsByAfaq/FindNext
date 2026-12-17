package com.google.firebase.installations;

import B3.C0091p;
import B3.C0098x;
import B3.G;
import D3.f;
import D3.g;
import F3.d;
import F3.e;
import T3.A;
import c3.C0794f;
import com.google.firebase.components.ComponentRegistrar;
import g3.InterfaceC1129a;
import g3.InterfaceC1130b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import k3.C1266a;
import k3.b;
import k3.c;
import k3.i;
import k3.r;
import l3.k;

/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public FirebaseInstallationsRegistrar() {
    }

    public static /* synthetic */ e a(G r02) {
        return lambda$getComponents$0(r02);
    }

    private static e lambda$getComponents$0(c r7) {
        return new d((C0794f) r7.b(C0794f.class), r7.h(g.class), (ExecutorService) r7.g(new r(InterfaceC1129a.class, ExecutorService.class)), new k((Executor) r7.g(new r(InterfaceC1130b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        C1266a r32 = b.a(e.class);
        r32.f12915a = LIBRARY_NAME;
        r32.a(i.b(C0794f.class));
        r32.a(i.a(g.class));
        r32.a(new i(new r(InterfaceC1129a.class, ExecutorService.class), 1, 0));
        r32.a(new i(new r(InterfaceC1130b.class, Executor.class), 1, 0));
        r32.f12920f = new C0098x(2);
        b r33 = r32.b();
        f r52 = new f(0);
        C1266a r6 = b.a(f.class);
        r6.f12919e = 1;
        r6.f12920f = new C0091p(r52, 19);
        return Arrays.asList(new b[]{r33, r6.b(), A.r(LIBRARY_NAME, "19.0.1")});
    }
}
