package D4;

import Q4.v;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import r1.W;

/* loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1603a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1604b;

    public /* synthetic */ f(Object r12, int r22) {
        this.f1603a = r22;
        this.f1604b = r12;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator r22) {
        switch(this.f1603a) {
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        super.onAnimationCancel(r22);
        return;
    L6:
        ((W) this.f1604b).b();
        return;
    L8:
        ActionBarOverlayLayout r02 = (ActionBarOverlayLayout) this.f1604b;
        r02.f8783B = null;
        r02.f8798p = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator r42) {
        switch(this.f1603a) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L4;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        super.onAnimationEnd(r42);
        return;
    L6:
        ((W) this.f1604b).a();
        return;
    L8:
        ActionBarOverlayLayout r02 = (ActionBarOverlayLayout) this.f1604b;
        r02.f8783B = null;
        r02.f8798p = false;
        return;
    L10:
        kotlin.jvm.internal.l.g(r42, "animation");
        ((R4.f) ((v) this.f1604b).f5940d.f649c).f6285l = false;
        r42.removeListener(this);
        return;
    L12:
        kotlin.jvm.internal.l.g(r42, "animation");
        m r03 = (m) this.f1604b;
        t r12 = r03.f1628c;
        if (r12 == null) goto L15;
        AnimatorSet r13 = r12.f1684b;
    L16:
        if (r13 != r42) goto L19;
        r03.f1628c = null;
        return;
    L19:
        return;
    L15:
        r13 = null;
        goto L16
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator r52) {
        switch(this.f1603a) {
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        super.onAnimationRepeat(r52);
        return;
    L6:
        kotlin.jvm.internal.l.g(r52, "animation");
        super.onAnimationRepeat(r52);
        Double r53 = Double.valueOf(0.0d);
        R4.h r02 = (R4.h) this.f1604b;
        r02.setObjectValues(new Object[]{r53, Double.valueOf(r02.f6289l)});
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator r22) {
        switch(this.f1603a) {
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        super.onAnimationStart(r22);
        return;
    L6:
        ((W) this.f1604b).c();
    }

    public f(W r12, View r22) {
        this.f1603a = 4;
        this.f1604b = r12;
    }
}
