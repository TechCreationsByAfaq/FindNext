package Q;

import M0.J;
import P.M;
import P.r1;
import S.C0464d;
import S.C0479k0;
import S.C0481l0;
import S.C0488p;
import S.C0501x;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import l0.C1292u;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final M0.w f5661a = null;

    static {
        f5661a = new M0.w(null, new M0.u());
    }

    public static final void a(long r8, J r10, B5.e r11, C0488p r12, int r13) {
        r12.U(-716124955);
        if ((r13 & 6) == 0) goto L5;
        int r14 = r13;
    L11:
        if ((r13 & 48) != 0) goto L18;
        if (r12.f(r10) == false) goto L15;
        int r22 = 32;
    L16:
        r14 = r14 | r22;
        goto L18
    L15:
        r22 = 16;
    L18:
        if ((r13 & 384) != 0) goto L25;
        if (r12.h(r11) == false) goto L22;
        int r23 = 256;
    L23:
        r14 = r14 | r23;
        goto L25
    L22:
        r23 = 128;
    L25:
        if ((r14 & 147) == 146) goto L27;
    L30:
        C0501x r24 = r1.f5398a;
        C0464d.b(new C0479k0[]{M.f4922a.a(new C1292u(r8)), r24.a(((J) r12.k(r24)).d(r10))}, r11, r12, ((r14 >> 3) & 112) | 8);
    L31:
        C0481l0 r122 = r12.s();
        if (r122 == null) goto L35;
        r122.f6460d = new i(r8, r10, r11, r13, 0);
        return;
    L35:
        return;
    L27:
        if (r12.z() == false) goto L30;
        r12.N();
        goto L31
    L5:
        if (r12.e(r8) == false) goto L7;
        int r15 = 4;
    L8:
        r14 = r15 | r13;
        goto L11
    L7:
        r15 = 2;
        goto L8
    }

    public static final String b(int r12, C0488p r22) {
        r22.k(AndroidCompositionLocals_androidKt.f9090a);
        return ((Context) r22.k(AndroidCompositionLocals_androidKt.f9091b)).getResources().getString(r12);
    }
}
