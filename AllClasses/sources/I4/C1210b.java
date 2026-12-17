package i4;

/* renamed from: i4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1210b {

    /* renamed from: a, reason: collision with root package name */
    public final C1209a f12618a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f12619b;

    public C1210b(C1209a r42, int[] r52) {
        if (r52.length == 0) goto L18;
        this.f12618a = r42;
        int r43 = r52.length;
        int r02 = 1;
        if (r43 > 1) goto L7;
    L15:
        this.f12619b = r52;
        return;
    L7:
        if (r52[0] != 0) goto L15;
    L8:
        if (r02 >= r43) goto L12;
        if (r52[r02] != 0) goto L12;
        r02 = r02 + 1;
    L12:
        if (r02 != r43) goto L14;
        this.f12619b = new int[]{0};
        return;
    L14:
        int r44 = r43 - r02;
        int[] r22 = new int[r44];
        this.f12619b = r22;
        System.arraycopy(r52, r02, r22, 0, r44);
        return;
    L18:
        throw new IllegalArgumentException();
    }

    public final C1210b a(C1210b r9) {
        C1209a r02 = r9.f12618a;
        C1209a r12 = this.f12618a;
        if (r12.equals(r02) == false) goto L21;
        if (c() == false) goto L8;
        return r9;
    L8:
        if (r9.c() == false) goto L10;
        return this;
    L10:
        int[] r03 = this.f12619b;
        int r22 = r03.length;
        int[] r92 = r9.f12619b;
        if (r22 > r92.length) goto L14;
        r03 = r92;
        r92 = r03;
    L14:
        int[] r23 = new int[r03.length];
        int r32 = r03.length - r92.length;
        System.arraycopy(r03, 0, r23, 0, r32);
        int r42 = r32;
    L16:
        if (r42 >= r03.length) goto L19;
        r23[r42] = r92[r42 - r32] ^ r03[r42];
        r42 = r42 + 1;
        goto L16
    L19:
        return new C1210b(r12, r23);
    L21:
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    public final int b() {
        return this.f12619b.length - 1;
    }

    public final boolean c() {
        if (this.f12619b[0] != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String toString() {
        if (c() == false) goto L6;
        return "0";
    L6:
        StringBuilder r02 = new StringBuilder(b() * 8);
        int r12 = b();
    L7:
        if (r12 < 0) goto L37;
        int[] r22 = this.f12619b;
        int r23 = r22[(r22.length - 1) - r12];
        if (r23 == 0) goto L35;
        if (r23 >= 0) goto L17;
        if (r12 != b()) goto L14;
        r02.append("-");
    L15:
        r23 = -r23;
    L19:
        if (r12 == 0) goto L21;
        if (r23 != 1) goto L21;
    L29:
        if (r12 == 0) goto L35;
        if (r12 != 1) goto L32;
        r02.append('x');
        goto L35
    L32:
        r02.append("x^");
        r02.append(r12);
    L21:
        C1209a r32 = this.f12618a;
        if (r23 == 0) goto L33;
        int r24 = r32.f12613b[r23];
        if (r24 != 0) goto L26;
        r02.append('1');
        goto L29
    L26:
        if (r24 != 1) goto L28;
        r02.append('a');
        goto L29
    L28:
        r02.append("a^");
        r02.append(r24);
        goto L29
    L33:
        r32.getClass();
        throw new IllegalArgumentException();
    L14:
        r02.append(" - ");
        goto L15
    L17:
        if (r02.length() <= 0) goto L19;
        r02.append(" + ");
    L35:
        r12 = r12 - 1;
        goto L7
    L37:
        return r02.toString();
    }
}
