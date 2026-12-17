package E0;

import android.os.Build;
import android.view.ViewConfiguration;
import s5.AbstractC1693g;

/* renamed from: E0.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0207p0 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f2110a;

    public C0207p0(ViewConfiguration r12) {
        this.f2110a = r12;
    }

    @Override // E0.i1
    public final float a() {
        return this.f2110a.getScaledMaximumFlingVelocity();
    }

    @Override // E0.i1
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // E0.i1
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // E0.i1
    public final float d() {
        return this.f2110a.getScaledTouchSlop();
    }

    @Override // E0.i1
    public final float e() {
        if (Build.VERSION.SDK_INT >= 34) goto L7;
        return 2.0f;
    L7:
        return C0210r0.f2114a.b(this.f2110a);
    }

    @Override // E0.i1
    public final float f() {
        if (Build.VERSION.SDK_INT >= 34) goto L7;
        return 16.0f;
    L7:
        return C0210r0.f2114a.a(this.f2110a);
    }

    @Override // E0.i1
    public final long g() {
        float r02 = 48;
        return AbstractC1693g.e(r02, r02);
    }
}
