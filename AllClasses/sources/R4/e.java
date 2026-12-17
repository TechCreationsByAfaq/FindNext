package R4;

import Q4.t;
import android.animation.Animator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class e extends ValueAnimator {

    /* renamed from: e, reason: collision with root package name */
    public static final LinearInterpolator f6279e = null;

    /* renamed from: a, reason: collision with root package name */
    public B5.c f6280a;

    /* renamed from: b, reason: collision with root package name */
    public final ValueAnimator f6281b;

    /* renamed from: c, reason: collision with root package name */
    public t f6282c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6283d;

    static {
        f6279e = new LinearInterpolator();
    }

    public e(TypeEvaluator r42) {
        setObjectValues(new Object[]{new Object[0]});
        super.setEvaluator(r42);
        super.addUpdateListener(new D4.b(this, 2));
        setDuration(1000);
        setInterpolator(f6279e);
        ValueAnimator r43 = clone();
        this.f6281b = r43;
        r43.setDuration(getDuration());
    }

    public final void a(Object[] r22, B5.c r32) {
        l.g(r22, "targets");
        b();
        if (r32 != null) goto L5;
        setObjectValues(Arrays.copyOf(r22, r22.length));
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new d(this, 0));
        return;
    L5:
        ValueAnimator r02 = this.f6281b;
        r32.invoke(r02);
        r02.setObjectValues(Arrays.copyOf(r22, r22.length));
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new d(this, 1));
    }

    public final void b() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new d(this, 2));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator clone() {
        return clone();
    }

    public abstract void d(float r12, Object r22);

    @Override // android.animation.ValueAnimator
    public final void setObjectValues(Object... r22) {
        l.g(r22, "values");
        super.setObjectValues(Arrays.copyOf(r22, r22.length));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Object clone() {
        return clone();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator clone() {
        ValueAnimator r02 = super.clone();
        l.f(r02, "super.clone()");
        return r02;
    }
}
