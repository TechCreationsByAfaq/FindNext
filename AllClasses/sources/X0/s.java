package x0;

import android.view.MotionEvent;
import o5.C1514n;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f16772b;

    public /* synthetic */ s(t r12, int r22) {
        this.f16771a = r22;
        this.f16772b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f16771a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        MotionEvent r23 = (MotionEvent) r22;
        b1.c r02 = this.f16772b.f16773a;
        if (r02 == null) goto L8;
        r02.invoke(r23);
        return C1514n.f14137a;
    L8:
        kotlin.jvm.internal.l.l("onTouchEvent");
        throw null;
    L10:
        MotionEvent r24 = (MotionEvent) r22;
        b1.c r03 = this.f16772b.f16773a;
        if (r03 == null) goto L14;
        r03.invoke(r24);
        return C1514n.f14137a;
    L14:
        kotlin.jvm.internal.l.l("onTouchEvent");
        throw null;
    }
}
