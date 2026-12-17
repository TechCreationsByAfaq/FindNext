package S;

import c0.AbstractC0771A;
import c0.AbstractC0782g;

/* loaded from: classes.dex */
public final class C extends c0.z implements Q0 {

    /* renamed from: b, reason: collision with root package name */
    public final B5.a f6322b;

    /* renamed from: c, reason: collision with root package name */
    public final F0 f6323c;

    /* renamed from: d, reason: collision with root package name */
    public B f6324d;

    public C(B5.a r12, F0 r22) {
        this.f6322b = r12;
        this.f6323c = r22;
        this.f6324d = new B();
    }

    @Override // c0.y
    public final AbstractC0771A c() {
        return this.f6324d;
    }

    public final B f(B r21, AbstractC0782g r22, boolean r23, B5.a r24) {
        B r02 = r21;
        if (r02.c(this, r22) == false) goto L49;
        if (r23 == false) goto L48;
        U.d r25 = C0464d.D();
        int r32 = r25.f6956c;
        if (r32 <= 0) goto L103;
        Object[] r42 = r25.f6954a;
        int r52 = 0;
    L8:
        ((C0486o) r42[r52]).b();
        r52 = r52 + 1;
        if (r52 < r32) goto L8;
    L103:
        r.w r33 = r02.f6319e;     // Catch: Throwable -> L13
        B.O r43 = G0.f6331a;     // Catch: Throwable -> L13
        a0.b r53 = (a0.b) r43.get();     // Catch: Throwable -> L13
        if (r53 != null) goto L15;
        r53 = new a0.b();     // Catch: Throwable -> L13
        r43.J(r53);     // Catch: Throwable -> L13
    L15:
        int r44 = r53.f7648a;     // Catch: Throwable -> L13
        Object[] r6 = r33.f15078b;     // Catch: Throwable -> L13
        int[] r10 = r33.f15079c;     // Catch: Throwable -> L13
        long[] r34 = r33.f15077a;     // Catch: Throwable -> L13
        int r11 = r34.length - 2;
        if (r11 < 0) goto L34;
        int r12 = 0;
    L18:
        long r13 = r34[r12];     // Catch: Throwable -> L13
        if (((((~r13) << 7) & r13) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L32;
        int r9 = 8;
        int r8 = 8 - ((~(r12 - r11)) >>> 31);     // Catch: Throwable -> L13
        int r15 = 0;
    L21:
        if (r15 >= r8) goto L31;
        if ((r13 & 255) >= 128) goto L28;
        int r16 = (r12 << 3) + r15;     // Catch: Throwable -> L13
        c0.y r92 = (c0.y) r6[r16];     // Catch: Throwable -> L13
        r53.f7648a = r44 + r10[r16];     // Catch: Throwable -> L13
        B5.c r14 = r22.f();     // Catch: Throwable -> L13
        if (r14 == null) goto L27;
        r14.invoke(r92);     // Catch: Throwable -> L13
    L27:
        int r17 = 8;
    L29:
        r13 = r13 >> r17;     // Catch: Throwable -> L13
        r15 = r15 + 1;     // Catch: Throwable -> L13
        r9 = r17;
        goto L21
    L28:
        r17 = r9;
        goto L29
    L31:
        if (r8 != r9) goto L34;
    L32:
        if (r12 == r11) goto L34;
        r12 = r12 + 1;     // Catch: Throwable -> L13
    L34:
        r53.f7648a = r44;     // Catch: Throwable -> L13
        int r18 = r25.f6956c;
        if (r18 <= 0) goto L48;
        Object[] r26 = r25.f6954a;
        int r93 = 0;
    L38:
        ((C0486o) r26[r93]).a();
        r93 = r93 + 1;
        if (r93 < r18) goto L38;
    L13:
        th = move-exception;
        int r19 = r25.f6956c;
        if (r19 <= 0) goto L47;
        Object[] r27 = r25.f6954a;
        int r94 = 0;
    L44:
        ((C0486o) r27[r94]).a();
        r94 = r94 + 1;
        if (r94 < r19) goto L44;
    L47:
        throw th;
    L48:
        return r02;
    L49:
        r.w r82 = new r.w();
        B.O r110 = G0.f6331a;
        a0.b r28 = (a0.b) r110.get();
        if (r28 != null) goto L52;
        r28 = new a0.b();
        r110.J(r28);
    L52:
        a0.b r95 = r28;
        int r102 = r95.f7648a;
        U.d r112 = C0464d.D();
        int r111 = r112.f6956c;
        if (r111 <= 0) goto L105;
        Object[] r29 = r112.f6954a;
        int r35 = 0;
    L55:
        ((C0486o) r29[r35]).b();
        r35 = r35 + 1;
        if (r35 < r111) goto L55;
    L105:
        r95.f7648a = r102 + 1;     // Catch: Throwable -> L92
        Object r113 = c0.r.e(new A.m0(this, r95, r82, r102, 4), r24);     // Catch: Throwable -> L92
        r95.f7648a = r102;     // Catch: Throwable -> L92
        int r210 = r112.f6956c;
        if (r210 <= 0) goto L64;
        Object[] r36 = r112.f6954a;
        int r96 = 0;
    L62:
        ((C0486o) r36[r96]).a();
        r96 = r96 + 1;
        if (r96 < r210) goto L62;
    L64:
        Object r211 = c0.m.f9689b;
        monitor-enter(r211);
        AbstractC0782g r37 = c0.m.k();     // Catch: Throwable -> L73
        Object r45 = r02.f6320f;     // Catch: Throwable -> L73
        if (r45 == B.f6316h) goto L75;
        F0 r54 = this.f6323c;     // Catch: Throwable -> L73
        if (r54 == null) goto L75;
        if (r54.a(r113, r45) != true) goto L75;
        r02.f6319e = r82;     // Catch: Throwable -> L73
        r02.g = r02.d(this, r37);     // Catch: Throwable -> L73
    L76:
        monitor-exit(r211);
        a0.b r114 = (a0.b) G0.f6331a.get();
        if (r114 != null) goto L80;
    L89:
        return r02;
    L80:
        if (r114.f7648a != 0) goto L89;
        c0.m.k().m();
        monitor-enter(r211);
        AbstractC0782g r115 = c0.m.k();     // Catch: Throwable -> L86
        r02.f6317c = r115.d();     // Catch: Throwable -> L86
        r02.f6318d = r115.h();     // Catch: Throwable -> L86
        monitor-exit(r211);
    L86:
        th = move-exception;
        throw th;
    L75:
        r02 = (B) c0.m.n(this.f6324d, this, r37);     // Catch: Throwable -> L73
        r02.f6319e = r82;     // Catch: Throwable -> L73
        r02.g = r02.d(this, r37);     // Catch: Throwable -> L73
        r02.f6320f = r113;     // Catch: Throwable -> L73
    L73:
        th = move-exception;
        throw th;
    L92:
        th = move-exception;
        int r116 = r112.f6956c;
        if (r116 <= 0) goto L99;
        Object[] r212 = r112.f6954a;
        int r97 = 0;
    L96:
        ((C0486o) r212[r97]).a();
        r97 = r97 + 1;
        if (r97 < r116) goto L96;
    L99:
        throw th;
    }

    public final B g() {
        AbstractC0782g r02 = c0.m.k();
        return f((B) c0.m.j(this.f6324d, r02), r02, false, this.f6322b);
    }

    @Override // S.Q0
    public final Object getValue() {
        B5.c r02 = c0.m.k().f();
        if (r02 == null) goto L5;
        r02.invoke(this);
    L5:
        AbstractC0782g r03 = c0.m.k();
        return f((B) c0.m.j(this.f6324d, r03), r03, true, this.f6322b).f6320f;
    }

    @Override // c0.y
    public final void k(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f6324d = (B) r22;
    }

    public final String toString() {
        B r02 = (B) c0.m.i(this.f6324d);
        StringBuilder r03 = new StringBuilder("DerivedState(value=");
        B r12 = (B) c0.m.i(this.f6324d);
        if (r12.c(this, c0.m.k()) == false) goto L5;
        String r13 = String.valueOf(r12.f6320f);
    L6:
        r03.append(r13);
        r03.append(")@");
        r03.append(hashCode());
        return r03.toString();
    L5:
        r13 = "<Not calculated>";
        goto L6
    }
}
