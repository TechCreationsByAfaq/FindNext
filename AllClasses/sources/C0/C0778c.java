package c0;

import S.C0464d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1507g;
import p5.AbstractC1545k;
import p5.C1553s;
import r.AbstractC1589G;
import r.C1585C;

/* renamed from: c0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0778c extends AbstractC0782g {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f9655n = null;

    /* renamed from: e, reason: collision with root package name */
    public final B5.c f9656e;

    /* renamed from: f, reason: collision with root package name */
    public final B5.c f9657f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public C1585C f9658h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f9659i;
    public k j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f9660k;

    /* renamed from: l, reason: collision with root package name */
    public int f9661l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9662m;

    static {
        f9655n = new int[0];
    }

    public C0778c(int r12, k r22, B5.c r32, B5.c r42) {
        super(r12, r22);
        this.f9656e = r32;
        this.f9657f = r42;
        this.j = k.f9680e;
        this.f9660k = f9655n;
        this.f9661l = 1;
    }

    public final void A(k r32) {
        Object r02 = m.f9689b;
        monitor-enter(r02);
        this.j = this.j.l(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void B(C1585C r12) {
        this.f9658h = r12;
    }

    public C0778c C(B5.c r10, B5.c r11) {
        if (this.f9671c == false) goto L5;
        C0464d.U("Cannot use a disposed snapshot");
        throw null;
    L5:
        if (this.f9662m == true) goto L7;
    L11:
        z(d());
        Object r02 = m.f9689b;
        monitor-enter(r02);
        int r22 = m.f9691d;     // Catch: Throwable -> L28
        m.f9691d = r22 + 1;     // Catch: Throwable -> L28
        m.f9690c = m.f9690c.m(r22);     // Catch: Throwable -> L28
        k r12 = e();     // Catch: Throwable -> L28
        r(r12.m(r22));     // Catch: Throwable -> L28
        C0779d r7 = new C0779d(r22, m.e(r12, d() + 1, r22), m.l(r10, x(), true), m.b(r11, i()), this);     // Catch: Throwable -> L28
        monitor-exit(r02);
        if (this.f9662m == false) goto L18;
    L27:
        return r7;
    L18:
        if (this.f9671c == true) goto L27;
        int r102 = d();
        monitor-enter(r02);
        int r112 = m.f9691d;     // Catch: Throwable -> L24
        m.f9691d = r112 + 1;     // Catch: Throwable -> L24
        q(r112);     // Catch: Throwable -> L24
        m.f9690c = m.f9690c.m(d());     // Catch: Throwable -> L24
        monitor-exit(r02);
        r(m.e(e(), r102 + 1, d()));
    L24:
        th = move-exception;
        throw th;
    L28:
        th = move-exception;
        throw th;
    L7:
        if (this.f9672d >= 0) goto L11;
        C0464d.V("Unsupported operation on a disposed or applied snapshot");
        throw null;
    }

    @Override // c0.AbstractC0782g
    public final void b() {
        m.f9690c = m.f9690c.e(d()).c(this.j);
    }

    @Override // c0.AbstractC0782g
    public void c() {
        if (this.f9671c == true) goto L14;
        this.f9671c = true;
        Object r02 = m.f9689b;
        monitor-enter(r02);
        int r12 = this.f9672d;     // Catch: Throwable -> L11
        if (r12 < 0) goto L9;
        m.v(r12);     // Catch: Throwable -> L11
        this.f9672d = -1;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r02);
        l();
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // c0.AbstractC0782g
    public /* bridge */ /* synthetic */ B5.c f() {
        return x();
    }

    @Override // c0.AbstractC0782g
    public boolean g() {
        return false;
    }

    @Override // c0.AbstractC0782g
    public int h() {
        return this.g;
    }

    @Override // c0.AbstractC0782g
    public B5.c i() {
        return this.f9657f;
    }

    @Override // c0.AbstractC0782g
    public void k() {
        this.f9661l++;
    }

    @Override // c0.AbstractC0782g
    public void l() {
        int r02 = this.f9661l;
        if (r02 <= 0) goto L5;
        boolean r22 = true;
    L7:
        if (r22 == false) goto L41;
        int r03 = r02 - 1;
        this.f9661l = r03;
        if (r03 == 0) goto L11;
        return;
    L11:
        if (this.f9662m == true) goto L51;
        C1585C r04 = w();
        if (r04 != null) goto L15;
    L39:
        a();
        return;
    L15:
        if (this.f9662m == true) goto L37;
        B(null);
        int r23 = d();
        Object[] r32 = r04.f14997b;
        long[] r05 = r04.f14996a;
        int r42 = r05.length - 2;
        if (r42 < 0) goto L39;
        int r52 = 0;
    L19:
        long r6 = r05[r52];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L35;
        int r8 = 8 - ((~(r52 - r42)) >>> 31);
        int r10 = 0;
    L22:
        if (r10 >= r8) goto L34;
        if ((255 & r6) >= 128) goto L33;
        AbstractC0771A r11 = ((y) r32[(r52 << 3) + r10]).c();
    L26:
        if (r11 == null) goto L33;
        int r12 = r11.f9634a;
        if (r12 != r23) goto L30;
    L31:
        r11.f9634a = 0;
    L32:
        r11 = r11.f9635b;
        goto L26
    L30:
        if (AbstractC1545k.q0(this.j, Integer.valueOf(r12)) == false) goto L32;
    L33:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L22
    L34:
        if (r8 != 8) goto L39;
    L35:
        if (r52 == r42) goto L39;
        r52 = r52 + 1;
        goto L19
    L37:
        C0464d.V("Unsupported operation on a snapshot that has been applied");
        throw null;
    L51:
        return;
    L41:
        C0464d.U("no pending nested snapshots");
        throw null;
    L5:
        r22 = false;
        goto L7
    }

    @Override // c0.AbstractC0782g
    public void m() {
        if (this.f9662m == false) goto L5;
        return;
    L5:
        if (this.f9671c == true) goto L10;
        u();
        return;
    }

    @Override // c0.AbstractC0782g
    public void n(y r22) {
        C1585C r02 = w();
        if (r02 != null) goto L5;
        int r03 = AbstractC1589G.f15004a;
        r02 = new C1585C();
        B(r02);
    L5:
        r02.a(r22);
    }

    @Override // c0.AbstractC0782g
    public final void o() {
        int r02 = this.f9660k.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        m.v(this.f9660k[r12]);
        r12 = r12 + 1;
        goto L3
    L5:
        int r03 = this.f9672d;
        if (r03 < 0) goto L10;
        m.v(r03);
        this.f9672d = -1;
        return;
    }

    @Override // c0.AbstractC0782g
    public void s(int r12) {
        this.g = r12;
    }

    @Override // c0.AbstractC0782g
    public AbstractC0782g t(B5.c r7) {
        if (this.f9671c == false) goto L5;
        C0464d.U("Cannot use a disposed snapshot");
        throw null;
    L5:
        if (this.f9662m == true) goto L7;
    L11:
        int r02 = d();
        z(d());
        Object r12 = m.f9689b;
        monitor-enter(r12);
        int r22 = m.f9691d;     // Catch: Throwable -> L28
        m.f9691d = r22 + 1;     // Catch: Throwable -> L28
        m.f9690c = m.f9690c.m(r22);     // Catch: Throwable -> L28
        C0780e r32 = new C0780e(r22, m.e(e(), r02 + 1, r22), m.l(r7, x(), true), this);     // Catch: Throwable -> L28
        monitor-exit(r12);
        if (this.f9662m == false) goto L18;
    L27:
        return r32;
    L18:
        if (this.f9671c == true) goto L27;
        int r72 = d();
        monitor-enter(r12);
        int r03 = m.f9691d;     // Catch: Throwable -> L24
        m.f9691d = r03 + 1;     // Catch: Throwable -> L24
        q(r03);     // Catch: Throwable -> L24
        m.f9690c = m.f9690c.m(d());     // Catch: Throwable -> L24
        monitor-exit(r12);
        r(m.e(e(), r72 + 1, d()));
    L24:
        th = move-exception;
        throw th;
    L28:
        th = move-exception;
        throw th;
    L7:
        if (this.f9672d >= 0) goto L11;
        C0464d.V("Unsupported operation on a disposed or applied snapshot");
        throw null;
    }

    public final void u() {
        z(d());
        if (this.f9662m == false) goto L5;
        return;
    L5:
        if (this.f9671c == true) goto L17;
        int r02 = d();
        Object r12 = m.f9689b;
        monitor-enter(r12);
        int r22 = m.f9691d;     // Catch: Throwable -> L11
        m.f9691d = r22 + 1;     // Catch: Throwable -> L11
        q(r22);     // Catch: Throwable -> L11
        m.f9690c = m.f9690c.m(d());     // Catch: Throwable -> L11
        monitor-exit(r12);
        r(m.e(e(), r02 + 1, d()));
        return;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r v() {
        C1585C r02 = w();
        if (r02 == null) goto L5;
        AtomicReference r32 = m.f9695i;
        HashMap r33 = m.c((C0778c) r32.get(), this, m.f9690c.e(((C0777b) r32.get()).f9670b));
    L6:
        C1553s r42 = C1553s.f14914a;
        Object r52 = m.f9689b;
        monitor-enter(r52);
        m.d(this);     // Catch: Throwable -> L18
        if (r02 != null) goto L11;
    L20:
        b();     // Catch: Throwable -> L18
        C0777b r34 = (C0777b) m.f9695i.get();     // Catch: Throwable -> L18
        m.w(r34, l.f9686c);     // Catch: Throwable -> L18
        C1585C r35 = r34.f9658h;     // Catch: Throwable -> L18
        if (r35 != null) goto L23;
    L26:
        r35 = null;
        C1553s r43 = r42;
    L27:
        monitor-exit(r52);
        this.f9662m = true;
        if (r35 == null) goto L35;
        U.f r6 = new U.f(r35);
        if (r35.g() == true) goto L35;
        int r7 = r43.size();
        int r8 = 0;
    L33:
        if (r8 >= r7) goto L35;
        ((B5.e) r43.get(r8)).invoke(r6, this);
        r8 = r8 + 1;
    L35:
        if (r02 != null) goto L37;
    L41:
        Object r44 = m.f9689b;
        monitor-enter(r44);
        o();     // Catch: Throwable -> L55
        m.g();     // Catch: Throwable -> L55
        if (r35 == null) goto L61;
        Object[] r14 = r35.f14997b;     // Catch: Throwable -> L55
        long[] r36 = r35.f14996a;     // Catch: Throwable -> L55
        int r15 = r36.length - 2;
        if (r15 < 0) goto L61;
        int r53 = 0;
    L48:
        long r62 = r36[r53];     // Catch: Throwable -> L55
        long[] r18 = r36;
        if (((((~r62) << 7) & r62) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L59;
        int r22 = 8 - ((~(r53 - r15)) >>> 31);     // Catch: Throwable -> L55
        int r37 = 0;
    L51:
        if (r37 >= r22) goto L58;
        if ((r62 & 255) >= 128) goto L57;
        m.r((y) r14[(r53 << 3) + r37]);     // Catch: Throwable -> L55
    L57:
        r62 = r62 >> 8;     // Catch: Throwable -> L55
        r37 = r37 + 1;     // Catch: Throwable -> L55
        goto L51
    L58:
        if (r22 != 8) goto L61;
    L59:
        if (r53 == r15) goto L61;
        r53 = r53 + 1;     // Catch: Throwable -> L55
        r36 = r18;
    L61:
        if (r02 == null) goto L79;
        Object[] r23 = r02.f14997b;     // Catch: Throwable -> L55
        long[] r03 = r02.f14996a;     // Catch: Throwable -> L55
        int r38 = r03.length - 2;
        if (r38 < 0) goto L79;
        int r54 = 0;
    L65:
        long r63 = r03[r54];     // Catch: Throwable -> L55
        if (((((~r63) << 7) & r63) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L77;
        int r142 = 8 - ((~(r54 - r38)) >>> 31);     // Catch: Throwable -> L55
        int r152 = 0;
    L68:
        if (r152 >= r142) goto L74;
        if ((r63 & 255) >= 128) goto L72;
        m.r((y) r23[(r54 << 3) + r152]);     // Catch: Throwable -> L55
    L72:
        r63 = r63 >> 8;     // Catch: Throwable -> L55
        r152 = r152 + 1;     // Catch: Throwable -> L55
        goto L68
    L74:
        if (r142 != 8) goto L79;
    L77:
        if (r54 == r38) goto L79;
        r54 = r54 + 1;     // Catch: Throwable -> L55
    L79:
        ArrayList r04 = this.f9659i;     // Catch: Throwable -> L55
        if (r04 == null) goto L84;
        int r24 = r04.size();     // Catch: Throwable -> L55
        int r55 = 0;
    L82:
        if (r55 >= r24) goto L84;
        m.r((y) r04.get(r55));     // Catch: Throwable -> L55
        r55 = r55 + 1;     // Catch: Throwable -> L55
    L84:
        this.f9659i = null;     // Catch: Throwable -> L55
        monitor-exit(r44);
        return i.f9673c;
    L55:
        th = move-exception;
        throw th;
    L37:
        if (r02.h() == false) goto L41;
        U.f r64 = new U.f(r02);
        int r72 = r43.size();
        int r82 = 0;
    L39:
        if (r82 >= r72) goto L41;
        ((B5.e) r43.get(r82)).invoke(r64, this);
        r82 = r82 + 1;
        goto L39
    L23:
        if (r35.h() == false) goto L26;
        r43 = m.g;     // Catch: Throwable -> L18
        goto L27
    L11:
        if (r02.f14999d == 0) goto L20;
        C0777b r45 = (C0777b) m.f9695i.get();     // Catch: Throwable -> L18
        r r39 = y(m.f9691d, r33, m.f9690c.e(r45.f9670b));     // Catch: Throwable -> L18
        if (r39.equals(i.f9673c) == true) goto L17;
        monitor-exit(r52);
        return r39;
    L17:
        b();     // Catch: Throwable -> L18
        m.w(r45, l.f9686c);     // Catch: Throwable -> L18
        r35 = r45.f9658h;     // Catch: Throwable -> L18
        B(null);     // Catch: Throwable -> L18
        r45.f9658h = null;     // Catch: Throwable -> L18
        r43 = m.g;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    L5:
        r33 = null;
        goto L6
    }

    public C1585C w() {
        return this.f9658h;
    }

    public B5.c x() {
        return this.f9656e;
    }

    public final r y(int r23, HashMap r24, k r25) {
        k r22 = e().m(d()).l(this.j);
        C1585C r32 = w();
        kotlin.jvm.internal.l.d(r32);
        Object[] r42 = r32.f14997b;
        long[] r52 = r32.f14996a;
        int r6 = r52.length - 2;
        if (r6 < 0) goto L60;
        int r9 = 0;
        ArrayList r10 = null;
        ArrayList r11 = null;
    L5:
        long r12 = r52[r9];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L56;
        int r15 = 8;
        int r14 = 8 - ((~(r9 - r6)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r14) goto L53;
        if ((r12 & 255) >= 128) goto L51;
        y r152 = (y) r42[(r9 << 3) + r8];
        AbstractC0771A r7 = r152.c();
        Object[] r19 = r42;
        long[] r20 = r52;
        AbstractC0771A r13 = m.t(r7, r23, r25);
        if (r13 != null) goto L14;
    L13:
        k r21 = r22;
    L50:
        int r26 = 8;
    L52:
        r12 = r12 >> r26;
        r8 = r8 + 1;
        r15 = r26;
        r42 = r19;
        r52 = r20;
        r22 = r21;
        goto L8
    L14:
        AbstractC0771A r43 = m.t(r7, d(), r22);
        if (r43 == null) goto L13;
        r21 = r22;
        if (r43.f9634a == 1) goto L50;
        if (r13.equals(r43) == true) goto L50;
        AbstractC0771A r27 = m.t(r7, d(), e());
        if (r27 == null) goto L48;
        if (r24 == null) goto L27;
        AbstractC0771A r53 = (AbstractC0771A) r24.get(r13);
        if (r53 == null) goto L27;
    L28:
        if (r53 == null) goto L30;
        if (r53.equals(r27) == true) goto L50;
        if (r53.equals(r13) == false) goto L41;
        if (r10 != null) goto L37;
        r10 = new ArrayList();
    L37:
        r10.add(new C1507g(r152, r13.b()));
        if (r11 != null) goto L40;
        r11 = new ArrayList();
    L40:
        r11.add(r152);
        goto L50
    L41:
        if (r10 != null) goto L44;
        r10 = new ArrayList();
    L44:
        if (r53.equals(r43) == true) goto L46;
        C1507g r16 = new C1507g(r152, r53);
    L47:
        r10.add(r16);
        goto L50
    L46:
        r16 = new C1507g(r152, r43.b());
        goto L47
    L30:
        return new h();
    L27:
        r53 = r152.e(r43, r13, r27);
        goto L28
    L48:
        m.s();
        throw null;
    L51:
        r21 = r22;
        r19 = r42;
        r20 = r52;
        r26 = r15;
        goto L52
    L53:
        k r212 = r22;
        Object[] r192 = r42;
        long[] r202 = r52;
        if (r14 != r15) goto L62;
    L57:
        if (r9 == r6) goto L59;
        r9 = r9 + 1;
        r42 = r192;
        r52 = r202;
        r22 = r212;
        goto L5
    L59:
        ArrayList r72 = r10;
        ArrayList r17 = r11;
    L61:
        r11 = r17;
        r10 = r72;
    L62:
        if (r10 == null) goto L73;
        u();
        int r02 = r10.size();
        int r18 = 0;
    L64:
        if (r18 >= r02) goto L73;
        C1507g r28 = (C1507g) r10.get(r18);
        y r44 = (y) r28.f14126a;
        AbstractC0771A r29 = (AbstractC0771A) r28.f14127b;
        r29.f9634a = d();
        Object r54 = m.f9689b;
        monitor-enter(r54);
        r29.f9635b = r44.c();     // Catch: Throwable -> L70
        r44.k(r29);     // Catch: Throwable -> L70
        monitor-exit(r54);
        r18 = r18 + 1;
    L70:
        th = move-exception;
        throw th;
    L73:
        if (r11 == null) goto L84;
        int r03 = r11.size();
        int r82 = 0;
    L75:
        if (r82 >= r03) goto L77;
        r32.j((y) r11.get(r82));
        r82 = r82 + 1;
        goto L75
    L77:
        ArrayList r04 = this.f9659i;
        if (r04 == null) goto L81;
        r11 = AbstractC1545k.C0(r04, r11);
    L81:
        this.f9659i = r11;
    L84:
        return i.f9673c;
    L56:
        r212 = r22;
        r192 = r42;
        r202 = r52;
        goto L57
    L60:
        r17 = null;
        r72 = null;
        goto L61
    }

    public final void z(int r32) {
        Object r02 = m.f9689b;
        monitor-enter(r02);
        this.j = this.j.m(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
