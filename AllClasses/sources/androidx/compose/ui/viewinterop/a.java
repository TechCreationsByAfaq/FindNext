package androidx.compose.ui.viewinterop;

import A.r;
import B.H;
import B5.c;
import D0.C0126h;
import D0.C0128j;
import D0.F;
import D0.InterfaceC0129k;
import E0.A0;
import O1.f;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0484n;
import S.C0488p;
import S.InterfaceC0473h0;
import V1.e;
import Y0.b;
import Y0.k;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0703t;
import b0.AbstractC0724l;
import b0.InterfaceC0722j;
import b1.C0727a;
import b1.l;
import b1.o;
import e0.AbstractC0990a;
import e0.InterfaceC1006q;

/* loaded from: classes.dex */
public abstract class a {
    public static final void a(c r22, InterfaceC1006q r23, c r24, C0488p r25, int r26) {
        Object r12 = C0727a.f9466e;
        r25.U(-180024211);
        if ((r26 & 6) == 0) goto L5;
        int r02 = r26;
    L11:
        if ((r26 & 48) == 0) goto L13;
    L17:
        int r03 = r02 | 384;
        if ((r26 & 3072) != 0) goto L25;
        if (r25.h(r12) == false) goto L22;
        int r13 = 2048;
    L23:
        r03 = r03 | r13;
        goto L25
    L22:
        r13 = 1024;
    L25:
        if ((r26 & 24576) != 0) goto L32;
        if (r25.h(r24) == false) goto L29;
        int r14 = 16384;
    L30:
        r03 = r03 | r14;
        goto L32
    L29:
        r14 = 8192;
    L32:
        if ((r03 & 9363) == 9362) goto L34;
    L37:
        int r132 = r25.f6496P;
        InterfaceC1006q r15 = r23.e(FocusGroupPropertiesElement.f9100a);
        FocusTargetNode$FocusTargetElement r27 = FocusTargetNode$FocusTargetElement.f9061a;
        InterfaceC1006q r142 = AbstractC0990a.d(r25, r15.e(r27).e(FocusTargetPropertiesElement.f9101a).e(r27));
        b r152 = (b) r25.k(A0.f1706f);
        k r6 = (k) r25.k(A0.f1710l);
        InterfaceC0473h0 r52 = r25.m();
        InterfaceC0703t r42 = (InterfaceC0703t) r25.k(f.f4471a);
        e r32 = (e) r25.k(AndroidCompositionLocals_androidKt.f9094e);
        r25.T(608726777);
        int r04 = r03 & 14;
        int r28 = r25.f6496P;
        Context r16 = (Context) r25.k(AndroidCompositionLocals_androidKt.f9091b);
        C0484n r33 = C0464d.O(r25);
        InterfaceC0722j r43 = (InterfaceC0722j) r25.k(AbstractC0724l.f9461a);
        View r53 = (View) r25.k(AndroidCompositionLocals_androidKt.f9095f);
        boolean r19 = r25.h(r16);
        if (((r04 & 14) ^ 6) <= 4) goto L42;
        if (r25.f(r22) == false) goto L42;
    L43:
        boolean r05 = true;
    L45:
        boolean r06 = ((((r19 | r05) | r25.h(r33)) | r25.h(r43)) | r25.d(r28)) | r25.h(r53);
        Object r62 = r25.I();
        if (r06 == false) goto L48;
    L51:
        e r7 = r32;
        InterfaceC0703t r11 = r42;
        Object r162 = r12;
        InterfaceC0473h0 r122 = r52;
        k r9 = r6;
        Object r8 = new l(r16, r22, r33, r43, r28, r53);
        r25.c0(r8);
        r62 = r8;
    L52:
        B5.a r63 = (B5.a) r62;
        r25.O(null, 125, 1, null);
        r25.f6511q = true;
        if (r25.f6495O == false) goto L55;
        r25.l(r63);
    L56:
        InterfaceC0129k.g.getClass();
        C0464d.T(C0128j.f1286e, r25, r122);
        C0464d.T(b1.k.f9514d, r25, r142);
        C0464d.T(b1.k.f9515e, r25, r152);
        C0464d.T(b1.k.f9516f, r25, r11);
        C0464d.T(b1.k.f9517l, r25, r7);
        C0464d.T(b1.k.f9518m, r25, r9);
        C0126h r07 = C0128j.g;
        if (r25.f6495O == false) goto L59;
    L60:
        f5.f.w(r132, r25, r132, r07);
    L61:
        C0464d.T(b1.k.f9512b, r25, r24);
        C0464d.T(b1.k.f9513c, r25, r162);
        r25.p(true);
        r25.p(false);
    L62:
        C0481l0 r64 = r25.s();
        if (r64 == null) goto L66;
        r64.f6460d = new H(r22, r23, r24, r26, 6);
        return;
    L66:
        return;
    L59:
        if (kotlin.jvm.internal.l.c(r25.I(), Integer.valueOf(r132)) == true) goto L61;
    L55:
        r25.f0();
        goto L56
    L48:
        if (r62 == C0480l.f6456a) goto L51;
        r7 = r32;
        r11 = r42;
        r9 = r6;
        r162 = r12;
        r122 = r52;
    L42:
        if ((r04 & 6) == 4) goto L43;
        r05 = false;
        goto L45
    L34:
        if (r25.z() == false) goto L37;
        r25.N();
        goto L62
    L13:
        if (r25.f(r23) == false) goto L15;
        int r17 = 32;
    L16:
        r02 = r02 | r17;
        goto L17
    L15:
        r17 = 16;
        goto L16
    L5:
        if (r25.h(r22) == false) goto L7;
        int r08 = 4;
    L8:
        r02 = r08 | r26;
        goto L11
    L7:
        r08 = 2;
        goto L8
    }

    public static final void b(c r7, InterfaceC1006q r8, c r9, C0488p r10, int r11, int r12) {
        r10.U(-1783766393);
        if ((r11 & 6) == 0) goto L5;
        int r02 = r11;
    L11:
        if ((r11 & 48) == 0) goto L13;
    L17:
        int r13 = r12 & 4;
        if (r13 == 0) goto L21;
        r02 = r02 | 384;
    L28:
        if ((r02 & 147) == 146) goto L30;
    L34:
        C0727a r22 = C0727a.f9466e;
        if (r13 == 0) goto L37;
        r9 = r22;
    L37:
        int r14 = ((r02 & 14) | 3072) | (r02 & 112);
        a(r7, r8, r9, r10, ((r02 << 6) & 57344) | r14);
    L33:
        c r42 = r9;
        C0481l0 r92 = r10.s();
        if (r92 == null) goto L42;
        r92.f6460d = new r(r7, r8, r42, r11, r12);
        return;
    L42:
        return;
    L30:
        if (r10.z() == false) goto L34;
        r10.N();
        goto L33
    L21:
        if ((r11 & 384) != 0) goto L28;
        if (r10.h(r9) == false) goto L25;
        int r23 = 256;
    L26:
        r02 = r02 | r23;
        goto L28
    L25:
        r23 = 128;
        goto L26
    L13:
        if (r10.f(r8) == false) goto L15;
        int r15 = 32;
    L16:
        r02 = r02 | r15;
        goto L17
    L15:
        r15 = 16;
        goto L16
    L5:
        if (r10.h(r7) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r11;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }

    public static final o c(F r02) {
        o r03 = r02.f1071o;
        if (r03 == null) goto L5;
        return r03;
    L5:
        D5.b.Q("Required value was null.");
        throw null;
    }
}
