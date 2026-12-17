package E0;

/* renamed from: E0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0181e extends AbstractC0172b {

    /* renamed from: c, reason: collision with root package name */
    public static C0181e f2034c;

    @Override // E0.AbstractC0172b
    public final int[] e(int r52) {
        int r02 = i().length();
        if (r02 > 0) goto L5;
        return null;
    L5:
        if (r52 < r02) goto L7;
        return null;
    L7:
        if (r52 >= 0) goto L9;
        r52 = 0;
    L9:
        if (r52 >= r02) goto L15;
        if (i().charAt(r52) != '\n') goto L15;
        if (n(r52) == true) goto L15;
        r52 = r52 + 1;
    L15:
        if (r52 < r02) goto L17;
        return null;
    L17:
        int r12 = r52 + 1;
    L18:
        if (r12 >= r02) goto L23;
        if (m(r12) == true) goto L23;
        r12 = r12 + 1;
    L23:
        return h(r52, r12);
    }

    @Override // E0.AbstractC0172b
    public final int[] k(int r42) {
        int r02 = i().length();
        if (r02 > 0) goto L5;
        return null;
    L5:
        if (r42 > 0) goto L7;
        return null;
    L7:
        if (r42 <= r02) goto L9;
        r42 = r02;
    L9:
        if (r42 <= 0) goto L15;
        if (i().charAt(r42 - 1) != '\n') goto L15;
        if (m(r42) == true) goto L15;
        r42 = r42 - 1;
    L15:
        if (r42 > 0) goto L17;
        return null;
    L17:
        int r03 = r42 - 1;
    L18:
        if (r03 <= 0) goto L23;
        if (n(r03) == true) goto L23;
        r03 = r03 - 1;
    L23:
        return h(r03, r42);
    }

    public final boolean m(int r32) {
        if (r32 > 0) goto L4;
    L10:
        return false;
    L4:
        if (i().charAt(r32 - 1) == '\n') goto L10;
        if (r32 != i().length()) goto L8;
    L9:
        return true;
    L8:
        if (i().charAt(r32) != '\n') goto L10;
        goto L9
    }

    public final boolean n(int r42) {
        if (i().charAt(r42) != '\n') goto L5;
    L9:
        return false;
    L5:
        if (r42 != 0) goto L7;
        return true;
    L7:
        if (i().charAt(r42 - 1) != '\n') goto L9;
        return true;
    }
}
