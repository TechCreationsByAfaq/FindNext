package R4;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class d extends m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6277a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f6278b;

    public /* synthetic */ d(e r12, int r22) {
        this.f6277a = r22;
        this.f6278b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f6277a) {
            case 0: goto L14;
            case 1: goto L12;
            default: goto L4;
        };
    L4:
        e r02 = this.f6278b;
        if (r02.isRunning() == false) goto L7;
        r02.cancel();
    L7:
        ValueAnimator r03 = r02.f6281b;
        if (r03.isRunning() == false) goto L11;
        r03.cancel();
    L11:
        return C1514n.f14137a;
    L12:
        this.f6278b.f6281b.start();
        return C1514n.f14137a;
    L14:
        this.f6278b.start();
        return C1514n.f14137a;
    }
}
