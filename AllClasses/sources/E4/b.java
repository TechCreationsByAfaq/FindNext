package E4;

import android.animation.Animator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class b extends m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2196a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Animator.AnimatorListener f2197b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2198c;

    public b(d r22, Animator.AnimatorListener r32) {
        this.f2196a = 0;
        this.f2198c = r22;
        this.f2197b = r32;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f2196a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        d r02 = this.f2198c;
        D4.h r12 = r02.f2209l;
        Animator.AnimatorListener r22 = this.f2197b;
        if (kotlin.jvm.internal.l.c(r22, r12) == true) goto L7;
        d.h(r02, r22);
    L7:
        CopyOnWriteArraySet r03 = r02.f2211n;
        if (r03.contains(r22) == false) goto L11;
        r03.remove(r22);
    L11:
        return C1514n.f14137a;
    L12:
        d r04 = this.f2198c;
        D4.h r13 = r04.f2209l;
        Animator.AnimatorListener r23 = this.f2197b;
        if (r13 == null) goto L15;
        d.a(r04, r23);
    L15:
        r04.f2211n.add(r23);
        return C1514n.f14137a;
    }

    public b(Animator.AnimatorListener r22, d r32) {
        this.f2196a = 1;
        this.f2197b = r22;
        this.f2198c = r32;
        super(0);
    }
}
