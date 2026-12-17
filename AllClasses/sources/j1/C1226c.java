package j1;

import S0.r;
import android.graphics.Insets;

/* renamed from: j1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1226c {

    /* renamed from: e, reason: collision with root package name */
    public static final C1226c f12667e = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f12668a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12669b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12670c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12671d;

    static {
        f12667e = new C1226c(0, 0, 0, 0);
    }

    public C1226c(int r12, int r22, int r32, int r42) {
        this.f12668a = r12;
        this.f12669b = r22;
        this.f12670c = r32;
        this.f12671d = r42;
    }

    public static C1226c a(C1226c r42, C1226c r52) {
        return b(Math.max(r42.f12668a, r52.f12668a), Math.max(r42.f12669b, r52.f12669b), Math.max(r42.f12670c, r52.f12670c), Math.max(r42.f12671d, r52.f12671d));
    }

    public static C1226c b(int r12, int r22, int r32, int r42) {
        if (r12 != 0) goto L9;
        if (r22 != 0) goto L9;
        if (r32 != 0) goto L9;
        if (r42 != 0) goto L9;
        return f12667e;
    L9:
        return new C1226c(r12, r22, r32, r42);
    }

    public static C1226c c(Insets r32) {
        return b(X5.a.a(r32), X5.a.k(r32), X5.a.u(r32), X5.a.w(r32));
    }

    public final Insets d() {
        int r02 = this.f12670c;
        int r12 = this.f12671d;
        return AbstractC1225b.a(this.f12668a, this.f12669b, r02, r12);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (C1226c.class != r52.getClass()) goto L23;
        C1226c r53 = (C1226c) r52;
        if (this.f12671d == r53.f12671d) goto L14;
        return false;
    L14:
        if (this.f12668a == r53.f12668a) goto L17;
        return false;
    L17:
        if (this.f12670c == r53.f12670c) goto L20;
        return false;
    L20:
        if (this.f12669b == r53.f12669b) goto L22;
        return false;
    L22:
        return true;
    }

    public final int hashCode() {
        return (((((this.f12668a * 31) + this.f12669b) * 31) + this.f12670c) * 31) + this.f12671d;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Insets{left=");
        r02.append(this.f12668a);
        r02.append(", top=");
        r02.append(this.f12669b);
        r02.append(", right=");
        r02.append(this.f12670c);
        r02.append(", bottom=");
        return r.t(r02, this.f12671d, '}');
    }
}
