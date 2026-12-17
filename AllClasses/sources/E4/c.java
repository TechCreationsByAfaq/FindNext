package E4;

import android.animation.ValueAnimator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class c extends m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f2200b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2201c;

    public c(d r22, ValueAnimator.AnimatorUpdateListener r32) {
        this.f2199a = 0;
        this.f2201c = r22;
        this.f2200b = r32;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f2199a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        d r02 = this.f2201c;
        D4.b r12 = r02.f2208f;
        ValueAnimator.AnimatorUpdateListener r22 = this.f2200b;
        if (kotlin.jvm.internal.l.c(r22, r12) == true) goto L7;
        d.i(r02, r22);
    L7:
        CopyOnWriteArraySet r03 = r02.f2210m;
        if (r03.contains(r22) == false) goto L11;
        r03.remove(r22);
    L11:
        return C1514n.f14137a;
    L12:
        d r04 = this.f2201c;
        D4.b r13 = r04.f2208f;
        ValueAnimator.AnimatorUpdateListener r23 = this.f2200b;
        if (r13 == null) goto L15;
        d.b(r04, r23);
    L15:
        r04.f2210m.add(r23);
        return C1514n.f14137a;
    }

    public c(ValueAnimator.AnimatorUpdateListener r22, d r32) {
        this.f2199a = 1;
        this.f2200b = r22;
        this.f2201c = r32;
        super(0);
    }
}
