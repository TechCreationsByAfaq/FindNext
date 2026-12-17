package N4;

import android.animation.ValueAnimator;
import o5.C1514n;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N1.a f4240b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f4241c;

    public /* synthetic */ l(N1.a r12, long r22, int r42) {
        this.f4239a = r42;
        this.f4240b = r12;
        this.f4241c = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f4239a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ValueAnimator r33 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r33, "$this$createZoomAnimator");
        r33.setInterpolator(this.f4240b);
        r33.setDuration(this.f4241c);
        return C1514n.f14137a;
    L6:
        ValueAnimator r34 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r34, "$this$createAnchorAnimator");
        r34.setInterpolator(this.f4240b);
        r34.setDuration(this.f4241c);
        return C1514n.f14137a;
    L8:
        ValueAnimator r35 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r35, "$this$createBearingAnimator");
        r35.setInterpolator(this.f4240b);
        r35.setDuration(this.f4241c);
        return C1514n.f14137a;
    L10:
        ValueAnimator r36 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r36, "$this$createAnchorAnimator");
        r36.setInterpolator(this.f4240b);
        r36.setDuration(this.f4241c);
        return C1514n.f14137a;
    }
}
