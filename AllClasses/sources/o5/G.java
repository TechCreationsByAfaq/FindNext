package O5;

import L5.C0301j;
import L5.C0309n;
import L5.InterfaceC0302j0;
import java.util.Arrays;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public class G extends P5.b implements z, InterfaceC0382h, P5.q {

    /* renamed from: e, reason: collision with root package name */
    public final int f4640e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4641f;

    /* renamed from: l, reason: collision with root package name */
    public final N5.a f4642l;

    /* renamed from: m, reason: collision with root package name */
    public Object[] f4643m;

    /* renamed from: n, reason: collision with root package name */
    public long f4644n;

    /* renamed from: o, reason: collision with root package name */
    public long f4645o;

    /* renamed from: p, reason: collision with root package name */
    public int f4646p;

    /* renamed from: q, reason: collision with root package name */
    public int f4647q;

    public G(int r12, int r22, N5.a r32) {
        this.f4640e = r12;
        this.f4641f = r22;
        this.f4642l = r32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [P5.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [O5.G] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [O5.i] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [P5.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [O5.I] */
    /* JADX WARN: Type inference failed for: r9v8, types: [O5.I] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ae -> B:16:0x0034). Please report as a decompilation issue!!! */
    public static void i(G r8, InterfaceC0383i r9, InterfaceC1690d r10) {
        if ((r10 instanceof F) == false) goto L7;
        F r02 = (F) r10;
        int r12 = r02.f4639l;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4639l = r12 - Integer.MIN_VALUE;
    L8:
        Object r102 = r02.f4637e;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4639l;
        if (r22 != 0) goto L11;
        K2.h.R(r102);
        I r103 = (I) r8.a();
        InterfaceC0383i r104 = r9;
        r9 = r103;
    L50:
        InterfaceC0302j0 r23 = (InterfaceC0302j0) r02.getContext().get(L5.A.f3530b);     // Catch: Throwable -> L46
        I r92 = r9;
    L31:
        ?? r52 = r8;
        InterfaceC0302j0 r82 = r23;
        InterfaceC0383i r24 = r104;
        r9 = r92;
    L32:
        Object r105 = r52.u(r9);     // Catch: Throwable -> L17
        if (r105 != H.f4648a) goto L37;
        r02.f4633a = r52;     // Catch: Throwable -> L17
        r02.f4634b = r24;     // Catch: Throwable -> L17
        r02.f4635c = r9;     // Catch: Throwable -> L17
        r02.f4636d = r82;     // Catch: Throwable -> L17
        r02.f4639l = 2;     // Catch: Throwable -> L17
        if (r52.g(r9, r02) != r13) goto L32;
        return;
    L37:
        if (r82 != null) goto L39;
    L43:
        r02.f4633a = r52;     // Catch: Throwable -> L17
        r02.f4634b = r24;     // Catch: Throwable -> L17
        r02.f4635c = r9;     // Catch: Throwable -> L17
        r02.f4636d = r82;     // Catch: Throwable -> L17
        r02.f4639l = 3;     // Catch: Throwable -> L17
        G r53 = r52;
        I r93 = r9;
        if (r24.b(r105, r02) == r13) goto L45;
    L16:
        r104 = r24;
        r23 = r82;
        r8 = r53;
        r92 = r93;
        goto L31
    L45:
        return;
    L39:
        if (r82.isActive() == true) goto L43;
        throw r82.getCancellationException();     // Catch: Throwable -> L17
    L46:
        th = move-exception;
        r52 = r8;
        th = th;
    L48:
        r52.e(r9);
        throw th;
    L11:
        if (r22 == 1) goto L24;
        if (r22 == 2) goto L21;
        if (r22 != 3) goto L20;
        r82 = r02.f4636d;
        I r94 = r02.f4635c;
        r24 = r02.f4634b;
        G r54 = r02.f4633a;
        K2.h.R(r102);     // Catch: Throwable -> L17
        r53 = r54;
        r93 = r94;
        goto L16
    L20:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L21:
        r82 = r02.f4636d;
        I r95 = r02.f4635c;
        r24 = r02.f4634b;
        G r55 = r02.f4633a;
        K2.h.R(r102);     // Catch: Throwable -> L17
        r52 = r55;
        r9 = r95;
        goto L32
    L24:
        r9 = r02.f4635c;
        InterfaceC0383i r83 = r02.f4634b;
        G r25 = r02.f4633a;
        K2.h.R(r102);     // Catch: Throwable -> L27
        r104 = r83;
        r8 = r25;
        r9 = r9;
    L27:
        th = th;
        r52 = r25;
    L17:
        th = th;
    L7:
        r02 = new F(r8, r10);
        goto L8
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r10, InterfaceC1690d r11) {
        if (n(r10) == true) goto L39;
        C0309n r6 = new C0309n(1, AbstractC1693g.H(r11));
        r6.s();
        InterfaceC1690d[] r112 = P5.c.f5607a;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (s(r10) == false) goto L12;
        r6.resumeWith(C1514n.f14137a);     // Catch: Throwable -> L10
        InterfaceC1690d[] r102 = p(r112);     // Catch: Throwable -> L10
        E r113 = null;
    L16:
        monitor-exit(this);
        if (r113 == null) goto L19;
        r6.v(new C0301j(r113, 2));
    L19:
        int r114 = r102.length;
        int r02 = 0;
    L20:
        if (r02 >= r114) goto L25;
        InterfaceC1690d r12 = r102[r02];
        if (r12 == null) goto L24;
        r12.resumeWith(C1514n.f14137a);
    L24:
        r02 = r02 + 1;
        goto L20
    L25:
        Object r103 = r6.r();
        EnumC1740a r115 = EnumC1740a.f15587a;
        if (r103 == r115) goto L29;
        r103 = C1514n.f14137a;
    L29:
        if (r103 != r115) goto L32;
        return r103;
    L32:
        return C1514n.f14137a;
    L12:
        E r8 = new E(this, (this.f4646p + this.f4647q) + q(), r10, r6);     // Catch: Throwable -> L10
        o(r8);     // Catch: Throwable -> L10
        this.f4647q++;
        if (this.f4641f != 0) goto L15;
        r112 = p(r112);     // Catch: Throwable -> L10
    L15:
        r102 = r112;
        r113 = r8;
        goto L16
    L39:
        return C1514n.f14137a;
    }

    @Override // P5.b
    public final P5.d c() {
        I r02 = new I();
        r02.f4651a = -1;
        return r02;
    }

    @Override // P5.b
    public final P5.d[] d() {
        return new I[2];
    }

    public final Object g(I r6, F r7) {
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r7));
        r02.s();
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (t(r6) >= 0) goto L7;
        r6.f4652b = r02;     // Catch: Throwable -> L14
    L8:
        monitor-exit(this);
        Object r62 = r02.r();
        if (r62 != EnumC1740a.f15587a) goto L13;
        return r62;
    L13:
        return C1514n.f14137a;
    L7:
        r02.resumeWith(C1514n.f14137a);     // Catch: Throwable -> L14
        goto L8
    }

    public final void h() {
        if (this.f4641f == 0) goto L5;
    L7:
        Object[] r02 = this.f4643m;
        kotlin.jvm.internal.l.d(r02);
    L9:
        if (this.f4647q <= 0) goto L13;
        long r22 = q();
        int r42 = this.f4646p;
        int r52 = this.f4647q;
        if (r02[((int) ((r22 + (r42 + r52)) - 1)) & (r02.length - 1)] != H.f4648a) goto L16;
        this.f4647q = r52 - 1;
        H.d(r02, q() + (this.f4646p + this.f4647q), null);
        goto L9
    L16:
        return;
    L13:
        return;
    L5:
        if (this.f4647q > 1) goto L7;
    }

    @Override // P5.q
    public final InterfaceC0382h j(InterfaceC1696j r12, int r22, N5.a r32) {
        return H.m(this, r12, r22, r32);
    }

    @Override // O5.InterfaceC0382h
    public final Object k(InterfaceC0383i r12, InterfaceC1690d r22) {
        i(this, r12, r22);
        return EnumC1740a.f15587a;
    }

    @Override // O5.z
    public final void l() {
        monitor-enter(this);
        v(q() + this.f4646p, this.f4645o, q() + this.f4646p, (q() + this.f4646p) + this.f4647q);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void m() {
        Object[] r02 = this.f4643m;
        kotlin.jvm.internal.l.d(r02);
        H.d(r02, q(), null);
        this.f4646p--;
        long r03 = q() + 1;
        if (this.f4644n >= r03) goto L6;
        this.f4644n = r03;
    L6:
        if (this.f4645o < r03) goto L8;
        return;
    L8:
        if (this.f5604b == 0) goto L21;
        P5.d[] r22 = this.f5603a;
        if (r22 == null) goto L21;
        int r32 = r22.length;
        int r42 = 0;
    L12:
        if (r42 >= r32) goto L21;
        P5.d r52 = r22[r42];
        if (r52 == null) goto L20;
        I r53 = (I) r52;
        long r6 = r53.f4651a;
        if (r6 < 0) goto L20;
        if (r6 >= r03) goto L20;
        r53.f4651a = r03;
    L20:
        r42 = r42 + 1;
    L21:
        this.f4645o = r03;
    }

    @Override // O5.z
    public final boolean n(Object r6) {
        InterfaceC1690d[] r02 = P5.c.f5607a;
        monitor-enter(this);
        int r12 = 0;
        if (s(r6) == false) goto L10;
        r02 = p(r02);     // Catch: Throwable -> L8
        boolean r62 = true;
    L11:
        monitor-exit(this);
        int r22 = r02.length;
    L13:
        if (r12 >= r22) goto L18;
        InterfaceC1690d r32 = r02[r12];
        if (r32 == null) goto L17;
        r32.resumeWith(C1514n.f14137a);
    L17:
        r12 = r12 + 1;
        goto L13
    L18:
        return r62;
    L10:
        r62 = false;
    L8:
        th = move-exception;
        throw th;
    }

    public final void o(Object r7) {
        int r02 = this.f4646p + this.f4647q;
        Object[] r12 = this.f4643m;
        if (r12 != null) goto L6;
        r12 = r(null, 0, 2);
    L8:
        H.d(r12, q() + r02, r7);
        return;
    L6:
        if (r02 < r12.length) goto L8;
        r12 = r(r12, r02, r12.length * 2);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    public final InterfaceC1690d[] p(InterfaceC1690d[] r11) {
        int r02 = r11.length;
        if (this.f5604b == 0) goto L21;
        P5.d[] r12 = this.f5603a;
        if (r12 == null) goto L21;
        int r22 = r12.length;
        int r32 = 0;
        r11 = r11;
    L7:
        if (r32 >= r22) goto L21;
        P5.d r42 = r12[r32];
        if (r42 == null) goto L19;
        I r43 = (I) r42;
        C0309n r52 = r43.f4652b;
        if (r52 == null) goto L19;
        if (t(r43) < 0) goto L19;
        int r6 = r11.length;
        r11 = r11;
        if (r02 < r6) goto L18;
        ?? r112 = Arrays.copyOf(r11, Math.max(2, r11.length * 2));
        kotlin.jvm.internal.l.f(r112, "copyOf(...)");
        r11 = r112;
    L18:
        r11[r02] = r52;
        r43.f4652b = null;
        r02 = r02 + 1;
    L19:
        r32 = r32 + 1;
        r11 = r11;
    L21:
        return r11;
    }

    public final long q() {
        return Math.min(this.f4645o, this.f4644n);
    }

    public final Object[] r(Object[] r8, int r9, int r10) {
        if (r10 <= 0) goto L11;
        Object[] r102 = new Object[r10];
        this.f4643m = r102;
        if (r8 != null) goto L6;
        return r102;
    L6:
        long r02 = q();
        int r22 = 0;
    L7:
        if (r22 >= r9) goto L9;
        long r32 = r22 + r02;
        H.d(r102, r32, r8[((int) r32) & (r8.length - 1)]);
        r22 = r22 + 1;
        goto L7
    L9:
        return r102;
    L11:
        throw new IllegalStateException("Buffer size overflow");
    }

    public final boolean s(Object r13) {
        int r02 = this.f5604b;
        int r12 = this.f4640e;
        if (r02 != 0) goto L11;
        if (r12 == 0) goto L10;
        o(r13);
        int r03 = this.f4646p + 1;
        this.f4646p = r03;
        if (r03 <= r12) goto L9;
        m();
    L9:
        this.f4645o = q() + this.f4646p;
    L10:
        return true;
    L11:
        int r04 = this.f4646p;
        int r22 = this.f4641f;
        if (r04 >= r22) goto L14;
    L25:
        o(r13);
        int r05 = this.f4646p + 1;
        this.f4646p = r05;
        if (r05 <= r22) goto L28;
        m();
    L28:
        long r23 = q() + this.f4646p;
        long r42 = this.f4644n;
        if (((int) (r23 - r42)) <= r12) goto L31;
        v(r42 + 1, this.f4645o, q() + this.f4646p, (q() + this.f4646p) + this.f4647q);
    L31:
        return true;
    L14:
        if (this.f4645o > this.f4644n) goto L25;
        int r06 = this.f4642l.ordinal();
        if (r06 == 0) goto L23;
        if (r06 == 1) goto L25;
        if (r06 != 2) goto L22;
        return true;
    L22:
        throw new I0.f();
    L23:
        return false;
    }

    public final long t(I r7) {
        long r02 = r7.f4651a;
        if (r02 >= (q() + this.f4646p)) goto L6;
        return r02;
    L6:
        if (this.f4641f <= 0) goto L9;
        return -1;
    L9:
        if (r02 <= q()) goto L12;
        return -1;
    L12:
        if (this.f4647q != 0) goto L14;
        return -1;
    L14:
        return r02;
    }

    public final Object u(I r9) {
        InterfaceC1690d[] r02 = P5.c.f5607a;
        monitor-enter(this);
        long r12 = t(r9);     // Catch: Throwable -> L7
        if (r12 >= 0) goto L9;
        Object r92 = H.f4648a;     // Catch: Throwable -> L7
    L14:
        monitor-exit(this);
        int r13 = r02.length;
        int r22 = 0;
    L16:
        if (r22 >= r13) goto L21;
        InterfaceC1690d r32 = r02[r22];
        if (r32 == null) goto L20;
        r32.resumeWith(C1514n.f14137a);
    L20:
        r22 = r22 + 1;
        goto L16
    L21:
        return r92;
    L9:
        long r33 = r9.f4651a;     // Catch: Throwable -> L7
        Object[] r03 = this.f4643m;     // Catch: Throwable -> L7
        kotlin.jvm.internal.l.d(r03);     // Catch: Throwable -> L7
        Object r04 = r03[((int) r12) & (r03.length - 1)];     // Catch: Throwable -> L7
        if ((r04 instanceof E) == false) goto L12;
        r04 = ((E) r04).f4631c;     // Catch: Throwable -> L7
    L12:
        r9.f4651a = r12 + 1;     // Catch: Throwable -> L7
        Object r7 = r04;
        r02 = w(r33);     // Catch: Throwable -> L7
        r92 = r7;
    L7:
        th = move-exception;
        throw th;
    }

    public final void v(long r7, long r9, long r11, long r13) {
        long r02 = Math.min(r9, r7);
        long r22 = q();
    L4:
        if (r22 >= r02) goto L6;
        Object[] r42 = this.f4643m;
        kotlin.jvm.internal.l.d(r42);
        H.d(r42, r22, null);
        r22 = r22 + 1;
        goto L4
    L6:
        this.f4644n = r7;
        this.f4645o = r9;
        this.f4646p = (int) (r11 - r02);
        this.f4647q = (int) (r13 - r11);
    }

    public final InterfaceC1690d[] w(long r23) {
        long r02 = this.f4645o;
        InterfaceC1690d[] r12 = P5.c.f5607a;
        if (r23 <= r02) goto L5;
        return r12;
    L5:
        long r22 = q();
        long r42 = this.f4646p + r22;
        int r03 = this.f4641f;
        if (r03 != 0) goto L11;
        if (this.f4647q <= 0) goto L11;
        r42 = r42 + 1;
    L11:
        if (this.f5604b == 0) goto L25;
        P5.d[] r8 = this.f5603a;
        if (r8 == null) goto L25;
        int r11 = r8.length;
        int r122 = 0;
    L15:
        if (r122 >= r11) goto L25;
        P5.d r13 = r8[r122];
        if (r13 == null) goto L23;
        long r132 = ((I) r13).f4651a;
        if (r132 < 0) goto L23;
        if (r132 >= r42) goto L23;
        r42 = r132;
    L23:
        r122 = r122 + 1;
    L25:
        if (r42 > this.f4645o) goto L27;
        return r12;
    L27:
        long r112 = q() + this.f4646p;
        if (this.f5604b <= 0) goto L30;
        int r82 = Math.min(this.f4647q, r03 - ((int) (r112 - r42)));
    L31:
        long r133 = this.f4647q + r112;
        C.y r15 = H.f4648a;
        if (r82 <= 0) goto L45;
        r12 = new InterfaceC1690d[r82];
        Object[] r10 = this.f4643m;
        kotlin.jvm.internal.l.d(r10);
        long r16 = r42;
        long r43 = r112;
        long r6 = r43;
        int r113 = 0;
    L35:
        if (r6 >= r133) goto L44;
        long r18 = r133;
        Object r123 = r10[((int) r6) & (r10.length - 1)];
        if (r123 == r15) goto L42;
        kotlin.jvm.internal.l.e(r123, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
        E r124 = (E) r123;
        int r134 = r113 + 1;
        r12[r113] = r124.f4632d;
        H.d(r10, r6, r15);
        H.d(r10, r43, r124.f4631c);
        long r20 = 1;
        r112 = r43 + 1;
        if (r134 >= r82) goto L41;
        r43 = r112;
        r113 = r134;
    L43:
        r6 = r6 + r20;
        r133 = r18;
    L41:
        InterfaceC1690d[] r102 = r12;
    L46:
        int r14 = (int) (r112 - r22);
        if (this.f5604b != 0) goto L49;
        long r32 = r112;
    L50:
        long r17 = Math.max(this.f4644n, r112 - Math.min(this.f4640e, r14));
        if (r03 == 0) goto L53;
    L57:
        v(r17, r32, r112, r18);
        h();
        if (r102.length != 0) goto L61;
        return r102;
    L61:
        return p(r102);
    L53:
        if (r17 >= r18) goto L57;
        Object[] r04 = this.f4643m;
        kotlin.jvm.internal.l.d(r04);
        if (kotlin.jvm.internal.l.c(r04[((int) r17) & (r04.length - 1)], r15) == false) goto L57;
        r112 = r112 + 1;
        r17 = r17 + 1;
        goto L57
    L49:
        r32 = r16;
        goto L50
    L42:
        r20 = 1;
        goto L43
    L44:
        r18 = r133;
        r102 = r12;
        r112 = r43;
        goto L46
    L45:
        r16 = r42;
        r18 = r133;
        goto L41
    L30:
        r82 = this.f4647q;
        goto L31
    }
}
