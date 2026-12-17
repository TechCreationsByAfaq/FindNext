package r1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import j1.C1226c;
import java.util.Collections;

/* loaded from: classes.dex */
public final class Y implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f15282a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f15283b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f15284c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f15286e;

    public Y(f0 r12, u0 r22, u0 r32, int r42, View r52) {
        this.f15282a = r12;
        this.f15283b = r22;
        this.f15284c = r32;
        this.f15285d = r42;
        this.f15286e = r52;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator r17) {
        float r22 = r17.getAnimatedFraction();
        f0 r32 = this.f15282a;
        r32.f15312a.c(r22);
        float r23 = r32.f15312a.b();
        PathInterpolator r42 = b0.f15295d;
        int r43 = Build.VERSION.SDK_INT;
        u0 r52 = this.f15283b;
        if (r43 < 30) goto L6;
        l0 r44 = new k0(r52);
    L9:
        int r6 = 1;
    L11:
        if (r6 > 256) goto L18;
        int r7 = this.f15285d & r6;
        r0 r8 = r52.f15355a;
        if (r7 != 0) goto L16;
        r44.c(r6, r8.f(r6));
        float r172 = r23;
        f0 r82 = r32;
    L17:
        r6 = r6 << 1;
        r23 = r172;
        r32 = r82;
        goto L11
    L16:
        C1226c r72 = r8.f(r6);
        float r9 = r72.f12668a - this.f15284c.f15355a.f(r6).f12668a;
        int r11 = (int) (((r72.f12669b - r8.f12669b) * r10) + 0.5d);
        r172 = r23;
        int r12 = (int) (((r72.f12670c - r8.f12670c) * r10) + 0.5d);
        float r24 = (r72.f12671d - r8.f12671d) * (1.0f - r23);
        r82 = r32;
        r44.c(r6, u0.a(r72, (int) ((r9 * r10) + 0.5d), r11, r12, (int) (r24 + 0.5d)));
        goto L17
    L18:
        u0 r13 = r44.b();
        Collections.singletonList(r32);
        b0.f(this.f15286e, r13);
        return;
    L6:
        if (r43 < 29) goto L8;
        r44 = new j0(r52);
        goto L9
    L8:
        r44 = new h0(r52);
        goto L9
    }
}
