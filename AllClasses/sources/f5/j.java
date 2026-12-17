package f5;

import A.AbstractC0028w;
import O5.K;
import c5.AbstractC0811E;
import c5.AbstractC0812F;
import c5.AbstractC0819g;
import c5.U;
import c5.X;
import c5.Z;
import c5.j0;
import e5.AbstractC1029c;
import e5.AbstractC1033d0;
import e5.AbstractC1042g0;
import e5.AbstractC1084u1;
import e5.C1028b1;
import e5.C1081t1;
import e5.C1098z0;
import e5.EnumC1082u;
import e5.RunnableC1023a;
import e5.c2;
import e5.f2;
import h5.C1145b;
import h5.EnumC1144a;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import m5.AbstractC1379b;
import m5.C1378a;
import m5.C1380c;

/* loaded from: classes.dex */
public final class j extends AbstractC1042g0 implements v {

    /* renamed from: A, reason: collision with root package name */
    public boolean f12017A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f12018B;

    /* renamed from: C, reason: collision with root package name */
    public int f12019C;

    /* renamed from: D, reason: collision with root package name */
    public int f12020D;

    /* renamed from: E, reason: collision with root package name */
    public final C1117d f12021E;

    /* renamed from: F, reason: collision with root package name */
    public final K f12022F;

    /* renamed from: G, reason: collision with root package name */
    public final n f12023G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f12024H;

    /* renamed from: I, reason: collision with root package name */
    public final C1380c f12025I;

    /* renamed from: J, reason: collision with root package name */
    public w f12026J;

    /* renamed from: K, reason: collision with root package name */
    public int f12027K;
    public final /* synthetic */ k L;

    /* renamed from: v, reason: collision with root package name */
    public final int f12028v;

    /* renamed from: w, reason: collision with root package name */
    public final Object f12029w;

    /* renamed from: x, reason: collision with root package name */
    public ArrayList f12030x;

    /* renamed from: y, reason: collision with root package name */
    public final Y5.g f12031y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f12032z;

    public j(k r12, int r22, c2 r32, Object r42, C1117d r52, K r6, n r7, int r8) {
        this.L = r12;
        super(r22, r32, r12.f11612c);
        this.f11673s = X2.b.f7293b;
        this.f12031y = new Y5.g();
        this.f12032z = false;
        this.f12017A = false;
        this.f12018B = false;
        this.f12024H = true;
        this.f12027K = -1;
        v0.c.t(r42, "lock");
        this.f12029w = r42;
        this.f12021E = r52;
        this.f12022F = r6;
        this.f12023G = r7;
        this.f12019C = r8;
        this.f12020D = r8;
        this.f12028v = r8;
        AbstractC1379b.f13436a.getClass();
        this.f12025I = C1378a.f13434a;
    }

    public static void k(j r13, Z r14, String r15) {
        k r12 = r13.L;
        String r22 = r12.f12036m;
        boolean r32 = r12.f12040q;
        n r42 = r13.f12023G;
        if (r42.f12048B != null) goto L5;
        boolean r52 = true;
    L6:
        C1145b r7 = e.f11983a;
        v0.c.t(r14, "headers");
        v0.c.t(r15, "defaultPath");
        v0.c.t(r22, "authority");
        r14.a(AbstractC1033d0.f11634i);
        r14.a(AbstractC1033d0.j);
        U r72 = AbstractC1033d0.f11635k;
        r14.a(r72);
        ArrayList r8 = new ArrayList(r14.f9920b + 7);
        if (r52 == false) goto L9;
        r8.add(e.f11984b);
    L10:
        if (r32 == false) goto L12;
        r8.add(e.f11986d);
    L13:
        r8.add(new C1145b(C1145b.f12258h, r22));
        r8.add(new C1145b(C1145b.f12257f, r15));
        r8.add(new C1145b(r72.f9912a, r12.f12034k));
        r8.add(e.f11987e);
        r8.add(e.f11988f);
        Logger r152 = f2.f11668a;
        Charset r153 = AbstractC0811E.f9880a;
        int r154 = r14.f9920b * 2;
        byte[][] r23 = new byte[r154][];
        Object[] r33 = r14.f9919a;
        if ((r33 instanceof byte[][]) == false) goto L16;
        System.arraycopy(r33, 0, r23, 0, r154);
    L24:
        int r142 = 0;
        int r34 = 0;
    L25:
        if (r142 >= r154) goto L41;
        byte[] r53 = r23[r142];
        byte[] r73 = r23[r142 + 1];
        if (f2.a(r53, f2.f11669b) == false) goto L30;
        r23[r34] = r53;
        r23[r34 + 1] = AbstractC0811E.f9881b.c(r73).getBytes(X2.b.f7292a);
    L29:
        r34 = r34 + 2;
    L40:
        r142 = r142 + 2;
        goto L25
    L30:
        int r9 = r73.length;
        int r10 = 0;
    L31:
        if (r10 >= r9) goto L39;
        byte r11 = r73[r10];
        if (r11 < 32) goto L38;
        if (r11 > 126) goto L38;
        r10 = r10 + 1;
    L38:
        StringBuilder r54 = S0.r.v("Metadata key=", new String(r53, X2.b.f7292a), ", value=");
        r54.append(Arrays.toString(r73));
        r54.append(" contains invalid ASCII characters");
        f2.f11668a.warning(r54.toString());
        goto L40
    L39:
        r23[r34] = r53;
        r23[r34 + 1] = r73;
        goto L29
    L41:
        if (r34 == r154) goto L44;
        r23 = (byte[][]) Arrays.copyOfRange(r23, 0, r34);
    L44:
        int r143 = 0;
    L46:
        if (r143 >= r23.length) goto L54;
        Y5.j r155 = Y5.j.g(r23[r143]);
        byte[] r35 = r155.f7557a;
        if (r35.length == 0) goto L53;
        if (r35[0] == 58) goto L53;
        r8.add(new C1145b(r155, Y5.j.g(r23[r143 + 1])));
    L53:
        r143 = r143 + 2;
        goto L46
    L54:
        r13.f12030x = r8;
        j0 r132 = r42.f12078v;
        if (r132 == null) goto L58;
        r12.f12037n.g(r132, EnumC1082u.f11819d, true, new Z());
        return;
    L58:
        if (r42.f12070n.size() < r42.f12049C) goto L67;
        r42.f12050D.add(r12);
        if (r42.f12082z == true) goto L65;
        r42.f12082z = true;
        C1098z0 r133 = r42.f12052F;
        if (r133 == null) goto L65;
        r133.b();
    L65:
        if (r12.f11614e == false) goto L82;
        r42.M.c(r12, true);
        return;
    L82:
        return;
    L67:
        r42.w(r12);
        return;
    L16:
        int r36 = 0;
    L18:
        if (r36 >= r14.f9920b) goto L24;
        int r55 = r36 * 2;
        r23[r55] = r14.e(r36);
        int r56 = r55 + 1;
        Object r74 = r14.f9919a[r56];
        if ((r74 instanceof byte[]) == false) goto L22;
        r23[r56] = (byte[]) r74;
        r36 = r36 + 1;
        goto L18
    L22:
        AbstractC0028w.s(r74);
        throw null;
    L12:
        r8.add(e.f11985c);
        goto L13
    L9:
        r8.add(e.f11983a);
        goto L10
    L5:
        r52 = false;
        goto L6
    }

    public static void l(j r42, Y5.g r52, boolean r6, boolean r7) {
        if (r42.f12018B == false) goto L6;
        return;
    L6:
        if (r42.f12024H == false) goto L9;
        r42.f12031y.i((int) r52.f7555b, r52);
        r42.f12032z |= r6;
        r42.f12017A |= r7;
        return;
    L9:
        if (r42.f12027K == (-1)) goto L11;
        boolean r02 = true;
    L12:
        v0.c.z("streamId should be set", r02);
        r42.f12022F.a(r6, r42.f12026J, r52, r7);
        return;
    L11:
        r02 = false;
        goto L12
    }

    @Override // e5.AbstractC1026b
    public final void a(int r52) {
        int r02 = this.f12020D - r52;
        this.f12020D = r02;
        float r53 = r02;
        int r12 = this.f12028v;
        if (r53 > (r12 * 0.5f)) goto L6;
        int r13 = r12 - r02;
        this.f12019C += r13;
        this.f12020D = r02 + r13;
        this.f12021E.h(this.f12027K, r13);
        return;
    }

    @Override // e5.AbstractC1026b
    public final void c(boolean r9) {
        boolean r02 = this.f11586n;
        EnumC1082u r42 = EnumC1082u.f11816a;
        if (r02 == true) goto L5;
        this.f12023G.j(this.f12027K, null, r42, false, EnumC1144a.f12248n, null);
    L6:
        v0.c.z("status should have been reported on deframer closed", this.f11587o);
        this.f11584l = true;
        if (this.f11588p == false) goto L10;
        if (r9 == false) goto L10;
        h(j0.f9991m.g("Encountered end-of-stream mid-frame"), true, new Z());
    L10:
        RunnableC1023a r92 = this.f11585m;
        if (r92 == null) goto L14;
        r92.run();
        this.f11585m = null;
        return;
    L14:
        return;
    L5:
        this.f12023G.j(this.f12027K, null, r42, false, null, null);
        goto L6
    }

    public final void m(j0 r9, boolean r10, Z r11) {
        if (this.f12018B == false) goto L5;
        return;
    L5:
        this.f12018B = true;
        if (this.f12024H == false) goto L12;
        n r102 = this.f12023G;
        LinkedList r12 = r102.f12050D;
        k r22 = this.L;
        r12.remove(r22);
        r102.p(r22);
        this.f12030x = null;
        this.f12031y.b();
        this.f12024H = false;
        if (r11 != null) goto L11;
        r11 = new Z();
    L11:
        h(r9, true, r11);
        return;
    L12:
        int r23 = this.f12027K;
        EnumC1082u r42 = EnumC1082u.f11816a;
        EnumC1144a r6 = EnumC1144a.f12248n;
        this.f12023G.j(r23, r9, r42, r10, r6, r11);
    }

    public final void n(Throwable r32) {
        m(j0.d(r32), true, new Z());
    }

    public final w o() {
        Object r02 = this.f12029w;
        monitor-enter(r02);
        w r12 = this.f12026J;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public final void p(int r9, Y5.g r10, boolean r11) {
        boolean r02 = true;
        long r22 = r10.f7555b;
        int r52 = this.f12019C - (((int) r22) + r9);
        this.f12019C = r52;
        this.f12020D -= r9;
        if (r52 >= 0) goto L6;
        this.f12021E.e(this.f12027K, EnumC1144a.f12244e);
        this.f12023G.j(this.f12027K, j0.f9991m.g("Received data size exceeded our receiving window size"), EnumC1082u.f11816a, false, null, null);
        return;
    L6:
        r r92 = new r(r10);
        j0 r42 = this.f11671q;
        if (r42 == null) goto L13;
        Charset r03 = this.f11673s;
        C1081t1 r23 = AbstractC1084u1.f11822a;
        v0.c.t(r03, "charset");
        int r102 = (int) r10.f7555b;
        byte[] r24 = new byte[r102];
        r92.k(r24, 0, r102);
        this.f11671q = r42.a("DATA-----------------------------\n".concat(new String(r24, r03)));
        r92.close();
        if (this.f11671q.f9996b.length() > 1000) goto L11;
        if (r11 == true) goto L11;
        return;
    L11:
        m(this.f11671q, false, this.f11672r);
        return;
    L13:
        if (this.f11674t == true) goto L15;
        m(j0.f9991m.g("headers not received before payload"), false, new Z());
        return;
    L15:
        int r103 = (int) r22;
    L20:
        th = th;
    L49:
        if (r02 == false) goto L51;
        r92.close();
    L51:
        throw th;
    L17:
        if (this.f11587o == false) goto L56;
        AbstractC1029c.f11611i.log(Level.INFO, "Received data on closed stream");     // Catch: Throwable -> L20
        r92.close();
    L41:
        if (r11 == false) goto L64;
        if (r103 <= 0) goto L44;
        this.f11671q = j0.f9991m.g("Received unexpected EOS on non-empty DATA frame from server");
    L45:
        Z r93 = new Z();
        this.f11672r = r93;
        h(this.f11671q, false, r93);
        return;
    L44:
        this.f11671q = j0.f9991m.g("Received unexpected EOS on empty DATA frame from server");
        goto L45
    L64:
        return;
    L56:
        C1028b1 r25 = this.f11575a;     // Catch: Throwable -> L39
        r25.getClass();     // Catch: Throwable -> L39
    L33:
        th = move-exception;
        boolean r26 = true;
        Throwable th = th;
    L36:
        if (r26 == false) goto L38;
        r92.close();     // Catch: Throwable -> L39
    L38:
        throw th;     // Catch: Throwable -> L39
    L24:
        if (r25.c() == false) goto L26;
    L35:
        r92.close();     // Catch: Throwable -> L39
        goto L41
    L26:
        if (r25.f11605v == true) goto L35;
        r25.f11600q.q(r92);     // Catch: Throwable -> L33
        r25.b();     // Catch: Throwable -> L31
    L31:
        th = th;
        r26 = false;
    L39:
        th = move-exception;
        n(th);     // Catch: Throwable -> L47
    L47:
        th = th;
        r02 = false;
        goto L49
    }

    public final void q(ArrayList r7, boolean r8) {
        X r32 = AbstractC1042g0.f11670u;
        if (r8 == false) goto L32;
        byte[][] r72 = x.a(r7);
        int r42 = r72.length / 2;
        Z r82 = new Z();
        r82.f9920b = r42;
        r82.f9919a = r72;
        if (this.f11671q == null) goto L7;
    L11:
        j0 r73 = this.f11671q;
        if (r73 == null) goto L14;
        j0 r74 = r73.a("trailers: " + r82);
        this.f11671q = r74;
        m(r74, false, this.f11672r);
        return;
    L14:
        X r75 = AbstractC0812F.f9883b;
        j0 r43 = (j0) r82.c(r75);
        if (r43 == null) goto L18;
        j0 r44 = r43.g((String) r82.c(AbstractC0812F.f9882a));
    L25:
        r82.a(r32);
        r82.a(r75);
        r82.a(AbstractC0812F.f9882a);
        if (this.f11587o == false) goto L28;
        AbstractC1029c.f11611i.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{r44, r82});
        return;
    L28:
        AbstractC0819g[] r76 = this.f11581h.f11625a;
        int r22 = r76.length;
        int r33 = 0;
    L29:
        if (r33 >= r22) goto L31;
        r76[r33].e(r82);
        r33 = r33 + 1;
        goto L29
    L31:
        h(r44, false, r82);
        return;
    L18:
        if (this.f11674t == false) goto L20;
        r44 = j0.g.g("missing GRPC status in response");
        goto L25
    L20:
        Integer r45 = (Integer) r82.c(r32);
        if (r45 == null) goto L23;
        j0 r46 = AbstractC1033d0.g(r45.intValue());
    L24:
        r44 = r46.a("missing GRPC status, inferred error from HTTP status code");
        goto L25
    L23:
        r46 = j0.f9991m.g("missing HTTP status code");
        goto L24
    L7:
        if (this.f11674t == true) goto L11;
        j0 r77 = AbstractC1042g0.j(r82);
        this.f11671q = r77;
        if (r77 == null) goto L11;
        this.f11672r = r82;
        goto L11
    L32:
        byte[][] r78 = x.a(r7);
        int r02 = r78.length / 2;
        Z r83 = new Z();
        r83.f9920b = r02;
        r83.f9919a = r78;
        j0 r79 = this.f11671q;
        if (r79 == null) goto L64;
        this.f11671q = r79.a("headers: " + r83);
        return;
    L64:
    L40:
        th = move-exception;
        j0 r12 = this.f11671q;
        if (r12 == null) goto L63;
        this.f11671q = r12.a("headers: " + r83);
        this.f11672r = r83;
        this.f11673s = AbstractC1042g0.i(r83);
    L63:
        throw th;
    L36:
        if (this.f11674t == false) goto L42;
        j0 r710 = j0.f9991m.g("Received headers twice");     // Catch: Throwable -> L40
        this.f11671q = r710;     // Catch: Throwable -> L40
        StringBuilder r13 = new StringBuilder("headers: ");
    L39:
        r13.append(r83);
        this.f11671q = r710.a(r13.toString());
        this.f11672r = r83;
        this.f11673s = AbstractC1042g0.i(r83);
        return;
    L42:
        Integer r711 = (Integer) r83.c(r32);     // Catch: Throwable -> L40
        if (r711 != null) goto L45;
    L52:
        this.f11674t = true;     // Catch: Throwable -> L40
        r710 = AbstractC1042g0.j(r83);     // Catch: Throwable -> L40
        this.f11671q = r710;     // Catch: Throwable -> L40
        if (r710 == null) goto L55;
        r13 = new StringBuilder("headers: ");
        goto L39
    L55:
        r83.a(r32);     // Catch: Throwable -> L40
        r83.a(AbstractC0812F.f9883b);     // Catch: Throwable -> L40
        r83.a(AbstractC0812F.f9882a);     // Catch: Throwable -> L40
        d(r83);     // Catch: Throwable -> L40
        r710 = this.f11671q;
        if (r710 == null) goto L71;
        r13 = new StringBuilder("headers: ");
        goto L39
    L71:
        return;
    L45:
        if (r711.intValue() < 100) goto L52;
        if (r711.intValue() >= 200) goto L52;
        r710 = this.f11671q;
        if (r710 == null) goto L70;
        r13 = new StringBuilder("headers: ");
        goto L39
    }
}
