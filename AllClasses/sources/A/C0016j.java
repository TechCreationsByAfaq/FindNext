package A;

import B3.C0098x;
import C.C0109k;
import D0.C0123e;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import E0.AbstractC0169a;
import E0.C0226z0;
import L5.C0309n;
import L5.InterfaceC0305l;
import S.C0464d;
import S.C0488p;
import S.C0494s0;
import S.EnumC0483m0;
import android.graphics.RectF;
import b0.C0714b;
import b0.InterfaceC0722j;
import c0.AbstractC0782g;
import e0.AbstractC0990a;
import e0.C0997h;
import e0.C0998i;
import e0.C1001l;
import e0.C1003n;
import e0.InterfaceC1004o;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import k0.C1243c;
import k0.C1244d;
import o0.C1485b;
import o5.C1514n;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import r.C1585C;
import x.C1884i0;
import x.C1888k0;
import x0.C1927p;

/* renamed from: A.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0016j extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f143a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f144b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0016j(B5.e r22) {
        this.f143a = 13;
        this.f144b = (kotlin.jvm.internal.m) r22;
        super(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v72, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v83, types: [B5.f, java.lang.Object, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r3v22, types: [B5.e, kotlin.jvm.internal.m] */
    @Override // B5.e
    public final Object invoke(Object r28, Object r29) {
        long r7 = -9187201950435737472L;
        char r9 = 7;
        InterfaceC0305l r11 = null;
        int r13 = 3;
        int r14 = 0;
        switch(this.f143a) {
            case 0: goto L201;
            case 1: goto L199;
            case 2: goto L198;
            case 3: goto L175;
            case 4: goto L173;
            case 5: goto L167;
            case 6: goto L158;
            case 7: goto L156;
            case 8: goto L154;
            case 9: goto L152;
            case 10: goto L137;
            case 11: goto L90;
            case 12: goto L55;
            case 13: goto L39;
            case 14: goto L17;
            case 15: goto L15;
            case 16: goto L13;
            case 17: goto L8;
            case 18: goto L6;
            default: goto L4;
        };
    L4:
        float r22 = ((Number) r28).floatValue();
        float r02 = ((Number) r29).floatValue();
        C1888k0 r32 = (C1888k0) this.f144b;
        L5.F.x(r32.i0(), null, new C1884i0(r32, r22, r02, null), 3);
        return Boolean.TRUE;
    L6:
        ((Number) r29).intValue();
        ((u.J) this.f144b).a(C0464d.W(1), (C0488p) r28);
        return C1514n.f14137a;
    L8:
        InterfaceC1006q r23 = (InterfaceC1006q) r28;
        InterfaceC1006q r03 = (InterfaceC1004o) r29;
        if ((r03 instanceof C1001l) == false) goto L12;
        ?? r04 = ((C1001l) r03).f11165c;
        kotlin.jvm.internal.A.d(3, r04);
        C1003n r33 = C1003n.f11167a;
        C0488p r52 = (C0488p) this.f144b;
        r03 = AbstractC0990a.c(r52, (InterfaceC1006q) r04.invoke(r33, r52, 0));
    L12:
        return r23.e(r03);
    L13:
        ((Number) r29).intValue();
        ((c1.s) this.f144b).a(C0464d.W(1), (C0488p) r28);
        return C1514n.f14137a;
    L15:
        ((Number) r29).intValue();
        ((c1.o) this.f144b).a(C0464d.W(1), (C0488p) r28);
        return C1514n.f14137a;
    L17:
        Collection r24 = (Set) r28;
        AbstractC0782g r05 = (AbstractC0782g) r29;
    L18:
        c0.v r06 = (c0.v) this.f144b;
        AtomicReference r34 = r06.f9722b;
        Object r42 = r34.get();
        if (r42 != null) goto L22;
        Collection r53 = r24;
    L28:
        if (r34.compareAndSet(r42, r53) == true) goto L30;
        if (r34.get() == r42) goto L28;
    L30:
        if (c0.v.a(r06) == false) goto L33;
        r06.f9721a.invoke(new S0.E(r06, r13));
    L33:
        return C1514n.f14137a;
    L22:
        if ((r42 instanceof Set) == false) goto L25;
        r53 = AbstractC1546l.e0(new Set[]{r42, r24});
        goto L28
    L25:
        if ((r42 instanceof List) == false) goto L37;
        r53 = AbstractC1545k.C0((Collection) r42, v0.c.W(r24));
        goto L28
    L37:
        C0464d.y("Unexpected notification");
        throw null;
    L39:
        C0714b r25 = (C0714b) r28;
        List r07 = (List) ((kotlin.jvm.internal.m) this.f144b).invoke(r25, r29);
        int r35 = r07.size();
    L40:
        if (r14 >= r35) goto L52;
        Object r43 = r07.get(r14);
        if (r43 == null) goto L50;
        InterfaceC0722j r54 = r25.f9436b;
        if (r54 == null) goto L50;
        if (r54.b(r43) == true) goto L50;
        throw new IllegalArgumentException("item can't be saved");
    L50:
        r14 = r14 + 1;
        goto L40
    L52:
        if (r07.isEmpty() == false) goto L54;
        return null;
    L54:
        return new ArrayList(r07);
    L55:
        Set r10 = (Set) r28;
        AbstractC0782g r08 = (AbstractC0782g) r29;
        if ((r10 instanceof U.f) == false) goto L75;
        C1585C r09 = ((U.f) r10).f6967a;
        Object[] r112 = r09.f14997b;
        long[] r010 = r09.f14996a;
        int r142 = r010.length - 2;
        if (r142 < 0) goto L89;
        int r12 = 0;
    L60:
        long r26 = r010[r12];
        if (((((~r26) << 7) & r26) & r7) == r7) goto L73;
        int r44 = 8 - ((~(r12 - r142)) >>> 31);
        int r55 = 0;
    L63:
        if (r55 >= r44) goto L72;
        if ((r26 & 255) >= 128) goto L71;
        Object r132 = r112[(r12 << 3) + r55];
        if ((r132 instanceof c0.z) == false) goto L87;
        if (((c0.z) r132).b(4) == false) goto L71;
    L87:
        ((N5.c) this.f144b).g(r10);
    L71:
        r26 = r26 >> 8;
        r55 = r55 + 1;
        goto L63
    L72:
        if (r44 != 8) goto L89;
    L73:
        if (r12 == r142) goto L89;
        r12 = r12 + 1;
        r7 = -9187201950435737472L;
    L89:
        return C1514n.f14137a;
    L75:
        Set r011 = r10;
        if ((r011 instanceof Collection) == true) goto L78;
    L80:
        Iterator r012 = r011.iterator();
    L82:
        if (r012.hasNext() == false) goto L89;
        Object r27 = r012.next();
        if ((r27 instanceof c0.z) == false) goto L87;
        if (((c0.z) r27).b(4) == false) goto L82;
    L78:
        if (r011.isEmpty() == false) goto L80;
    L90:
        Set r210 = (Set) r28;
        AbstractC0782g r013 = (AbstractC0782g) r29;
        C0494s0 r014 = (C0494s0) this.f144b;
        Object r36 = r014.f6551b;
        monitor-enter(r36);
    L110:
        th = move-exception;
        throw th;
    L93:
        if (((EnumC0483m0) r014.f6565r.getValue()).compareTo(EnumC0483m0.f6468e) < 0) goto L130;
        C1585C r45 = r014.g;     // Catch: Throwable -> L110
        if ((r210 instanceof U.f) == false) goto L120;
        C1585C r211 = ((U.f) r210).f6967a;     // Catch: Throwable -> L110
        Object[] r56 = r211.f14997b;     // Catch: Throwable -> L110
        long[] r212 = r211.f14996a;     // Catch: Throwable -> L110
        int r72 = r212.length - 2;     // Catch: Throwable -> L110
        if (r72 < 0) goto L129;
        int r8 = 0;
    L99:
        long r102 = r212[r8];     // Catch: Throwable -> L110
        if (((((~r102) << r9) & r102) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L118;
        int r122 = 8 - ((~(r8 - r72)) >>> 31);     // Catch: Throwable -> L110
        int r133 = 0;
    L102:
        if (r133 >= r122) goto L115;
        if ((r102 & 255) >= 128) goto L113;
        Object r143 = r56[(r8 << 3) + r133];     // Catch: Throwable -> L110
        if ((r143 instanceof c0.z) == true) goto L108;
    L112:
        r45.a(r143);     // Catch: Throwable -> L110
        goto L113
    L108:
        if (((c0.z) r143).b(1) == true) goto L112;
    L113:
        r102 = r102 >> 8;     // Catch: Throwable -> L110
        r133 = r133 + 1;     // Catch: Throwable -> L110
        goto L102
    L115:
        if (r122 != 8) goto L129;
    L118:
        if (r8 == r72) goto L129;
        r8 = r8 + 1;     // Catch: Throwable -> L110
        r9 = 7;
    L129:
        r11 = r014.x();     // Catch: Throwable -> L110
        goto L130
    L120:
        Iterator r213 = r210.iterator();     // Catch: Throwable -> L110
    L122:
        if (r213.hasNext() == false) goto L129;
        Object r57 = r213.next();     // Catch: Throwable -> L110
        if ((r57 instanceof c0.z) == false) goto L128;
        if (((c0.z) r57).b(1) == false) goto L122;
    L128:
        r45.a(r57);     // Catch: Throwable -> L110
    L130:
        monitor-exit(r36);
        if (r11 == null) goto L134;
        ((C0309n) r11).resumeWith(C1514n.f14137a);
    L134:
        return C1514n.f14137a;
    L137:
        C1244d r214 = l0.M.F((RectF) r28);
        C1244d r015 = l0.M.F((RectF) r29);
        switch(((C0098x) this.f144b).f676a) {
            case 9: goto L149;
            default: goto L139;
        };
    L139:
        long r215 = r214.a();
        r015.getClass();
        if (C1243c.d(r215) >= r015.f12875a) goto L142;
    L148:
        boolean r144 = false;
    L151:
        return Boolean.valueOf(r144);
    L142:
        if (C1243c.d(r215) >= r015.f12877c) goto L148;
        if (C1243c.e(r215) < r015.f12876b) goto L148;
        if (C1243c.e(r215) >= r015.f12878d) goto L148;
        r144 = true;
        goto L151
    L149:
        r144 = r214.f(r015);
        goto L151
    L152:
        C1927p r216 = (C1927p) r28;
        ((G.f0) this.f144b).d(((C1243c) r29).f12873a);
        return C1514n.f14137a;
    L154:
        ((Number) r29).intValue();
        G.T.e((K.O) this.f144b, (C0488p) r28, C0464d.W(1));
        return C1514n.f14137a;
    L156:
        ((Number) r29).intValue();
        ((C0226z0) this.f144b).a(C0464d.W(1), (C0488p) r28);
        return C1514n.f14137a;
    L158:
        C0488p r217 = (C0488p) r28;
        if ((((Number) r29).intValue() & 3) == 2) goto L161;
    L164:
        ((AbstractC0169a) this.f144b).a(0, r217);
    L166:
        return C1514n.f14137a;
    L161:
        if (r217.z() == false) goto L164;
        r217.N();
        goto L166
    L167:
        l0.r r218 = (l0.r) r28;
        C1485b r016 = (C1485b) r29;
        D0.d0 r37 = (D0.d0) this.f144b;
        if (r37.f1242q.F() == false) goto L170;
        D0.l0 r46 = ((E0.B) D0.I.a(r37.f1242q)).getSnapshotObserver();
        l0.O r58 = D0.d0.f1231J;
        r46.a(r37, C0123e.f1254d, new C0109k(r37, r218, r016, 4));
        r37.f1240H = false;
    L172:
        return C1514n.f14137a;
    L170:
        r37.f1240H = true;
        goto L172
    L173:
        x.U r219 = (x.U) r28;
        int r017 = ((Number) r29).intValue();
        C.N r220 = (C.N) this.f144b;
        r220.f767r.g(r220.i(r017));
        return C1514n.f14137a;
    L175:
        C0488p r221 = (C0488p) r28;
        if ((((Number) r29).intValue() & 3) == 2) goto L178;
    L181:
        List r018 = (List) this.f144b;
        int r38 = r018.size();
        int r47 = 0;
    L182:
        if (r47 >= r38) goto L196;
        B5.e r59 = (B5.e) r018.get(r47);
        int r6 = r221.f6496P;
        InterfaceC0129k.g.getClass();
        C0127i r73 = C0128j.f1284c;
        r221.W();
        if (r221.f6495O == false) goto L186;
        r221.l(r73);
    L187:
        C0126h r74 = C0128j.g;
        if (r221.f6495O == false) goto L190;
    L193:
        f5.f.w(r6, r221, r6, r74);
    L194:
        r59.invoke(r221, 0);
        r221.p(true);
        r47 = r47 + 1;
        goto L182
    L190:
        if (kotlin.jvm.internal.l.c(r221.I(), Integer.valueOf(r6)) == true) goto L194;
    L186:
        r221.f0();
    L196:
        return C1514n.f14137a;
    L178:
        if (r221.z() == false) goto L181;
        r221.N();
        goto L196
    L199:
        Y0.k r019 = (Y0.k) r29;
        return new Y0.h(D5.b.a(0, ((C0997h) this.f144b).a(0, (int) (((Y0.j) r28).f7359a & 4294967295L))));
    L201:
        ((Number) r29).intValue();
        AbstractC0019m.a((InterfaceC1006q) this.f144b, (C0488p) r28, C0464d.W(1));
        return C1514n.f14137a;
    L198:
        return new Y0.h(((C0998i) this.f144b).a(0, ((Y0.j) r28).f7359a, (Y0.k) r29));
    }

    public /* synthetic */ C0016j(Object r12, int r22) {
        this.f143a = r22;
        this.f144b = r12;
        super(2);
    }

    public /* synthetic */ C0016j(Object r12, int r22, int r32) {
        this.f143a = r32;
        this.f144b = r12;
        super(2);
    }
}
