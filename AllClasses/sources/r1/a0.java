package r1;

import L5.C0;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import j1.C1226c;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class a0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final A.W f15290a;

    /* renamed from: b, reason: collision with root package name */
    public u0 f15291b;

    public a0(View r22, A.W r32) {
        this.f15290a = r32;
        WeakHashMap r33 = N.f15274a;
        u0 r23 = E.a(r22);
        if (r23 == null) goto L12;
        int r34 = Build.VERSION.SDK_INT;
        if (r34 < 30) goto L8;
        l0 r35 = new k0(r23);
    L11:
        u0 r24 = r35.b();
    L13:
        this.f15291b = r24;
        return;
    L8:
        if (r34 < 29) goto L10;
        r35 = new j0(r23);
        goto L11
    L10:
        r35 = new h0(r23);
        goto L11
    L12:
        r24 = null;
        goto L13
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View r20, WindowInsets r21) {
        if (r20.isLaidOut() == true) goto L6;
        this.f15291b = u0.c(r20, r21);
        return b0.h(r20, r21);
    L6:
        u0 r9 = u0.c(r20, r21);
        if (this.f15291b != null) goto L10;
        WeakHashMap r32 = N.f15274a;
        this.f15291b = E.a(r20);
    L10:
        if (this.f15291b != null) goto L13;
        this.f15291b = r9;
        return b0.h(r20, r21);
    L13:
        A.W r33 = b0.i(r20);
        if (r33 != null) goto L16;
    L19:
        u0 r34 = this.f15291b;
        int r6 = 1;
        int r52 = 0;
    L20:
        r0 r10 = r9.f15355a;
        if (r6 > 256) goto L26;
        if (r10.f(r6).equals(r34.f15355a.f(r6)) == true) goto L25;
        r52 = r52 | r6;
    L25:
        r6 = r6 << 1;
        goto L20
    L26:
        if (r52 == 0) goto L28;
        u0 r62 = this.f15291b;
        if ((r52 & 8) != 0) goto L32;
        Interpolator r12 = b0.f15297f;
    L36:
        f0 r11 = new f0(r52, r12, 160);
        r11.f15312a.c(0.0f);
        ValueAnimator r122 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(r11.f15312a.a());
        C1226c r13 = r10.f(r52);
        C1226c r22 = r62.f15355a.f(r52);
        int r35 = Math.min(r13.f12668a, r22.f12668a);
        int r102 = r13.f12669b;
        int r132 = r22.f12669b;
        int r14 = Math.min(r102, r132);
        int r15 = r13.f12670c;
        int r42 = r22.f12670c;
        int r02 = Math.min(r15, r42);
        int r123 = r13.f12671d;
        int r17 = r52;
        int r53 = r22.f12671d;
        c5.p0 r103 = new c5.p0(21, C1226c.b(r35, r14, r02, Math.min(r123, r53)), C1226c.b(Math.max(r13.f12668a, r22.f12668a), Math.max(r102, r132), Math.max(r15, r42), Math.max(r123, r53)));
        b0.e(r20, r21, false);
        r122.addUpdateListener(new Y(r11, r9, r62, r17, r20));
        r122.addListener(new Z(r20, r11));
        C0 r03 = new C0(r20, r11, r103, r122);
        if (r20 == null) goto L41;
        ViewTreeObserverOnPreDrawListenerC1660s r16 = new ViewTreeObserverOnPreDrawListenerC1660s(r20, r03);
        r20.getViewTreeObserver().addOnPreDrawListener(r16);
        r20.addOnAttachStateChangeListener(r16);
        this.f15291b = r9;
        return b0.h(r20, r21);
    L41:
        throw new NullPointerException("view == null");
    L32:
        if (r10.f(8).f12671d <= r62.f15355a.f(8).f12671d) goto L34;
        r12 = b0.f15295d;
        goto L36
    L34:
        r12 = b0.f15296e;
        goto L36
    L28:
        return b0.h(r20, r21);
    L16:
        if (Objects.equals(r33.f78a, r21) == false) goto L19;
        return b0.h(r20, r21);
    }
}
