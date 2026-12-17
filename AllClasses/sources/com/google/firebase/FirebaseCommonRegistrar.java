package com.google.firebase;

import B3.C0098x;
import D3.e;
import D3.f;
import D3.g;
import D3.h;
import L3.a;
import T3.A;
import android.content.Context;
import android.os.Build;
import c3.C0794f;
import com.google.firebase.components.ComponentRegistrar;
import g3.InterfaceC1129a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import k3.C1266a;
import k3.b;
import k3.i;
import k3.r;
import o5.C1504d;

/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public FirebaseCommonRegistrar() {
    }

    public static String a(String r22) {
        return r22.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ArrayList r32 = new ArrayList();
        C1266a r52 = b.a(L3.b.class);
        r52.a(new i(2, 0, a.class));
        r52.f12920f = new C0098x(8);
        r32.add(r52.b());
        r r53 = new r(InterfaceC1129a.class, Executor.class);
        C1266a r7 = new C1266a(e.class, new Class[]{g.class, h.class});
        r7.a(i.b(Context.class));
        r7.a(i.b(C0794f.class));
        r7.a(new i(2, 0, f.class));
        r7.a(new i(1, 1, L3.b.class));
        r7.a(new i(r53, 1, 0));
        r7.f12920f = new D3.b(r53, 0);
        r32.add(r7.b());
        r32.add(A.r("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        r32.add(A.r("fire-core", "22.0.1"));
        r32.add(A.r("device-name", a(Build.PRODUCT)));
        r32.add(A.r("device-model", a(Build.DEVICE)));
        r32.add(A.r("device-brand", a(Build.BRAND)));
        r32.add(A.v("android-target-sdk", new C0098x(14)));
        r32.add(A.v("android-min-sdk", new C0098x(15)));
        r32.add(A.v("android-platform", new C0098x(16)));
        r32.add(A.v("android-installer", new C0098x(17)));
        C1504d.f14123b.getClass();     // Catch: NoClassDefFoundError -> L5
        String r02 = "2.1.10";
    L6:
        if (r02 == null) goto L8;
        r32.add(A.r("kotlin", r02));
    L8:
        return r32;
    L5:
        r02 = null;
        goto L6
    }
}
