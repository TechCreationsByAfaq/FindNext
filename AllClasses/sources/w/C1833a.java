package w;

import l0.C1292u;

/* renamed from: w.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1833a {

    /* renamed from: a, reason: collision with root package name */
    public final long f16277a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16278b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16279c;

    /* renamed from: d, reason: collision with root package name */
    public final long f16280d;

    /* renamed from: e, reason: collision with root package name */
    public final long f16281e;

    public C1833a(long r12, long r32, long r52, long r7, long r9) {
        this.f16277a = r12;
        this.f16278b = r32;
        this.f16279c = r52;
        this.f16280d = r7;
        this.f16281e = r9;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L26:
        return false;
    L8:
        if ((r7 instanceof C1833a) == false) goto L26;
        C1833a r72 = (C1833a) r7;
        long r22 = r72.f16277a;
        if (C1292u.c(this.f16277a, r22) == true) goto L14;
        return false;
    L14:
        if (C1292u.c(this.f16278b, r72.f16278b) == true) goto L17;
        return false;
    L17:
        if (C1292u.c(this.f16279c, r72.f16279c) == true) goto L20;
        return false;
    L20:
        if (C1292u.c(this.f16280d, r72.f16280d) == true) goto L23;
        return false;
    L23:
        if (C1292u.c(this.f16281e, r72.f16281e) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.p(f5.f.p(f5.f.p(C1292u.i(this.f16277a) * 31, this.f16278b, 31), this.f16279c, 31), this.f16280d, 31);
        return C1292u.i(this.f16281e) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ContextMenuColors(backgroundColor=");
        f5.f.y(this.f16277a, r02, ", textColor=");
        f5.f.y(this.f16278b, r02, ", iconColor=");
        f5.f.y(this.f16279c, r02, ", disabledTextColor=");
        f5.f.y(this.f16280d, r02, ", disabledIconColor=");
        r02.append(C1292u.j(this.f16281e));
        r02.append(')');
        return r02.toString();
    }
}
