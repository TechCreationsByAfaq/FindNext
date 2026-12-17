package com.google.mlkit.common.internal;

import X3.c;
import X3.d;
import Y3.g;
import Y3.h;
import Y3.k;
import Z3.a;
import com.google.android.gms.internal.mlkit_common.zzar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import k3.C1266a;
import k3.b;
import k3.i;

/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    public CommonComponentRegistrar() {
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        b r02 = k.f7510b;
        C1266a r12 = b.a(a.class);
        r12.a(i.b(g.class));
        r12.f12920f = V3.a.f7128b;
        b r13 = r12.b();
        C1266a r42 = b.a(h.class);
        r42.f12920f = V3.a.f7129c;
        b r43 = r42.b();
        C1266a r52 = b.a(d.class);
        r52.a(new i(2, 0, c.class));
        r52.f12920f = V3.a.f7130d;
        b r53 = r52.b();
        C1266a r6 = b.a(Y3.d.class);
        r6.a(new i(1, 1, h.class));
        r6.f12920f = V3.a.f7131e;
        b r62 = r6.b();
        C1266a r7 = b.a(Y3.a.class);
        r7.f12920f = V3.a.f7132f;
        b r72 = r7.b();
        C1266a r10 = b.a(Y3.b.class);
        r10.a(i.b(Y3.a.class));
        r10.f12920f = V3.a.f7133l;
        b r102 = r10.b();
        C1266a r11 = b.a(W3.a.class);
        r11.a(i.b(g.class));
        r11.f12920f = V3.a.f7134m;
        b r112 = r11.b();
        C1266a r22 = b.a(c.class);
        r22.f12919e = 1;
        r22.a(new i(1, 1, W3.a.class));
        r22.f12920f = V3.a.f7135n;
        return zzar.zzi(r02, r13, r43, r53, r62, r72, r102, r112, r22.b());
    }
}
