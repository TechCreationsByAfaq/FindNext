package com.google.firebase.auth;

import B3.C0091p;
import B3.G;
import D3.f;
import D3.g;
import E3.b;
import T3.A;
import c3.C0794f;
import com.google.firebase.components.ComponentRegistrar;
import g3.InterfaceC1129a;
import g3.InterfaceC1130b;
import g3.InterfaceC1131c;
import h3.InterfaceC1141a;
import j3.InterfaceC1230a;
import j3.d;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import k3.C1266a;
import k3.c;
import k3.i;
import k3.r;

/* loaded from: classes.dex */
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public FirebaseAuthRegistrar() {
    }

    public static FirebaseAuth lambda$getComponents$0(r r9, r r10, r r11, r r12, r r13, c r14) {
        C0794f r22 = (C0794f) r14.b(C0794f.class);
        b r32 = r14.h(InterfaceC1141a.class);
        b r42 = r14.h(g.class);
        Executor r92 = (Executor) r14.g(r9);
        return new d(r22, r32, r42, (Executor) r14.g(r10), (Executor) r14.g(r11), (ScheduledExecutorService) r14.g(r12), (Executor) r14.g(r13));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<k3.b> getComponents() {
        r r22 = new r(InterfaceC1129a.class, Executor.class);
        r r32 = new r(InterfaceC1130b.class, Executor.class);
        r r52 = new r(InterfaceC1131c.class, Executor.class);
        r r7 = new r(InterfaceC1131c.class, ScheduledExecutorService.class);
        r r6 = new r(g3.d.class, Executor.class);
        C1266a r8 = new C1266a(FirebaseAuth.class, new Class[]{InterfaceC1230a.class});
        r8.a(i.b(C0794f.class));
        r8.a(new i(1, 1, g.class));
        r8.a(new i(r22, 1, 0));
        r8.a(new i(r32, 1, 0));
        r8.a(new i(r52, 1, 0));
        r8.a(new i(r7, 1, 0));
        r8.a(new i(r6, 1, 0));
        r8.a(i.a(InterfaceC1141a.class));
        G r42 = new G(5);
        r42.f537b = r22;
        r42.f538c = r32;
        r42.f539d = r52;
        r42.f540e = r7;
        r42.f541f = r6;
        r8.f12920f = r42;
        k3.b r23 = r8.b();
        f r33 = new f(0);
        C1266a r43 = k3.b.a(f.class);
        r43.f12919e = 1;
        r43.f12920f = new C0091p(r33, 19);
        return Arrays.asList(new k3.b[]{r23, r43.b(), A.r("fire-auth", "24.0.1")});
    }
}
