package J0;

import A.AbstractC0028w;
import B.C0045n;
import B3.AbstractC0083h;
import D0.d0;
import E0.AbstractC0192i;
import E0.Q;
import I.r;
import K0.o;
import L5.D0;
import L5.F;
import L5.y0;
import S.C0464d;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import d4.AbstractC0984a;
import java.util.function.Consumer;
import l0.AbstractC1276d;
import l0.C1275c;
import l0.M;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class f implements ScrollCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final o f3089a;

    /* renamed from: b, reason: collision with root package name */
    public final Y0.i f3090b;

    /* renamed from: c, reason: collision with root package name */
    public final k f3091c;

    /* renamed from: d, reason: collision with root package name */
    public final Q5.c f3092d;

    /* renamed from: e, reason: collision with root package name */
    public final i f3093e;

    public f(o r12, Y0.i r22, Q5.c r32, k r42) {
        this.f3089a = r12;
        this.f3090b = r22;
        this.f3091c = r42;
        g r13 = g.f3094a;
        this.f3092d = new Q5.c(r32.f5963a.plus(r13));
        this.f3093e = new i(r22.a(), new e(this, null));
    }

    public static final Object a(f r11, ScrollCaptureSession r12, Y0.i r13, AbstractC1783c r14) {
        if ((r14 instanceof c) == false) goto L7;
        c r02 = (c) r14;
        int r15 = r02.f3081m;
        if ((r15 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f3081m = r15 - Integer.MIN_VALUE;
    L8:
        Object r142 = r02.f3079f;
        EnumC1740a r16 = EnumC1740a.f15587a;
        int r22 = r02.f3081m;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        int r112 = r02.f3078e;
        int r122 = r02.f3077d;
        r13 = r02.f3076c;
        ScrollCaptureSession r17 = AbstractC0192i.g(r02.f3075b);
        f r03 = r02.f3074a;
        K2.h.R(r142);
    L41:
        i r143 = r03.f3093e;
        int r123 = AbstractC0984a.w(r122 - D5.b.M(r143.f3100b), 0, r143.f3099a);
        i r144 = r03.f3093e;
        int r113 = AbstractC0984a.w(r112 - D5.b.M(r144.f3100b), 0, r144.f3099a);
        int r145 = r13.f7355a;
        if (r123 == r113) goto L61;
        d0 r23 = r03.f3089a.c();
        if (r23 == null) goto L54;
        Canvas r32 = AbstractC0192i.i(r17).lockHardwareCanvas();
        Q.i(r32, X5.a.c());     // Catch: Throwable -> L50
        Canvas r42 = AbstractC1276d.f13043a;     // Catch: Throwable -> L50
        C1275c r43 = new C1275c();     // Catch: Throwable -> L50
        r43.f13040a = r32;     // Catch: Throwable -> L50
        r43.i(-r145, -r123);     // Catch: Throwable -> L50
        r23.v0(r43, null);     // Catch: Throwable -> L50
        AbstractC0192i.i(r17).unlockCanvasAndPost(r32);
        int r04 = D5.b.M(r03.f3093e.f3100b);
        return new Y0.i(r145, r123 + r04, r13.f7357c, r113 + r04);
    L50:
        th = move-exception;
        AbstractC0192i.i(r17).unlockCanvasAndPost(r32);
        throw th;
    L54:
        throw new IllegalStateException("Could not find coordinator for semantics node.");
    L61:
        return Y0.i.f7354e;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        int r114 = r02.f3078e;
        int r124 = r02.f3077d;
        r13 = r02.f3076c;
        ScrollCaptureSession r24 = AbstractC0192i.g(r02.f3075b);
        f r44 = r02.f3074a;
        K2.h.R(r142);
        int r52 = r114;
        int r146 = r124;
        r12 = r24;
        r11 = r44;
    L37:
        d r25 = d.f3082b;
        r02.f3074a = r11;
        r02.f3075b = r12;
        r02.f3076c = r13;
        r02.f3077d = r146;
        r02.f3078e = r52;
        r02.f3081m = 2;
        if (C0464d.H(r02.getContext()).b(r25, r02) == r16) goto L63;
        r03 = r11;
        r17 = r12;
        r122 = r146;
        r112 = r52;
        goto L41
    L63:
        return r16;
    L16:
        K2.h.R(r142);
        r146 = r13.f7356b;
        i r26 = r11.f3093e;
        r02.f3074a = r11;
        r02.f3075b = r12;
        r02.f3076c = r13;
        r02.f3077d = r146;
        r52 = r13.f7358d;
        r02.f3078e = r52;
        r02.f3081m = 1;
        if (r146 > r52) goto L57;
        int r45 = r52 - r146;
        int r6 = r26.f3099a;
        if (r45 > r6) goto L56;
        float r46 = r146;
        float r7 = r26.f3100b;
        Object r9 = C1514n.f14137a;
        if (r46 < r7) goto L26;
        if (r52 > (r6 + r7)) goto L26;
    L35:
        if (r9 != r16) goto L37;
        return r16;
    L26:
        if (r46 >= r7) goto L28;
        int r47 = r146;
    L29:
        Object r27 = r26.b(r47 - r7, r02);
        if (r27 == r16) goto L33;
        r27 = r9;
    L33:
        if (r27 != r16) goto L35;
        r9 = r27;
        goto L35
    L28:
        r47 = r52 - r6;
        goto L29
    L56:
        throw new IllegalArgumentException(AbstractC0028w.n("Expected range (", r45, r6, ") to be ≤ viewportSize=").toString());
    L57:
        r26.getClass();
        throw new IllegalArgumentException(("Expected min=" + r146 + " ≤ max=" + r52).toString());
    L7:
        r02 = new c(r11, r14);
        goto L8
    }

    public final void onScrollCaptureEnd(Runnable r52) {
        F.x(this.f3092d, y0.f3653a, new a(this, r52, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession r9, CancellationSignal r10, Rect r11, Consumer r12) {
        D0 r92 = F.x(this.f3092d, null, new b(this, r9, r11, r12, null), 3);
        r92.invokeOnCompletion(new C0045n(r10, 16));
        r10.setOnCancelListener(new r(r92, 1));
    }

    public final void onScrollCaptureSearch(CancellationSignal r12, Consumer r22) {
        AbstractC0083h.x(r22, M.A(this.f3090b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession r12, CancellationSignal r22, Runnable r32) {
        this.f3093e.f3100b = 0.0f;
        k r13 = this.f3091c;
        Boolean r23 = Boolean.TRUE;
        r13.f3102a.setValue(r23);
        r32.run();
    }
}
