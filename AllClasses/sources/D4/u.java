package D4;

import android.animation.TimeInterpolator;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f1685a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f1686b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f1687c;

    public u(String r12, Long r22, TimeInterpolator r32) {
        this.f1685a = r12;
        this.f1686b = r22;
        this.f1687c = r32;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 == null) goto L8;
        Class<?> r22 = r6.getClass();
    L10:
        if (u.class.equals(r22) == true) goto L12;
        return false;
    L12:
        kotlin.jvm.internal.l.e(r6, "null cannot be cast to non-null type com.mapbox.maps.plugin.animation.MapAnimationOptions");
        u r62 = (u) r6;
        if (this.f1685a.equals(r62.f1685a) == true) goto L16;
        return false;
    L16:
        if (this.f1686b.equals(r62.f1686b) == true) goto L19;
        return false;
    L19:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L22;
        return false;
    L22:
        if (kotlin.jvm.internal.l.c(this.f1687c, r62.f1687c) == true) goto L24;
        return false;
    L24:
        return true;
    L8:
        r22 = null;
        goto L10
    }

    public final int hashCode() {
        int r02 = this.f1685a.hashCode() * 31;
        int r12 = (this.f1686b.hashCode() + r02) * 961;
        TimeInterpolator r03 = this.f1687c;
        if (r03 == null) goto L5;
        int r04 = r03.hashCode();
    L7:
        return r12 + r04;
    L5:
        r04 = 0;
        goto L7
    }
}
