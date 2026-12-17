package D4;

import android.animation.AnimatorSet;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.threading.AnimationThreadController;

/* loaded from: classes.dex */
public final class t implements Cancelable {

    /* renamed from: a, reason: collision with root package name */
    public final String f1683a;

    /* renamed from: b, reason: collision with root package name */
    public final AnimatorSet f1684b;

    public t(String r12, AnimatorSet r22) {
        this.f1683a = r12;
        this.f1684b = r22;
    }

    @Override // com.mapbox.common.Cancelable
    public final void cancel() {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new e(this, 2));
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof t) == true) goto L8;
        return false;
    L8:
        t r53 = (t) r52;
        String r12 = r53.f1683a;
        if (kotlin.jvm.internal.l.c(this.f1683a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f1684b, r53.f1684b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r02 = this.f1683a;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r12 = this.f1684b.hashCode();
        return r12 + (r03 * 31);
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final String toString() {
        return "HighLevelAnimatorSet(owner=" + this.f1683a + ", animatorSet=" + this.f1684b + ')';
    }
}
