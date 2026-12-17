package c1;

import A.C0023q;
import A.x0;
import B0.F;
import D0.C0126h;
import D0.C0128j;
import D0.InterfaceC0129k;
import E0.A0;
import G.h0;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0484n;
import S.C0488p;
import S.C0501x;
import S.InterfaceC0473h0;
import S.X;
import T3.A;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final C0501x f9771a = null;

    static {
        f9771a = new C0501x(C0785c.f9749c);
    }

    public static final void a(v r27, B5.a r28, w r29, a0.a r30, C0488p r31, int r32, int r33) {
        r31.U(-830247068);
        if ((r32 & 6) == 0) goto L5;
        int r02 = r32;
    L10:
        int r12 = r33 & 2;
        if (r12 == 0) goto L15;
        r02 = r02 | 48;
    L13:
        B5.a r22 = r28;
    L22:
        if ((r32 & 384) != 0) goto L29;
        if (r31.f(r29) == false) goto L26;
        int r34 = 256;
    L27:
        r02 = r02 | r34;
        goto L29
    L26:
        r34 = 128;
    L29:
        if ((r32 & 3072) == 0) goto L31;
    L35:
        int r7 = r02;
        if ((r7 & 1171) != 1170) goto L42;
        if (r31.z() == false) goto L42;
        r31.N();
    L106:
        C0481l0 r72 = r31.s();
        if (r72 == null) goto L110;
        r72.f6460d = new i(r27, r22, r29, r30, r32, r33);
        return;
    L110:
        return;
    L42:
        if (r12 == 0) goto L44;
        B5.a r21 = null;
    L45:
        View r16 = (View) r31.k(AndroidCompositionLocals_androidKt.f9095f);
        Y0.b r17 = (Y0.b) r31.k(A0.f1706f);
        String r18 = (String) r31.k(f9771a);
        Y0.k r52 = (Y0.k) r31.k(A0.f1710l);
        C0484n r42 = C0464d.O(r31);
        X r35 = C0464d.P(r30, r31);
        UUID r182 = (UUID) A.H(new Object[0], null, C0785c.f9750d, r31, 3072, 6);
        Object r03 = r31.I();
        Object r53 = C0480l.f6456a;
        if (r03 != r53) goto L48;
        boolean r10 = true;
        Object r25 = r53;
        int r26 = r7;
        s r36 = new s(r21, r29, r18, r16, r17, r27, r182);
        r36.h(r42, new a0.a(1302892335, new C0023q(12, r36, r35), true));
        r31.c0(r36);
        r03 = r36;
    L49:
        s r04 = (s) r03;
        boolean r13 = r31.h(r04);
        int r23 = r26;
        int r37 = r23 & 112;
        if (r37 != 32) goto L52;
        boolean r43 = r10;
    L53:
        boolean r14 = r13 | r43;
        int r44 = r23 & 896;
        if (r44 != 256) goto L56;
        boolean r54 = r10;
    L57:
        boolean r15 = ((r14 | r54) | r31.f(r18)) | r31.f(r52);
        Object r73 = r31.I();
        if (r15 == true) goto L62;
        Object r19 = r25;
        if (r73 == r19) goto L63;
    L64:
        C0464d.c(r04, (B5.c) r73, r31);
        boolean r74 = r31.h(r04);
        if (r37 != 32) goto L67;
        boolean r38 = r10;
    L68:
        boolean r39 = r38 | r74;
        if (r44 != 256) goto L71;
        boolean r45 = r10;
    L72:
        boolean r310 = ((r39 | r45) | r31.f(r18)) | r31.f(r52);
        Object r46 = r31.I();
        if (r310 == true) goto L75;
        if (r46 == r19) goto L75;
    L76:
        C0464d.i((B5.a) r46, r31);
        boolean r311 = r31.h(r04);
        if ((r23 & 14) != 4) goto L79;
        boolean r24 = r10;
    L80:
        boolean r210 = r24 | r311;
        Object r312 = r31.I();
        if (r210 == true) goto L83;
        if (r312 == r19) goto L83;
    L84:
        C0464d.c(r27, (B5.c) r312, r31);
        boolean r211 = r31.h(r04);
        Object r313 = r31.I();
        if (r211 == true) goto L87;
        if (r313 == r19) goto L87;
    L88:
        C0464d.f((B5.e) r313, r31, r04);
        C1003n r212 = C1003n.f11167a;
        boolean r314 = r31.h(r04);
        Object r47 = r31.I();
        if (r314 == true) goto L91;
        if (r47 == r19) goto L91;
    L92:
        InterfaceC1006q r213 = androidx.compose.ui.layout.a.d(r212, (B5.c) r47);
        boolean r315 = r31.h(r04) | r31.f(r52);
        Object r48 = r31.I();
        if (r315 == true) goto L95;
        if (r48 == r19) goto L95;
    L96:
        F r49 = (F) r48;
        int r05 = r31.f6496P;
        InterfaceC0473h0 r110 = r31.m();
        InterfaceC1006q r214 = AbstractC0990a.d(r31, r213);
        InterfaceC0129k.g.getClass();
        B5.a r316 = C0128j.f1283b;
        r31.W();
        if (r31.f6495O == false) goto L99;
        r31.l(r316);
    L100:
        C0464d.T(C0128j.f1287f, r31, r49);
        C0464d.T(C0128j.f1286e, r31, r110);
        C0126h r111 = C0128j.g;
        if (r31.f6495O == false) goto L103;
    L104:
        f5.f.w(r05, r31, r05, r111);
    L105:
        C0464d.T(C0128j.f1285d, r31, r214);
        r31.p(r10);
        r22 = r21;
        goto L106
    L103:
        if (kotlin.jvm.internal.l.c(r31.I(), Integer.valueOf(r05)) == true) goto L105;
    L99:
        r31.f0();
    L95:
        r48 = new b1.d(r04, r52, 1);
        r31.c0(r48);
    L91:
        r47 = new h(r04, 0);
        r31.c0(r47);
    L87:
        r313 = new g(r04, null);
        r31.c0(r313);
    L83:
        r312 = new x0(29, r04, r27);
        r31.c0(r312);
        goto L84
    L79:
        r24 = false;
    L75:
        r46 = new e(r04, r21, r29, r18, r52);
        r31.c0(r46);
        goto L76
    L71:
        r45 = false;
        goto L72
    L67:
        r38 = false;
    L63:
        r73 = new h0(r04, r21, r29, r18, r52, 2);
        r31.c0(r73);
        goto L64
    L62:
        r19 = r25;
        goto L63
    L56:
        r54 = false;
        goto L57
    L52:
        r43 = false;
        goto L53
    L48:
        r10 = true;
        r25 = r53;
        r26 = r7;
        goto L49
    L44:
        r21 = r22;
        goto L45
    L31:
        if (r31.h(r30) == false) goto L33;
        int r317 = 2048;
    L34:
        r02 = r02 | r317;
        goto L35
    L33:
        r317 = 1024;
        goto L34
    L15:
        if ((r32 & 48) != 0) goto L13;
        r22 = r28;
        if (r31.h(r22) == false) goto L19;
        int r318 = 32;
    L20:
        r02 = r02 | r318;
        goto L22
    L19:
        r318 = 16;
        goto L20
    L5:
        if (r31.f(r27) == false) goto L7;
        int r06 = 4;
    L8:
        r02 = r06 | r32;
        goto L10
    L7:
        r06 = 2;
        goto L8
    }

    public static final boolean b(View r12) {
        ViewGroup.LayoutParams r13 = r12.getRootView().getLayoutParams();
        if ((r13 instanceof WindowManager.LayoutParams) == false) goto L5;
        WindowManager.LayoutParams r14 = (WindowManager.LayoutParams) r13;
    L7:
        if (r14 != null) goto L9;
        return false;
    L9:
        if ((r14.flags & 8192) == 0) goto L13;
        return true;
    L13:
        return false;
    L5:
        r14 = null;
        goto L7
    }
}
