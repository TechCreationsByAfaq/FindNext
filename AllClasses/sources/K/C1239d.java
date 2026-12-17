package k;

import android.animation.TimeInterpolator;

/* renamed from: k.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1239d implements TimeInterpolator {

    /* renamed from: a, reason: collision with root package name */
    public int[] f12844a;

    /* renamed from: b, reason: collision with root package name */
    public int f12845b;

    /* renamed from: c, reason: collision with root package name */
    public int f12846c;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float r52) {
        int r53 = (int) ((r52 * this.f12846c) + 0.5f);
        int r02 = this.f12845b;
        int[] r12 = this.f12844a;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L7;
        int r32 = r12[r22];
        if (r53 < r32) goto L7;
        r53 = r53 - r32;
        r22 = r22 + 1;
    L7:
        if (r22 >= r02) goto L9;
        float r54 = r53 / this.f12846c;
    L11:
        return (r22 / r02) + r54;
    L9:
        r54 = 0.0f;
        goto L11
    }
}
