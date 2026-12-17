package com.google.firebase.remoteconfig;

import B3.G;
import F3.e;
import M3.j;
import P3.a;
import T3.A;
import android.content.Context;
import c3.C0794f;
import com.google.firebase.components.ComponentRegistrar;
import d3.C0983c;
import e3.C1018a;
import f3.InterfaceC1111a;
import g3.InterfaceC1130b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import k3.C1266a;
import k3.b;
import k3.c;
import k3.i;
import k3.r;

/* loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    public RemoteConfigRegistrar() {
    }

    public static /* synthetic */ j a(r r02, G r12) {
        return lambda$getComponents$0(r02, r12);
    }

    private static j lambda$getComponents$0(r r9, c r10) {
        Context r12 = (Context) r10.b(Context.class);
        ScheduledExecutorService r22 = (ScheduledExecutorService) r10.g(r9);
        C0794f r32 = (C0794f) r10.b(C0794f.class);
        e r42 = (e) r10.b(e.class);
        C1018a r92 = (C1018a) r10.b(C1018a.class);
        monitor-enter(r92);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r92.f11221a.containsKey("frc") == true) goto L9;
        r92.f11221a.put("frc", new C0983c(r92.f11222b));     // Catch: Throwable -> L7
    L9:
        C0983c r52 = (C0983c) r92.f11221a.get("frc");     // Catch: Throwable -> L7
        monitor-exit(r92);
        return new j(r12, r22, r32, r42, r52, r10.h(InterfaceC1111a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        r r32 = new r(InterfaceC1130b.class, ScheduledExecutorService.class);
        C1266a r52 = new C1266a(j.class, new Class[]{a.class});
        r52.f12915a = LIBRARY_NAME;
        r52.a(i.b(Context.class));
        r52.a(new i(r32, 1, 0));
        r52.a(i.b(C0794f.class));
        r52.a(i.b(e.class));
        r52.a(i.b(C1018a.class));
        r52.a(i.a(InterfaceC1111a.class));
        r52.f12920f = new D3.b(r32, 1);
        if (r52.f12918d != 0) goto L5;
        boolean r33 = true;
    L6:
        if (r33 == false) goto L10;
        r52.f12918d = 2;
        return Arrays.asList(new b[]{r52.b(), A.r(LIBRARY_NAME, "23.0.1")});
    L10:
        throw new IllegalStateException("Instantiation type has already been set.");
    L5:
        r33 = false;
        goto L6
    }
}
