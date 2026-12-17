package N4;

import D0.Y;
import S0.r;
import android.animation.Animator;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class k implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4237a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f4238b;

    public /* synthetic */ k(o r12, int r22) {
        this.f4237a = r22;
        this.f4238b = r12;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r22) {
        switch(this.f4237a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r22, "animator");
        return;
    L6:
        kotlin.jvm.internal.l.g(r22, "animator");
        return;
    L8:
        kotlin.jvm.internal.l.g(r22, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r42) {
        switch(this.f4237a) {
            case 0: goto L20;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r42, "animator");
        return;
    L6:
        kotlin.jvm.internal.l.g(r42, "animator");
        o r43 = this.f4238b;
        Y r02 = r43.f4275c;
        if (r02 == null) goto L18;
        kotlin.jvm.internal.l.f((l4.p) r02.f1204e, "gesturesManager.standardScaleGestureDetector");
        Iterator r03 = r43.f4290w.iterator();
        if (r03.hasNext() == true) goto L17;
        D4.a r04 = r43.f4283p;
        if (r04 == null) goto L14;
        D4.m r05 = (D4.m) r04;
        r05.j(r43.L);
        return;
    L14:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    L17:
        throw r.o(r03);
    L18:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L20:
        kotlin.jvm.internal.l.g(r42, "animator");
        o r44 = this.f4238b;
        D4.a r06 = r44.f4283p;
        if (r06 == null) goto L24;
        D4.m r07 = (D4.m) r06;
        r07.j(r44.f4264R);
        return;
    L24:
        kotlin.jvm.internal.l.l("cameraAnimationsPlugin");
        throw null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r22) {
        switch(this.f4237a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r22, "animator");
        return;
    L6:
        kotlin.jvm.internal.l.g(r22, "animator");
        return;
    L8:
        kotlin.jvm.internal.l.g(r22, "animator");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r32) {
        switch(this.f4237a) {
            case 0: goto L15;
            case 1: goto L13;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r32, "animator");
        o r33 = this.f4238b;
        Y r02 = r33.f4275c;
        if (r02 == null) goto L11;
        kotlin.jvm.internal.l.f((l4.p) r02.f1204e, "gesturesManager.standardScaleGestureDetector");
        Iterator r34 = r33.f4290w.iterator();
        if (r34.hasNext() == true) goto L10;
        return;
    L10:
        throw r.o(r34);
    L11:
        kotlin.jvm.internal.l.l("gesturesManager");
        throw null;
    L13:
        kotlin.jvm.internal.l.g(r32, "animator");
        return;
    L15:
        kotlin.jvm.internal.l.g(r32, "animator");
    }
}
