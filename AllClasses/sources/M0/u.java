package M0;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: b, reason: collision with root package name */
    public static final u f3789b = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3790a;

    static {
        f3789b = new u(false);
    }

    public u() {
        this.f3790a = false;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof u) == true) goto L8;
        return false;
    L8:
        boolean r43 = ((u) r42).f3790a;
        if (this.f3790a == r43) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        if (this.f3790a == false) goto L5;
        int r02 = 1231;
    L7:
        return r02 * 31;
    L5:
        r02 = 1237;
        goto L7
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f3790a + ", emojiSupportMatch=EmojiSupportMatch.Default)";
    }

    public u(boolean r12) {
        this.f3790a = r12;
    }
}
