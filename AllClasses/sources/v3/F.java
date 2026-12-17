package v3;

import java.util.ArrayList;
import m3.C1370e;
import y3.C1970i;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final u f16168a;

    /* renamed from: b, reason: collision with root package name */
    public final C1970i f16169b;

    /* renamed from: c, reason: collision with root package name */
    public final C1970i f16170c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f16171d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16172e;

    /* renamed from: f, reason: collision with root package name */
    public final C1370e f16173f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f16174h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f16175i;

    public F(u r12, C1970i r22, C1970i r32, ArrayList r42, boolean r52, C1370e r6, boolean r7, boolean r8, boolean r9) {
        this.f16168a = r12;
        this.f16169b = r22;
        this.f16170c = r32;
        this.f16171d = r42;
        this.f16172e = r52;
        this.f16173f = r6;
        this.g = r7;
        this.f16174h = r8;
        this.f16175i = r9;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof F) == true) goto L8;
        return false;
    L8:
        F r43 = (F) r42;
        boolean r02 = r43.f16172e;
        if (this.f16172e == r02) goto L12;
        return false;
    L12:
        if (this.g == r43.g) goto L15;
        return false;
    L15:
        if (this.f16174h == r43.f16174h) goto L18;
        return false;
    L18:
        if (this.f16168a.equals(r43.f16168a) == true) goto L21;
        return false;
    L21:
        if (this.f16173f.equals(r43.f16173f) == true) goto L24;
        return false;
    L24:
        if (this.f16169b.equals(r43.f16169b) == true) goto L27;
        return false;
    L27:
        if (this.f16170c.equals(r43.f16170c) == true) goto L30;
        return false;
    L30:
        if (this.f16175i == r43.f16175i) goto L33;
        return false;
    L33:
        return this.f16171d.equals(r43.f16171d);
    }

    public final int hashCode() {
        int r02 = this.f16168a.hashCode() * 31;
        int r12 = (this.f16169b.hashCode() + r02) * 31;
        int r03 = (this.f16170c.hashCode() + r12) * 31;
        int r13 = (this.f16171d.hashCode() + r03) * 31;
        return ((((((((this.f16173f.f13416a.hashCode() + r13) * 31) + (this.f16172e ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.f16174h ? 1 : 0)) * 31) + (this.f16175i ? 1 : 0);
    }

    public final String toString() {
        return "ViewSnapshot(" + this.f16168a + ", " + this.f16169b + ", " + this.f16170c + ", " + this.f16171d + ", isFromCache=" + this.f16172e + ", mutatedKeys=" + this.f16173f.f13416a.size() + ", didSyncStateChange=" + this.g + ", excludesMetadataChanges=" + this.f16174h + ", hasCachedResults=" + this.f16175i + ")";
    }
}
