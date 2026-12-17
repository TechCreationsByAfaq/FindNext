package D4;

import C.C0110l;
import android.animation.ValueAnimator;
import android.view.View;
import com.mapbox.maps.threading.AnimationThreadController;
import i.C1151A;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1596a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1597b;

    public /* synthetic */ b(L3.c r12, View r22) {
        this.f1596a = 3;
        this.f1597b = r12;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator r52) {
        switch(this.f1596a) {
            case 0: goto L16;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((View) ((C1151A) ((L3.c) this.f1597b).f3528b).j.getParent()).invalidate();
        return;
    L6:
        R4.e r02 = (R4.e) this.f1597b;
        kotlin.jvm.internal.l.g(r52, "it");
        AnimationThreadController.INSTANCE.postOnMainThread(new C0110l(18, r52, r02));
        return;
    L8:
        J4.e r12 = (J4.e) this.f1597b;
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r52, "it");
        Object r53 = r52.getAnimatedValue();
        kotlin.jvm.internal.l.e(r53, "null cannot be cast to non-null type kotlin.Float");
        float r54 = ((Float) r53).floatValue();
        if (r54 >= r12.f3125m.f3489l) goto L15;
        J4.a r03 = r12.f3120c;
        if (r03 == null) goto L13;
        ((J4.c) r03).setCompassAlpha(r54);
        return;
    L13:
        kotlin.jvm.internal.l.l("compassView");
        throw null;
    L15:
        return;
    L16:
        i r04 = (i) this.f1597b;
        kotlin.jvm.internal.l.g(r52, "it");
        AnimationThreadController.INSTANCE.postOnMainThread(r04);
    }

    public /* synthetic */ b(Object r12, int r22) {
        this.f1596a = r22;
        this.f1597b = r12;
    }
}
