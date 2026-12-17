package N4;

import android.animation.ValueAnimator;
import o5.C1514n;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final m f4242b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final m f4243c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final m f4244d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final m f4245e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4246a;

    static {
        f4242b = new m(1, 0);
        f4243c = new m(1, 1);
        f4244d = new m(1, 2);
        f4245e = new m(1, 3);
    }

    public /* synthetic */ m(int r12, int r22) {
        this.f4246a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f4246a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ValueAnimator r33 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r33, "$this$createZoomAnimator");
        r33.setDuration(0);
        return C1514n.f14137a;
    L6:
        ValueAnimator r34 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r34, "$this$createAnchorAnimator");
        r34.setDuration(0);
        return C1514n.f14137a;
    L8:
        ValueAnimator r35 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r35, "$this$createBearingAnimator");
        r35.setDuration(0);
        return C1514n.f14137a;
    L10:
        ValueAnimator r36 = (ValueAnimator) r32;
        kotlin.jvm.internal.l.g(r36, "$this$createAnchorAnimator");
        r36.setDuration(0);
        return C1514n.f14137a;
    }
}
