package K;

import l0.C1292u;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final long f3233a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3234b;

    public W(long r12, long r32) {
        this.f3233a = r12;
        this.f3234b = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof W) == true) goto L8;
        return false;
    L8:
        W r82 = (W) r8;
        long r32 = r82.f3233a;
        if (C1292u.c(this.f3233a, r32) == true) goto L12;
        return false;
    L12:
        if (C1292u.c(this.f3234b, r82.f3234b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = C1292u.i(this.f3233a) * 31;
        return C1292u.i(this.f3234b) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("SelectionColors(selectionHandleColor=");
        f5.f.y(this.f3233a, r02, ", selectionBackgroundColor=");
        r02.append(C1292u.j(this.f3234b));
        r02.append(')');
        return r02.toString();
    }
}
