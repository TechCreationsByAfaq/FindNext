package com.google.firebase;

import L5.AbstractC0321z;
import c3.C0795g;
import com.google.firebase.components.ComponentRegistrar;
import g3.InterfaceC1129a;
import g3.InterfaceC1130b;
import g3.InterfaceC1131c;
import g3.d;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import k3.b;
import k3.i;
import k3.r;
import p5.AbstractC1546l;
import v0.c;

/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    public FirebaseCommonKtxRegistrar() {
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        r r22 = new r(InterfaceC1129a.class, AbstractC0321z.class);
        r[] r52 = new r[0];
        HashSet r6 = new HashSet();
        HashSet r7 = new HashSet();
        HashSet r15 = new HashSet();
        r6.add(r22);
        int r23 = r52.length;
        int r8 = 0;
    L4:
        if (r8 >= r23) goto L6;
        c.u(r52[r8], "Null interface");
        r8 = r8 + 1;
        goto L4
    L6:
        Collections.addAll(r6, r52);
        i r32 = new i(new r(InterfaceC1129a.class, Executor.class), 1, 0);
        if (r6.contains(r32.f12941a) == true) goto L32;
        r7.add(r32);
        b r33 = new b(null, new HashSet(r6), new HashSet(r7), 0, 0, C0795g.f9845b, r15);
        r r24 = new r(InterfaceC1131c.class, AbstractC0321z.class);
        r[] r9 = new r[0];
        HashSet r10 = new HashSet();
        HashSet r11 = new HashSet();
        HashSet r19 = new HashSet();
        r10.add(r24);
        int r25 = r9.length;
        int r12 = 0;
    L9:
        if (r12 >= r25) goto L11;
        c.u(r9[r12], "Null interface");
        r12 = r12 + 1;
        goto L9
    L11:
        Collections.addAll(r10, r9);
        i r82 = new i(new r(InterfaceC1131c.class, Executor.class), 1, 0);
        if (r10.contains(r82.f12941a) == true) goto L30;
        r11.add(r82);
        b r26 = new b(null, new HashSet(r10), new HashSet(r11), 0, 0, C0795g.f9846c, r19);
        r r83 = new r(InterfaceC1130b.class, AbstractC0321z.class);
        r[] r102 = new r[0];
        HashSet r112 = new HashSet();
        HashSet r122 = new HashSet();
        HashSet r20 = new HashSet();
        r112.add(r83);
        int r84 = r102.length;
        int r13 = 0;
    L14:
        if (r13 >= r84) goto L16;
        c.u(r102[r13], "Null interface");
        r13 = r13 + 1;
        goto L14
    L16:
        Collections.addAll(r112, r102);
        i r92 = new i(new r(InterfaceC1130b.class, Executor.class), 1, 0);
        if (r112.contains(r92.f12941a) == true) goto L28;
        r122.add(r92);
        b r85 = new b(null, new HashSet(r112), new HashSet(r122), 0, 0, C0795g.f9847d, r20);
        r r93 = new r(d.class, AbstractC0321z.class);
        r[] r42 = new r[0];
        HashSet r113 = new HashSet();
        HashSet r123 = new HashSet();
        HashSet r202 = new HashSet();
        r113.add(r93);
        int r94 = r42.length;
        int r132 = 0;
    L19:
        if (r132 >= r94) goto L21;
        c.u(r42[r132], "Null interface");
        r132 = r132 + 1;
        goto L19
    L21:
        Collections.addAll(r113, r42);
        i r53 = new i(new r(d.class, Executor.class), 1, 0);
        if (r113.contains(r53.f12941a) == true) goto L26;
        r123.add(r53);
        return AbstractC1546l.e0(new b[]{r33, r26, r85, new b(null, new HashSet(r113), new HashSet(r123), 0, 0, C0795g.f9848e, r202)});
    L26:
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    L28:
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    L30:
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    L32:
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }
}
