package z3;

import y3.C1972k;
import y3.C1975n;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public static final m f17155c = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1975n f17156a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f17157b;

    static {
        f17155c = new m(null, null);
    }

    public m(C1975n r42, Boolean r52) {
        if (r42 == null) goto L7;
        if (r52 == null) goto L7;
        boolean r12 = false;
    L8:
        D5.b.B(r12, "Precondition can specify \"exists\" or \"updateTime\" but not both", new Object[0]);
        this.f17156a = r42;
        this.f17157b = r52;
        return;
    L7:
        r12 = true;
        goto L8
    }

    public final boolean a(C1972k r52) {
        C1975n r22 = this.f17156a;
        if (r22 != null) goto L5;
        Boolean r32 = this.f17157b;
        if (r32 != null) goto L13;
        if (r22 != null) goto L19;
        if (r32 != null) goto L19;
        boolean r53 = true;
    L20:
        D5.b.B(r53, "Precondition should be empty", new Object[0]);
        return true;
    L19:
        r53 = false;
        goto L20
    L13:
        if (r32.booleanValue() == r52.d()) goto L15;
        return false;
    L15:
        return true;
    L5:
        if (r52.d() == true) goto L7;
        return false;
    L7:
        if (r52.f17079c.equals(r22) == true) goto L9;
        return false;
    L9:
        return true;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L24:
        return false;
    L8:
        if (m.class != r52.getClass()) goto L24;
        m r53 = (m) r52;
        C1975n r22 = r53.f17156a;
        C1975n r32 = this.f17156a;
        if (r32 != null) goto L13;
        if (r22 == null) goto L17;
    L16:
        return false;
    L17:
        Boolean r54 = r53.f17157b;
        Boolean r23 = this.f17157b;
        if (r23 != null) goto L25;
        if (r54 != null) goto L23;
        return true;
    L23:
        return false;
    L25:
        return r23.equals(r54);
    L13:
        if (r32.equals(r22) == true) goto L17;
        goto L17
    }

    public final int hashCode() {
        int r02 = 0;
        C1975n r12 = this.f17156a;
        if (r12 == null) goto L5;
        int r13 = r12.f17089a.hashCode();
    L6:
        int r14 = r13 * 31;
        Boolean r22 = this.f17157b;
        if (r22 == null) goto L10;
        r02 = r22.hashCode();
    L10:
        return r14 + r02;
    L5:
        r13 = 0;
        goto L6
    }

    public final String toString() {
        Boolean r02 = this.f17157b;
        C1975n r12 = this.f17156a;
        if (r12 != null) goto L8;
        if (r02 != null) goto L8;
        return "Precondition{<none>}";
    L8:
        if (r12 != null) goto L10;
        if (r02 != null) goto L13;
        D5.b.r("Invalid Precondition", new Object[0]);
        throw null;
    L13:
        return "Precondition{exists=" + r02 + "}";
    L10:
        return "Precondition{updateTime=" + r12 + "}";
    }
}
