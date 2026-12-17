package v;

import A.AbstractC0005b;
import A.AbstractC0019m;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.C0407g;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import com.google.protobuf.A0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import w.C1835c;
import w.C1837e;
import w.C1838f;
import w.C1842j;
import x0.C1918g;

/* renamed from: v.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1817x {
    public static final void a(InterfaceC1006q r22, B5.c r32, C0488p r42, int r52) {
        r42.U(-932836462);
        if (r42.f(r22) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r52;
        if ((r52 & 48) != 0) goto L14;
        if (r42.h(r32) == false) goto L11;
        int r12 = 32;
    L12:
        r03 = r03 | r12;
        goto L14
    L11:
        r12 = 16;
    L14:
        if ((r03 & 19) == 18) goto L16;
    L19:
        AbstractC0005b.b(r42, androidx.compose.ui.draw.a.a(r22, r32));
    L20:
        C0481l0 r43 = r42.s();
        if (r43 == null) goto L24;
        r43.f6460d = new B0.V(r22, r52, 9, r32);
        return;
    L24:
        return;
    L16:
        if (r42.z() == false) goto L19;
        r42.N();
        goto L20
    L5:
        r02 = 2;
        goto L6
    }

    public static final void b(w.l r10, B5.a r11, InterfaceC1006q r12, A.x0 r13, C0488p r14, int r15) {
        r14.U(645832757);
        if ((r15 & 6) == 0) goto L5;
        int r32 = r15;
    L11:
        if ((r15 & 48) == 0) goto L13;
    L17:
        int r33 = r32 | 384;
        if ((r15 & 3072) != 0) goto L25;
        if (r14.h(r13) == false) goto L22;
        int r6 = 2048;
    L23:
        r33 = r33 | r6;
        goto L25
    L22:
        r6 = 1024;
    L25:
        if ((r33 & 1171) == 1170) goto L27;
    L30:
        C1003n r62 = C1003n.f11167a;
        w.k r7 = (w.k) r10.f16307a.getValue();
        if ((r7 instanceof C1842j) == true) goto L36;
        C0481l0 r63 = r14.s();
        if (r63 == null) goto L46;
        r63.f6460d = new B.H(r10, r11, r13, r15, 7);
        return;
    L46:
        return;
    L36:
        boolean r8 = r14.f(r7);
        Object r9 = r14.I();
        if (r8 == false) goto L39;
    L40:
        r9 = new C1838f(D5.b.K(((C1842j) r7).f16306a));
        r14.c0(r9);
    L41:
        w.n.c((C1838f) r9, r11, r13, r14, r33 & 8176);
        InterfaceC1006q r34 = r62;
    L42:
        C0481l0 r72 = r14.s();
        if (r72 == null) goto L47;
        r72.f6460d = new C0407g(r10, r11, r34, r13, r15, 2);
        return;
    L47:
        return;
    L39:
        if (r9 != C0480l.f6456a) goto L41;
    L27:
        if (r14.z() == false) goto L30;
        r14.N();
        r34 = r12;
        goto L42
    L13:
        if (r14.h(r11) == false) goto L15;
        int r64 = 32;
    L16:
        r32 = r32 | r64;
        goto L17
    L15:
        r64 = 16;
        goto L16
    L5:
        if (r14.f(r10) == false) goto L7;
        int r35 = 4;
    L8:
        r32 = r35 | r15;
        goto L11
    L7:
        r35 = 2;
        goto L8
    }

    public static final void c(w.l r16, B5.a r17, A.x0 r18, C1003n r19, boolean r20, a0.a r21, C0488p r22, int r23) {
        r22.U(-84584070);
        if ((r23 & 6) == 0) goto L5;
        int r12 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r22.h(r17) == false) goto L15;
        int r24 = 32;
    L16:
        r12 = r12 | r24;
        goto L18
    L15:
        r24 = 16;
    L18:
        if ((r23 & 384) == 0) goto L20;
    L24:
        int r13 = r12 | 3072;
        if ((r23 & 24576) != 0) goto L32;
        if (r22.g(r20) == false) goto L29;
        int r25 = 16384;
    L30:
        r13 = r13 | r25;
        goto L32
    L29:
        r25 = 8192;
    L32:
        if ((196608 & r23) != 0) goto L39;
        if (r22.h(r21) == false) goto L36;
        int r26 = 131072;
    L37:
        r13 = r13 | r26;
        goto L39
    L36:
        r26 = 65536;
    L39:
        if ((74899 & r13) == 74898) goto L41;
    L44:
        C1003n r132 = C1003n.f11167a;
        if (r20 == false) goto L47;
        C1837e r27 = C1837e.f16291a;
        C1835c r32 = new C1835c(r16, null);
        C1918g r52 = x0.v.f16778a;
        InterfaceC1006q r53 = new SuspendPointerInputElement(r27, null, r32, 6);
    L48:
        B0.F r02 = AbstractC0019m.e(C0991b.f11140a, true);
        int r28 = r22.f6496P;
        InterfaceC0473h0 r33 = r22.m();
        InterfaceC1006q r42 = AbstractC0990a.d(r22, r53);
        InterfaceC0129k.g.getClass();
        C0127i r54 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L51;
        r22.l(r54);
    L52:
        C0464d.T(C0128j.f1287f, r22, r02);
        C0464d.T(C0128j.f1286e, r22, r33);
        C0126h r03 = C0128j.g;
        if (r22.f6495O == false) goto L55;
    L56:
        f5.f.w(r28, r22, r28, r03);
    L57:
        C0464d.T(C0128j.f1285d, r22, r42);
        r21.invoke(r22, Integer.valueOf((r13 >> 15) & 14));
        b(r16, r17, null, r18, r22, (r13 & 126) | ((r13 << 3) & 7168));
        r22.p(true);
        C1003n r43 = r132;
    L58:
        C0481l0 r9 = r22.s();
        if (r9 == null) goto L62;
        r9.f6460d = new P.V(r16, r17, r18, r43, r20, r21, r23);
        return;
    L62:
        return;
    L55:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r28)) == true) goto L57;
    L51:
        r22.f0();
        goto L52
    L47:
        r53 = r132;
        goto L48
    L41:
        if (r22.z() == false) goto L44;
        r22.N();
        r43 = r19;
        goto L58
    L20:
        if (r22.h(r18) == false) goto L22;
        int r29 = 256;
    L23:
        r12 = r12 | r29;
        goto L24
    L22:
        r29 = 128;
        goto L23
    L5:
        if (r22.f(r16) == false) goto L7;
        int r14 = 4;
    L8:
        r12 = r14 | r23;
        goto L11
    L7:
        r14 = 2;
        goto L8
    }

    public static float d(EdgeEffect r22) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        return 0.0f;
    L5:
        return x1.e.b(r22);
    }

    public static A0 e(T3.t0 r12) {
        return r12.N().A("__local_write_time__").Q();
    }

    public static T3.t0 f(T3.t0 r12) {
        T3.t0 r13 = r12.N().z("__previous_value__");
        if (g(r13) == true) goto L5;
        return r13;
    L5:
        return f(r13);
    }

    public static boolean g(T3.t0 r12) {
        if (r12 != null) goto L4;
        T3.t0 r13 = null;
    L5:
        if (r13 != null) goto L7;
    L9:
        return false;
    L7:
        if ("server_timestamp".equals(r13.P()) == false) goto L9;
        return true;
    L4:
        r13 = r12.N().z("__type__");
        goto L5
    }

    public static float h(EdgeEffect r22, float r32, float r42) {
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        x1.d.a(r22, r32, r42);
        return r32;
    L5:
        return x1.e.c(r22, r32, r42);
    }
}
