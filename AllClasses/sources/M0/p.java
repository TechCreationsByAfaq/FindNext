package M0;

import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final C0322a f3770a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3771b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3772c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3773d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3774e;

    /* renamed from: f, reason: collision with root package name */
    public final float f3775f;
    public final float g;

    public p(C0322a r12, int r22, int r32, int r42, int r52, float r6, float r7) {
        this.f3770a = r12;
        this.f3771b = r22;
        this.f3772c = r32;
        this.f3773d = r42;
        this.f3774e = r52;
        this.f3775f = r6;
        this.g = r7;
    }

    public final long a(long r42, boolean r6) {
        if (r6 == false) goto L6;
        long r02 = I.f3712b;
        if (I.a(r42, r02) == false) goto L6;
        return r02;
    L6:
        int r62 = I.f3713c;
        int r63 = (int) (r42 >> 32);
        int r03 = this.f3771b;
        return I2.b.p(r63 + r03, ((int) (r42 & 4294967295L)) + r03);
    }

    public final int b(int r32) {
        int r02 = this.f3772c;
        int r12 = this.f3771b;
        return AbstractC0984a.w(r32, r12, r02) - r12;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof p) == true) goto L8;
        return false;
    L8:
        p r53 = (p) r52;
        C0322a r12 = r53.f3770a;
        if (this.f3770a.equals(r12) == true) goto L12;
        return false;
    L12:
        if (this.f3771b == r53.f3771b) goto L15;
        return false;
    L15:
        if (this.f3772c == r53.f3772c) goto L18;
        return false;
    L18:
        if (this.f3773d == r53.f3773d) goto L21;
        return false;
    L21:
        if (this.f3774e == r53.f3774e) goto L24;
        return false;
    L24:
        if (Float.compare(this.f3775f, r53.f3775f) == 0) goto L27;
        return false;
    L27:
        if (Float.compare(this.g, r53.g) == 0) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r02 = ((((((((this.f3770a.hashCode() * 31) + this.f3771b) * 31) + this.f3772c) * 31) + this.f3773d) * 31) + this.f3774e) * 31;
        int r03 = f5.f.o(this.f3775f, r02, 31);
        return Float.floatToIntBits(this.g) + r03;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ParagraphInfo(paragraph=");
        r02.append(this.f3770a);
        r02.append(", startIndex=");
        r02.append(this.f3771b);
        r02.append(", endIndex=");
        r02.append(this.f3772c);
        r02.append(", startLineIndex=");
        r02.append(this.f3773d);
        r02.append(", endLineIndex=");
        r02.append(this.f3774e);
        r02.append(", top=");
        r02.append(this.f3775f);
        r02.append(", bottom=");
        return f5.f.t(r02, this.g, ')');
    }
}
