package W4;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public float f7211a;

    /* renamed from: b, reason: collision with root package name */
    public float f7212b;

    /* renamed from: c, reason: collision with root package name */
    public int f7213c;

    /* renamed from: d, reason: collision with root package name */
    public List f7214d;

    /* renamed from: e, reason: collision with root package name */
    public List f7215e;

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof i) == true) goto L8;
        return false;
    L8:
        i r53 = (i) r52;
        float r12 = r53.f7211a;
        if (Float.compare(this.f7211a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f7212b, r53.f7212b) == 0) goto L15;
        return false;
    L15:
        if (this.f7213c == r53.f7213c) goto L18;
        return false;
    L18:
        if (l.c(this.f7214d, r53.f7214d) == true) goto L21;
        return false;
    L21:
        if (l.c(this.f7215e, r53.f7215e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f7211a) * 31;
        int r03 = (f5.f.o(this.f7212b, r02, 31) + this.f7213c) * 31;
        int r22 = (this.f7214d.hashCode() + r03) * 31;
        return this.f7215e.hashCode() + r22;
    }

    public final String toString() {
        return "SegmentsConfiguration(unitDistance=" + this.f7211a + ", unitBarWidth=" + this.f7212b + ", rectCount=" + this.f7213c + ", labelTexts=" + this.f7214d + ", labelMarginsAndAnchor=" + this.f7215e + ')';
    }
}
