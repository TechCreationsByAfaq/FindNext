package v;

import android.content.Context;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class Q extends EdgeEffect {

    /* renamed from: a, reason: collision with root package name */
    public final float f15944a;

    /* renamed from: b, reason: collision with root package name */
    public float f15945b;

    public Q(Context r22) {
        super(r22);
        this.f15944a = T3.A.a(r22).f7347a * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int r22) {
        this.f15945b = 0.0f;
        super.onAbsorb(r22);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float r22, float r32) {
        this.f15945b = 0.0f;
        super.onPull(r22, r32);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f15945b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float r22) {
        this.f15945b = 0.0f;
        super.onPull(r22);
    }
}
