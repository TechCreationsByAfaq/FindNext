package D0;

import B.C0035d;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import e0.AbstractC1005p;
import e0.InterfaceC1004o;
import i0.InterfaceC1183f;
import j0.AbstractC1215d;
import j0.C1216e;
import j0.InterfaceC1214c;
import j0.InterfaceC1223l;
import r.AbstractC1586D;
import z0.C1983a;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final r.w f1266a = null;

    static {
        r.w r02 = AbstractC1586D.f15001a;
        f1266a = new r.w();
    }

    public static final void a(AbstractC1005p r22) {
        if (r22.f11180r == false) goto L6;
        b(r22, -1, 1);
        return;
    L6:
        D5.b.P("autoInvalidateInsertedNode called on unattached node");
        throw null;
    }

    public static final void b(AbstractC1005p r22, int r32, int r42) {
        if ((r22 instanceof AbstractC0132n) == false) goto L7;
        AbstractC0132n r02 = (AbstractC0132n) r22;
        c(r22, r02.f1295s & r32, r42);
        int r23 = (~r02.f1295s) & r32;
        AbstractC1005p r33 = r02.f1296t;
    L5:
        if (r33 == null) goto L10;
        b(r33, r23, r42);
        r33 = r33.f11173f;
        goto L5
    L10:
        return;
    L7:
        c(r22, r32 & r22.f11170c, r42);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(AbstractC1005p r9, int r10, int r11) {
        if (r11 != 0) goto L7;
        if (r9.j0() == true) goto L7;
        return;
    L7:
        if ((r10 & 2) == 0) goto L16;
        if ((r9 instanceof InterfaceC0142y) == false) goto L16;
        AbstractC0124f.o((InterfaceC0142y) r9);
        if (r11 != 2) goto L16;
        d0 r02 = AbstractC0124f.t(r9, 2);
        r02.f1245t = true;
        r02.f1239G.invoke();
        if (r02.f1241I == null) goto L16;
        r02.Y0(null, false);
        r02.f1242q.S(false);
    L16:
        if ((r10 & 128) == 0) goto L22;
        if ((r9 instanceof InterfaceC0141x) == false) goto L22;
        if (r11 == 2) goto L22;
        AbstractC0124f.v(r9).B();
    L22:
        if ((r10 & 256) == 0) goto L35;
        if ((r9 instanceof InterfaceC0134p) == false) goto L35;
        if (r11 == 2) goto L35;
        F r03 = AbstractC0124f.v(r9);
        N r52 = r03.f1053C;
        if (r52.f1150e == true) goto L35;
        if (r52.f1149d == true) goto L35;
        if (r03.f1061K == true) goto L35;
        E0.B r53 = (E0.B) I.a(r03);
        ((U.d) r53.M.f1190e.f2902b).b(r03);
        r03.f1061K = true;
        r53.H(null);
    L35:
        if ((r10 & 4) == 0) goto L40;
        if ((r9 instanceof InterfaceC0133o) == false) goto L40;
        AbstractC0124f.n((InterfaceC0133o) r9);
    L40:
        if ((r10 & 8) == 0) goto L45;
        if ((r9 instanceof q0) == false) goto L45;
        AbstractC0124f.p((q0) r9);
    L45:
        if ((r10 & 64) == 0) goto L52;
        if ((r9 instanceof m0) == false) goto L52;
        N r04 = AbstractC0124f.v((m0) r9).f1053C;
        r04.f1161r.f1137u = true;
        K r05 = r04.f1162s;
        if (r05 == null) goto L52;
        r05.f1115z = true;
    L52:
        if ((r10 & 1024) == 0) goto L58;
        if ((r9 instanceof j0.r) == false) goto L58;
        if (r11 == 2) goto L58;
        AbstractC1215d.q((j0.r) r9);
    L58:
        if ((r10 & 2048) == 0) goto L108;
        if ((r9 instanceof InterfaceC1223l) == false) goto L108;
        InterfaceC1223l r06 = (InterfaceC1223l) r9;
        C0125g.f1269b = null;
        r06.R(C0125g.f1268a);
        if (C0125g.f1269b == null) goto L108;
        if (r11 != 2) goto L106;
        AbstractC1005p r112 = ((AbstractC1005p) r06).f11168a;
        if (r112.f11180r == false) goto L105;
        U.d r07 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r54 = r112.f11173f;
        if (r54 != null) goto L69;
        AbstractC0124f.b(r07, r112);
    L71:
        if (r07.m() == false) goto L108;
        AbstractC1005p r113 = (AbstractC1005p) r07.o(r07.f6956c - 1);
        if ((r113.f11171d & 1024) == 0) goto L74;
    L75:
        if (r113 == null) goto L71;
        if ((r113.f11170c & 1024) != 0) goto L78;
        r113 = r113.f11173f;
        goto L75
    L78:
        U.d r55 = null;
    L79:
        if (r113 == null) goto L71;
        if ((r113 instanceof j0.r) == true) goto L82;
        if ((r113.f11170c & 1024) == 0) goto L102;
        if ((r113 instanceof AbstractC0132n) == false) goto L102;
        AbstractC1005p r6 = ((AbstractC0132n) r113).f1296t;
        int r7 = 0;
    L88:
        if (r6 == null) goto L100;
        if ((r6.f11170c & 1024) == 0) goto L99;
        r7 = r7 + 1;
        if (r7 != 1) goto L94;
        r113 = r6;
        goto L99
    L94:
        if (r55 != null) goto L96;
        r55 = new U.d(new AbstractC1005p[16]);
    L96:
        if (r113 == null) goto L98;
        r55.b(r113);
        r113 = null;
    L98:
        r55.b(r6);
    L99:
        r6 = r6.f11173f;
        goto L88
    L100:
        if (r7 == 1) goto L79;
    L102:
        r113 = AbstractC0124f.f(r55);
        goto L79
    L82:
        AbstractC1215d.q((j0.r) r113);
        goto L102
    L74:
        AbstractC0124f.b(r07, r113);
        goto L71
    L69:
        r07.b(r54);
        goto L71
    L105:
        throw new IllegalStateException("visitChildren called on an unattached node");
    L106:
        C1216e r114 = ((androidx.compose.ui.focus.b) ((E0.B) AbstractC0124f.w(r06)).getFocusOwner()).g;
        r114.b(r114.f12631e, r06);
    L108:
        if ((r10 & 4096) != 0) goto L110;
        return;
    L110:
        if ((r9 instanceof InterfaceC1214c) == false) goto L134;
        InterfaceC1214c r92 = (InterfaceC1214c) r9;
        C1216e r102 = ((androidx.compose.ui.focus.b) ((E0.B) AbstractC0124f.w(r92)).getFocusOwner()).g;
        r102.b(r102.f12630d, r92);
        return;
    }

    public static final void d(AbstractC1005p r22) {
        if (r22.f11180r == false) goto L6;
        b(r22, -1, 0);
        return;
    L6:
        D5.b.P("autoInvalidateUpdatedNode called on unattached node");
        throw null;
    }

    public static final int e(InterfaceC1004o r22) {
        if ((r22 instanceof B0.r) == false) goto L5;
        int r02 = 3;
    L7:
        if ((r22 instanceof InterfaceC1183f) == false) goto L10;
        r02 = r02 | 4;
    L10:
        if ((r22 instanceof AppendedSemanticsElement) == false) goto L13;
        r02 = r02 | 8;
    L13:
        if ((r22 instanceof x0.t) == false) goto L16;
        r02 = r02 | 16;
    L16:
        if ((r22 instanceof A.Y) == false) goto L18;
    L19:
        r02 = r02 | 32;
    L21:
        if ((r22 instanceof C0035d) == true) goto L23;
        return r02;
    L23:
        return r02 | 256;
    L18:
        if ((r22 instanceof C0.e) == false) goto L21;
    L5:
        r02 = 1;
        goto L7
    }

    public static final int f(AbstractC1005p r42) {
        int r02 = r42.f11170c;
        if (r02 == 0) goto L5;
        return r02;
    L5:
        Class<?> r03 = r42.getClass();
        r.w r12 = f1266a;
        int r22 = r12.c(r03);
        if (r22 < 0) goto L9;
        return r12.f15079c[r22];
    L9:
        if ((r42 instanceof InterfaceC0142y) == false) goto L11;
        int r23 = 3;
    L13:
        if ((r42 instanceof InterfaceC0133o) == false) goto L16;
        r23 = r23 | 4;
    L16:
        if ((r42 instanceof q0) == false) goto L19;
        r23 = r23 | 8;
    L19:
        if ((r42 instanceof o0) == false) goto L22;
        r23 = r23 | 16;
    L22:
        if ((r42 instanceof C0.d) == false) goto L25;
        r23 = r23 | 32;
    L25:
        if ((r42 instanceof m0) == false) goto L28;
        r23 = r23 | 64;
    L28:
        if ((r42 instanceof InterfaceC0141x) == false) goto L31;
        r23 = r23 | 128;
    L31:
        if ((r42 instanceof InterfaceC0134p) == false) goto L34;
        r23 = r23 | 256;
    L34:
        if ((r42 instanceof j0.r) == false) goto L37;
        r23 = r23 | 1024;
    L37:
        if ((r42 instanceof InterfaceC1223l) == false) goto L40;
        r23 = r23 | 2048;
    L40:
        if ((r42 instanceof InterfaceC1214c) == false) goto L43;
        r23 = r23 | 4096;
    L43:
        if ((r42 instanceof v0.d) == false) goto L46;
        r23 = r23 | 8192;
    L46:
        if ((r42 instanceof C1983a) == false) goto L49;
        r23 = r23 | 16384;
    L49:
        if ((r42 instanceof InterfaceC0130l) == false) goto L52;
        r23 = r23 | 32768;
    L52:
        if ((r42 instanceof t0) == false) goto L54;
        int r43 = 262144 | r23;
    L55:
        r12.f(r43, r03);
        return r43;
    L54:
        r43 = r23;
        goto L55
    L11:
        r23 = 1;
        goto L13
    }

    public static final int g(AbstractC1005p r22) {
        if ((r22 instanceof AbstractC0132n) == false) goto L8;
        AbstractC0132n r23 = (AbstractC0132n) r22;
        int r02 = r23.f1295s;
        AbstractC1005p r24 = r23.f1296t;
    L5:
        if (r24 == null) goto L10;
        r02 = r02 | g(r24);
        r24 = r24.f11173f;
        goto L5
    L10:
        return r02;
    L8:
        return f(r22);
    }

    public static final boolean h(int r02) {
        if ((r02 & 128) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
