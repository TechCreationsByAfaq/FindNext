package D4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.mapbox.maps.MapboxCameraAnimationException;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.Iterator;
import java.util.LinkedHashSet;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class h implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4.i f1609b;

    public /* synthetic */ h(C4.i r12, int r22) {
        this.f1608a = r22;
        this.f1609b = r12;
    }

    public static final void a(h r7, Animator r8, int r9) {
        if ((r8 instanceof E4.d) == false) goto L5;
        E4.d r22 = (E4.d) r8;
    L6:
        if (r22 == null) goto L31;
        m r72 = (m) r7.f1609b;
        r72.getClass();
        if (r22.f2213p == false) goto L11;
        AnimationThreadController.INSTANCE.postOnMainThread(new l(new ValueAnimator[]{r22}, r72, false));
    L11:
        if (r22.f2214q == true) goto L29;
        LinkedHashSet r42 = r72.f1627b;
        r42.remove(r8);
        if (r42.isEmpty() == false) goto L20;
        MapboxMap r82 = r72.f1646z;
        if (r82 == null) goto L18;
        r82.setUserAnimationInProgress(false);
        goto L20
    L18:
        kotlin.jvm.internal.l.l("mapTransformDelegate");
        throw null;
    L20:
        Iterator r73 = r72.f1635o.iterator();
    L22:
        if (r73.hasNext() == false) goto L40;
        Y4.a r83 = (Y4.a) r73.next();
        int r12 = AbstractC1756i.e(r9);
        if (r12 != 0) goto L25;
        o r13 = r22.o();
        r83.getClass();
        kotlin.jvm.internal.l.g(r13, "type");
        goto L22
    L25:
        if (r12 != 1) goto L22;
        o r14 = r22.o();
        r83.getClass();
        kotlin.jvm.internal.l.g(r14, "type");
        goto L22
    L40:
        return;
    L29:
        return;
    L31:
        throw new MapboxCameraAnimationException("Could not finish animation as it must be an instance of CameraAnimator and not null!");
    L5:
        r22 = null;
        goto L6
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r42) {
        switch(this.f1608a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r42, "animator");
        return;
    L6:
        kotlin.jvm.internal.l.g(r42, "animation");
        AnimationThreadController.INSTANCE.postOnMainThread(new g(this, r42, 0));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r42) {
        switch(this.f1608a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r42, "animator");
        J4.a r43 = ((J4.e) this.f1609b).f3120c;
        if (r43 == null) goto L8;
        ((J4.c) r43).setCompassVisible(false);
        return;
    L8:
        kotlin.jvm.internal.l.l("compassView");
        throw null;
    L10:
        kotlin.jvm.internal.l.g(r42, "animation");
        AnimationThreadController.INSTANCE.postOnMainThread(new g(this, r42, 1));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator r22) {
        switch(this.f1608a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r22, "animator");
        return;
    L6:
        kotlin.jvm.internal.l.g(r22, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r6) {
        switch(this.f1608a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g(r6, "animator");
        return;
    L6:
        kotlin.jvm.internal.l.g(r6, "animation");
        AnimationThreadController r02 = AnimationThreadController.INSTANCE;
        if (r02.getUsingBackgroundThread() == true) goto L9;
    L11:
        r02.postOnMainThread(new g(this, r6, 2));
        return;
    L9:
        if (r6.getDuration() != 0) goto L11;
        E4.d r12 = (E4.d) r6;
        I5.j[] r22 = m.f1622D;
        m r23 = (m) this.f1609b;
        r23.getClass();
        r12.m(new b(new i(r23, r12), 0));
        goto L11
    }
}
