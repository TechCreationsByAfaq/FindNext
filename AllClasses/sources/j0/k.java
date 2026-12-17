package J0;

import B0.W;
import B3.AbstractC0083h;
import C3.u;
import D0.d0;
import E0.AbstractC0192i;
import K0.o;
import K0.p;
import L5.F;
import S.C0464d;
import S.C0467e0;
import S.Q;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.function.Consumer;
import k0.C1244d;
import l0.M;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final C0467e0 f3102a;

    public k() {
        this.f3102a = C0464d.M(Boolean.FALSE, Q.f6396f);
    }

    public final void a(View r11, p r12, InterfaceC1696j r13, Consumer<ScrollCaptureTarget> r14) {
        U.d r8 = new U.d(new l[16]);
        I2.b.X(r12.a(), 0, new j(1, U.d.class, r8, "add", "add(Ljava/lang/Object;)Z"));
        r8.q(new u(new B5.c[]{d.f3083c, d.f3084d}, 1));
        if (r8.l() == false) goto L5;
        Object r122 = null;
    L6:
        l r123 = (l) r122;
        if (r123 != null) goto L9;
        return;
    L9:
        Q5.c r132 = F.b(r13);
        o r22 = r123.f3103a;
        Y0.i r32 = r123.f3105c;
        f r02 = new f(r22, r32, r132, this);
        d0 r124 = r123.f3106d;
        C1244d r125 = W.g(r124).m(r124, true);
        long r15 = D5.b.a(r32.f7355a, r32.f7356b);
        ScrollCaptureTarget r112 = AbstractC0192i.h(r11, new Rect(Math.round(r125.f12875a), Math.round(r125.f12876b), Math.round(r125.f12877c), Math.round(r125.f12878d)), new Point((int) (r15 >> 32), (int) (r15 & 4294967295L)), r02);
        AbstractC0192i.y(r112, M.A(r32));
        AbstractC0083h.y(r14, r112);
        return;
    L5:
        r122 = r8.f6954a[r8.f6956c - 1];
        goto L6
    }
}
