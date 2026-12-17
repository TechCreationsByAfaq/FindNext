package E4;

import D4.n;
import D4.o;
import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.threading.AnimationThreadController;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public abstract class d extends ValueAnimator {

    /* renamed from: r, reason: collision with root package name */
    public static final ScreenCoordinate f2202r = null;

    /* renamed from: a, reason: collision with root package name */
    public final TypeEvaluator f2203a;

    /* renamed from: b, reason: collision with root package name */
    public String f2204b;

    /* renamed from: c, reason: collision with root package name */
    public final Serializable f2205c;

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f2206d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2207e;

    /* renamed from: f, reason: collision with root package name */
    public D4.b f2208f;

    /* renamed from: l, reason: collision with root package name */
    public D4.h f2209l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArraySet f2210m;

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArraySet f2211n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f2212o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2213p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2214q;

    static {
        f2202r = new ScreenCoordinate(0.0d, 0.0d);
    }

    public d(TypeEvaluator r32, n r42) {
        kotlin.jvm.internal.l.g(r32, "evaluator");
        this.f2203a = r32;
        this.f2204b = r42.f1649c;
        this.f2205c = r42.f1648b;
        Object[] r43 = r42.f1647a;
        this.f2206d = r43;
        this.f2210m = new CopyOnWriteArraySet();
        this.f2211n = new CopyOnWriteArraySet();
        Object r44 = r43[0];
        setObjectValues(new Object[]{r44, r44});
        super.setEvaluator(r32);
    }

    public static final /* synthetic */ void a(d r02, Animator.AnimatorListener r12) {
        super.addListener(r12);
    }

    public static final /* synthetic */ void b(d r02, ValueAnimator.AnimatorUpdateListener r12) {
        super.addUpdateListener(r12);
    }

    public static final /* synthetic */ void d(d r02) {
        super.cancel();
    }

    public static final /* synthetic */ void f(d r02) {
        super.removeAllListeners();
    }

    public static final /* synthetic */ void g(d r02) {
        super.removeAllUpdateListeners();
    }

    public static final /* synthetic */ void h(d r02, Animator.AnimatorListener r12) {
        super.removeListener(r12);
    }

    public static final /* synthetic */ void i(d r02, ValueAnimator.AnimatorUpdateListener r12) {
        super.removeUpdateListener(r12);
    }

    public static final /* synthetic */ void j(d r02) {
        super.start();
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener r32) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new b(this, r32));
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener r32) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new c(this, r32));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new D4.d(this, 2));
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        if (getDuration() == 0) goto L5;
    L12:
        Object r02 = super.getAnimatedValue();
        kotlin.jvm.internal.l.f(r02, "super.getAnimatedValue()");
        return r02;
    L5:
        if (getStartDelay() != 0) goto L12;
        Object[] r12 = this.f2206d;
        kotlin.jvm.internal.l.g(r12, "<this>");
        if (r12.length == 0) goto L11;
        Object r03 = r12[r12.length - 1];
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type kotlin.Any");
        return r03;
    L11:
        throw new NoSuchElementException("Array is empty.");
    }

    public final void l(D4.h r22) {
        super.removeAllListeners();
        this.f2207e = true;
        this.f2209l = r22;
        super.addListener(r22);
        Iterator r23 = this.f2211n.iterator();
    L4:
        if (r23.hasNext() == false) goto L6;
        super.addListener((Animator.AnimatorListener) r23.next());
        goto L4
    }

    public final void m(D4.b r22) {
        super.removeAllUpdateListeners();
        this.f2208f = r22;
        super.addUpdateListener(r22);
        Iterator r23 = this.f2210m.iterator();
    L4:
        if (r23.hasNext() == false) goto L6;
        super.addUpdateListener((ValueAnimator.AnimatorUpdateListener) r23.next());
        goto L4
    }

    public final Object n(float r52) {
        Object[] r02 = this.f2206d;
        if (r02.length != 1) goto L20;
        Serializable r12 = this.f2205c;
        if (r12 == null) goto L18;
        if (r12 != null) goto L8;
        r12 = null;
    L8:
        if (r12 == null) goto L16;
        float r53 = getInterpolator().getInterpolation(r52);
        if (r02.length == 0) goto L14;
        Object r03 = r02[r02.length - 1];
        return this.f2203a.evaluate(r53, r12, r03);
    L14:
        throw new NoSuchElementException("Array is empty.");
    L16:
        throw new UnsupportedOperationException("Could not resolve start value for animator");
    L18:
        throw new UnsupportedOperationException("getAnimatedValueAt() is only supported for animators with a startValue or a non-null current camera state must be provided.");
    L20:
        throw new UnsupportedOperationException("getAnimatedValueAt() is only supported for single target animations.");
    }

    public abstract o o();

    public final void p() {
        super.removeListener(this.f2209l);
        this.f2209l = null;
        this.f2207e = false;
    }

    public final void q() {
        super.removeUpdateListener(this.f2208f);
        this.f2208f = null;
    }

    public Object[] r(Object r6) {
        kotlin.jvm.internal.l.g(r6, "startValue");
        Object[] r02 = this.f2206d;
        int r12 = r02.length + 1;
        Object[] r22 = new Object[r12];
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L8;
        if (r32 != 0) goto L6;
        Object r42 = r6;
    L7:
        r22[r32] = r42;
        r32 = r32 + 1;
        goto L3
    L6:
        r42 = r02[r32 - 1];
        goto L7
    L8:
        return r22;
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new D4.d(this, 3));
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new D4.d(this, 4));
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener r32) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new b(r32, this));
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener r32) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new c(r32, this));
    }

    @Override // android.animation.ValueAnimator
    public final void setObjectValues(Object... r22) {
        kotlin.jvm.internal.l.g(r22, "values");
        super.setObjectValues(Arrays.copyOf(r22, r22.length));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new D4.d(this, 5));
    }
}
