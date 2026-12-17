package B3;

import com.google.protobuf.AbstractC0911k;
import m3.C1370e;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0911k f566a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f567b;

    /* renamed from: c, reason: collision with root package name */
    public final C1370e f568c;

    /* renamed from: d, reason: collision with root package name */
    public final C1370e f569d;

    /* renamed from: e, reason: collision with root package name */
    public final C1370e f570e;

    public O(AbstractC0911k r12, boolean r22, C1370e r32, C1370e r42, C1370e r52) {
        this.f566a = r12;
        this.f567b = r22;
        this.f568c = r32;
        this.f569d = r42;
        this.f570e = r52;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L8;
    L24:
        return false;
    L8:
        if (O.class != r42.getClass()) goto L24;
        O r43 = (O) r42;
        if (this.f567b == r43.f567b) goto L14;
        return false;
    L14:
        if (this.f566a.equals(r43.f566a) == true) goto L17;
        return false;
    L17:
        if (this.f568c.equals(r43.f568c) == true) goto L20;
        return false;
    L20:
        if (this.f569d.equals(r43.f569d) == true) goto L23;
        return false;
    L23:
        return this.f570e.equals(r43.f570e);
    }

    public final int hashCode() {
        int r02 = ((this.f566a.hashCode() * 31) + (this.f567b ? 1 : 0)) * 31;
        int r12 = (this.f568c.f13416a.hashCode() + r02) * 31;
        int r03 = (this.f569d.f13416a.hashCode() + r12) * 31;
        return this.f570e.f13416a.hashCode() + r03;
    }
}
