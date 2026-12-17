package X0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final int f7261b = 66305;

    /* renamed from: a, reason: collision with root package name */
    public final int f7262a;

    public /* synthetic */ e(int r12) {
        this.f7262a = r12;
    }

    public static String a(int r8) {
        StringBuilder r02 = new StringBuilder("LineBreak(strategy=");
        int r12 = r8 & 255;
        String r52 = "Invalid";
        if (D5.b.p(r12, 1) == false) goto L6;
        String r13 = "Strategy.Simple";
    L15:
        r02.append(r13);
        r02.append(", strictness=");
        int r14 = (r8 >> 8) & 255;
        if (I2.b.B(r14, 1) == false) goto L19;
        String r15 = "Strictness.None";
    L31:
        r02.append(r15);
        r02.append(", wordBreak=");
        int r82 = (r8 >> 16) & 255;
        if (r82 != 1) goto L34;
        r52 = "WordBreak.None";
    L38:
        r02.append(r52);
        r02.append(')');
        return r02.toString();
    L34:
        if (r82 != 2) goto L36;
        r52 = "WordBreak.Phrase";
        goto L38
    L36:
        if (r82 != 0) goto L38;
        r52 = "WordBreak.Unspecified";
        goto L38
    L19:
        if (I2.b.B(r14, 2) == false) goto L22;
        r15 = "Strictness.Loose";
        goto L31
    L22:
        if (I2.b.B(r14, 3) == false) goto L25;
        r15 = "Strictness.Normal";
        goto L31
    L25:
        if (I2.b.B(r14, 4) == false) goto L28;
        r15 = "Strictness.Strict";
        goto L31
    L28:
        if (I2.b.B(r14, 0) == false) goto L30;
        r15 = "Strictness.Unspecified";
        goto L31
    L30:
        r15 = "Invalid";
        goto L31
    L6:
        if (D5.b.p(r12, 2) == false) goto L9;
        r13 = "Strategy.HighQuality";
        goto L15
    L9:
        if (D5.b.p(r12, 3) == false) goto L12;
        r13 = "Strategy.Balanced";
        goto L15
    L12:
        if (D5.b.p(r12, 0) == false) goto L14;
        r13 = "Strategy.Unspecified";
        goto L15
    L14:
        r13 = "Invalid";
        goto L15
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof e) == false) goto L10;
        int r33 = ((e) r32).f7262a;
        if (this.f7262a != r33) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f7262a;
    }

    public final String toString() {
        return a(this.f7262a);
    }
}
