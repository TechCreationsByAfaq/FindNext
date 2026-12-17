package r1;

import android.os.Build;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public e0 f15312a;

    public f0(int r32, Interpolator r42, long r52) {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        this.f15312a = new d0(N0.h.h(r32, r42, r52));
        return;
    L5:
        this.f15312a = new b0(r42, r52);
    }
}
