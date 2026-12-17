package Y1;

import android.animation.TypeEvaluator;

/* loaded from: classes.dex */
public final class f implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public j1.f[] f7388a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float r9, Object r10, Object r11) {
        j1.f[] r102 = (j1.f[]) r10;
        j1.f[] r112 = (j1.f[]) r11;
        if (v0.c.m(r102, r112) == false) goto L18;
        if (v0.c.m(this.f7388a, r102) == true) goto L7;
        this.f7388a = v0.c.E(r102);
    L7:
        int r12 = 0;
    L9:
        if (r12 >= r102.length) goto L16;
        j1.f r22 = this.f7388a[r12];
        j1.f r32 = r102[r12];
        j1.f r42 = r112[r12];
        r22.getClass();
        r22.f12673a = r32.f12673a;
        int r52 = 0;
    L11:
        float[] r6 = r32.f12674b;
        if (r52 >= r6.length) goto L14;
        r22.f12674b[r52] = (r42.f12674b[r52] * r9) + ((1.0f - r9) * r6[r52]);
        r52 = r52 + 1;
        goto L11
    L14:
        r12 = r12 + 1;
        goto L9
    L16:
        return this.f7388a;
    L18:
        throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
    }
}
