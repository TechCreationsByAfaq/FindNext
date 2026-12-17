package D4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.mapbox.maps.MapboxLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1599a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E4.d f1600b;

    public /* synthetic */ d(E4.d r12, int r22) {
        this.f1599a = r22;
        this.f1600b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1599a) {
            case 0: goto L45;
            case 1: goto L43;
            case 2: goto L41;
            case 3: goto L36;
            case 4: goto L31;
            default: goto L4;
        };
    L4:
        E4.d r02 = this.f1600b;
        if (r02.f2207e == false) goto L28;
        r02.f2212o = false;
        if (r02.getDuration() == 0) goto L9;
    L27:
        E4.d.j(r02);
    L30:
        return C1514n.f14137a;
    L9:
        if (r02.getStartDelay() != 0) goto L27;
        ArrayList<Animator.AnimatorListener> r12 = r02.getListeners();
        kotlin.jvm.internal.l.f(r12, "listeners");
        List r13 = AbstractC1545k.J0(r12);
        Iterator r22 = r13.iterator();
    L12:
        if (r22.hasNext() == false) goto L14;
        ((Animator.AnimatorListener) r22.next()).onAnimationStart(r02);
        goto L12
    L14:
        b r23 = r02.f2208f;
        if (r23 == null) goto L17;
        r23.onAnimationUpdate(r02);
    L17:
        Iterator r24 = r02.f2210m.iterator();
    L19:
        if (r24.hasNext() == false) goto L23;
        ValueAnimator.AnimatorUpdateListener r32 = (ValueAnimator.AnimatorUpdateListener) r24.next();
        if (r32 == null) goto L19;
        r32.onAnimationUpdate(r02);
        goto L19
    L23:
        Iterator r14 = r13.iterator();
    L25:
        if (r14.hasNext() == false) goto L30;
        ((Animator.AnimatorListener) r14.next()).onAnimationEnd(r02);
        goto L25
    L28:
        MapboxLogger.logW("Mbgl-CameraAnimator", "Animation " + r02.o() + " was not registered and will not run. Register it with registerAnimation() method.");
        goto L30
    L31:
        E4.d r03 = this.f1600b;
        E4.d.g(r03);
        b r15 = r03.f2208f;
        if (r15 == null) goto L34;
        E4.d.b(r03, r15);
    L34:
        r03.f2210m.clear();
        return C1514n.f14137a;
    L36:
        E4.d r04 = this.f1600b;
        E4.d.f(r04);
        h r16 = r04.f2209l;
        if (r16 == null) goto L39;
        E4.d.a(r04, r16);
    L39:
        r04.f2211n.clear();
        return C1514n.f14137a;
    L41:
        E4.d r05 = this.f1600b;
        r05.f2212o = true;
        E4.d.d(r05);
        return C1514n.f14137a;
    L43:
        this.f1600b.cancel();
        return C1514n.f14137a;
    L45:
        this.f1600b.cancel();
        return C1514n.f14137a;
    }
}
