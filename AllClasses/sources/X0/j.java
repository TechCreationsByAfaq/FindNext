package X0;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final j f7273b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final j f7274c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final j f7275d = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f7276a;

    static {
        f7273b = new j(0);
        f7274c = new j(1);
        f7275d = new j(2);
    }

    public j(int r12) {
        this.f7276a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof j) == true) goto L8;
        return false;
    L8:
        int r43 = ((j) r42).f7276a;
        if (this.f7276a == r43) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f7276a;
    }

    public final String toString() {
        int r02 = this.f7276a;
        if (r02 != 0) goto L6;
        return "TextDecoration.None";
    L6:
        ArrayList r12 = new ArrayList();
        if ((r02 & 1) == 0) goto L10;
        r12.add("Underline");
    L10:
        if ((r02 & 2) == 0) goto L13;
        r12.add("LineThrough");
    L13:
        if (r12.size() != 1) goto L17;
        return "TextDecoration." + ((String) r12.get(0));
    L17:
        return "TextDecoration[" + v0.c.G(", ", r12) + ']';
    }
}
