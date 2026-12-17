package r1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public final class Z extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f15287a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f15288b;

    public Z(View r12, f0 r22) {
        this.f15287a = r22;
        this.f15288b = r12;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r32) {
        f0 r33 = this.f15287a;
        r33.f15312a.c(1.0f);
        b0.d(this.f15288b, r33);
    }
}
