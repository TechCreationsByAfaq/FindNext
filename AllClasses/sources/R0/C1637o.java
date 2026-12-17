package r0;

/* renamed from: r0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1637o extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15228c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15229d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15230e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15231f;

    public C1637o(float r22, float r32, float r42, float r52) {
        super(1);
        this.f15228c = r22;
        this.f15229d = r32;
        this.f15230e = r42;
        this.f15231f = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1637o) == true) goto L8;
        return false;
    L8:
        C1637o r53 = (C1637o) r52;
        float r12 = r53.f15228c;
        if (Float.compare(this.f15228c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15229d, r53.f15229d) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f15230e, r53.f15230e) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.f15231f, r53.f15231f) == 0) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15228c) * 31;
        int r03 = f5.f.o(this.f15229d, r02, 31);
        int r04 = f5.f.o(this.f15230e, r03, 31);
        return Float.floatToIntBits(this.f15231f) + r04;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("QuadTo(x1=");
        r02.append(this.f15228c);
        r02.append(", y1=");
        r02.append(this.f15229d);
        r02.append(", x2=");
        r02.append(this.f15230e);
        r02.append(", y2=");
        return f5.f.t(r02, this.f15231f, ')');
    }
}
