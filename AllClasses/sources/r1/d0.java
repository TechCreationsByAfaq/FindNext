package r1;

import android.view.WindowInsetsAnimation;

/* loaded from: classes.dex */
public final class d0 extends e0 {

    /* renamed from: d, reason: collision with root package name */
    public final WindowInsetsAnimation f15308d;

    public d0(WindowInsetsAnimation r42) {
        super(null, 0);
        this.f15308d = r42;
    }

    @Override // r1.e0
    public final long a() {
        return N0.h.c(this.f15308d);
    }

    @Override // r1.e0
    public final float b() {
        return N0.h.a(this.f15308d);
    }

    @Override // r1.e0
    public final void c(float r22) {
        N0.h.p(this.f15308d, r22);
    }
}
