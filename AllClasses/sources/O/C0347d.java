package O;

import D0.AbstractC0124f;
import D0.H;
import P.N;
import P.O;
import k0.C1243c;
import k0.C1246f;
import l0.C1278f;
import l0.C1292u;
import n0.C1387b;
import o5.C1514n;
import u.C1750c;

/* renamed from: O.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0347d extends w {

    /* renamed from: C, reason: collision with root package name */
    public final r.z f4387C;

    public C0347d(z.j r12, boolean r22, float r32, N r42, O r52) {
        super(r12, r22, r32, r42, r52);
        this.f4387C = new r.z();
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        this.f4387C.a();
    }

    @Override // O.w
    public final void u0(z.l r19, long r20, float r22) {
        r.z r23 = this.f4387C;
        Object[] r32 = r23.f15090b;
        Object[] r42 = r23.f15091c;
        long[] r52 = r23.f15089a;
        int r6 = r52.length - 2;
        if (r6 < 0) goto L16;
        int r8 = 0;
    L5:
        long r9 = r52[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r11 = 8 - ((~(r8 - r6)) >>> 31);
        int r13 = 0;
    L8:
        if (r13 >= r11) goto L13;
        if ((255 & r9) >= 128) goto L12;
        int r14 = (r8 << 3) + r13;
        Object r15 = r32[r14];
        p r142 = (p) r42[r14];
        z.l r152 = (z.l) r15;
        r142.f4424k.setValue(Boolean.TRUE);
        r142.f4423i.J(C1514n.f14137a);
    L12:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L8
    L13:
        if (r11 != 8) goto L16;
    L14:
        if (r8 == r6) goto L16;
        r8 = r8 + 1;
    L16:
        boolean r43 = this.f4445t;
        if (r43 == false) goto L19;
        C1243c r7 = new C1243c(r19.f17130a);
    L20:
        p r53 = new p(r7, r22, r43);
        r23.i(r19, r53);
        L5.F.x(i0(), null, new C0346c(r53, this, r19, null), 3);
        AbstractC0124f.n(this);
        return;
    L19:
        r7 = null;
        goto L20
    }

    @Override // O.w
    public final void v0(H r37) {
        C0347d r12 = this;
        r12.f4448w.invoke();
        float r22 = 0.1f;
        if (0.1f == 0.0f) goto L56;
        r.z r02 = r12.f4387C;
        Object[] r32 = r02.f15090b;
        Object[] r42 = r02.f15091c;
        long[] r03 = r02.f15089a;
        int r52 = r03.length - 2;
        if (r52 < 0) goto L48;
        int r7 = 0;
    L8:
        long r8 = r03[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L45;
        int r11 = 8;
        int r10 = 8 - ((~(r7 - r52)) >>> 31);
        int r122 = 0;
    L11:
        if (r122 >= r10) goto L42;
        if ((255 & r8) >= 128) goto L40;
        int r13 = (r7 << 3) + r122;
        Object r14 = r32[r13];
        p r132 = (p) r42[r13];
        z.l r142 = (z.l) r14;
        long r143 = C1292u.b(r22, r12.f4447v.a());
        if (r132.f4419d != null) goto L17;
        long r17 = r37.e();
        float r23 = q.f4425a;
        r132.f4419d = Float.valueOf(Math.max(C1246f.d(r17), C1246f.b(r17)) * 0.3f);
    L17:
        C1243c r24 = r132.f4416a;
        C1387b r112 = r37.f1091a;
        if (r24 != null) goto L20;
        long[] r18 = r03;
        r132.f4416a = new C1243c(r112.M());
    L22:
        if (r132.f4420e != null) goto L25;
        r132.f4420e = new C1243c(I2.b.j(C1246f.d(r37.e()) / 2.0f, C1246f.b(r37.e()) / 2.0f));
    L25:
        if (((Boolean) r132.f4424k.getValue()).booleanValue() == true) goto L27;
    L29:
        float r04 = ((Number) r132.f4421f.c()).floatValue();
    L30:
        Float r15 = r132.f4419d;
        kotlin.jvm.internal.l.d(r15);
        Object[] r27 = r32;
        float r222 = D5.b.G(r15.floatValue(), r132.f4417b, ((Number) r132.g.c()).floatValue());
        C1243c r16 = r132.f4416a;
        kotlin.jvm.internal.l.d(r16);
        float r19 = C1243c.d(r16.f12873a);
        C1243c r25 = r132.f4420e;
        kotlin.jvm.internal.l.d(r25);
        float r26 = C1243c.d(r25.f12873a);
        C1750c r33 = r132.f4422h;
        Object[] r28 = r42;
        float r110 = D5.b.G(r19, r26, ((Number) r33.c()).floatValue());
        C1243c r29 = r132.f4416a;
        kotlin.jvm.internal.l.d(r29);
        int r292 = r52;
        float r210 = C1243c.e(r29.f12873a);
        C1243c r43 = r132.f4420e;
        kotlin.jvm.internal.l.d(r43);
        long r232 = I2.b.j(r110, D5.b.G(r210, C1243c.e(r43.f12873a), ((Number) r33.c()).floatValue()));
        long r20 = C1292u.b(C1292u.d(r143) * r04, r143);
        if (r132.f4418c == false) goto L38;
        float r332 = C1246f.d(r37.e());
        float r34 = C1246f.b(r37.e());
        C1278f r111 = r112.f13598b;
        long r211 = r111.z();
        r111.o().p();
        ((C1278f) ((C.y) r111.f13045a).f877b).o().h(0.0f, 0.0f, r332, r34, 1);     // Catch: Throwable -> L35
        f5.f.f(r37, r20, r222, r232, null, 120);     // Catch: Throwable -> L35
        f5.f.z(r111, r211);
    L39:
        int r05 = 8;
    L41:
        r8 = r8 >> r05;
        r122 = r122 + 1;
        r12 = this;
        r11 = r05;
        r03 = r18;
        r32 = r27;
        r42 = r28;
        r52 = r292;
        r22 = 0.1f;
    L35:
        th = move-exception;
        f5.f.z(r111, r211);
        throw th;
    L38:
        f5.f.f(r37, r20, r222, r232, null, 120);
        goto L39
    L27:
        if (((Boolean) r132.j.getValue()).booleanValue() == true) goto L29;
        r04 = 1.0f;
        goto L30
    L20:
        r18 = r03;
        goto L22
    L40:
        r18 = r03;
        r27 = r32;
        r28 = r42;
        r292 = r52;
        r05 = r11;
        goto L41
    L42:
        long[] r182 = r03;
        Object[] r272 = r32;
        Object[] r282 = r42;
        int r293 = r52;
        if (r10 != r11) goto L57;
        r52 = r293;
    L46:
        if (r7 == r52) goto L58;
        r7 = r7 + 1;
        r12 = this;
        r03 = r182;
        r32 = r272;
        r42 = r282;
        r22 = 0.1f;
        goto L8
    L58:
        return;
    L57:
        return;
    L45:
        r182 = r03;
        r272 = r32;
        r282 = r42;
        goto L46
    L48:
        return;
    }

    @Override // O.w
    public final void x0(z.l r32) {
        p r33 = (p) this.f4387C.e(r32);
        if (r33 == null) goto L6;
        Boolean r02 = Boolean.TRUE;
        r33.f4424k.setValue(r02);
        C1514n r03 = C1514n.f14137a;
        r33.f4423i.J(r03);
        return;
    }
}
