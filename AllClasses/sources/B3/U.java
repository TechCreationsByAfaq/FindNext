package B3;

import c5.j0;
import com.google.protobuf.AbstractC0911k;

/* loaded from: classes.dex */
public final class U extends T3.A {

    /* renamed from: h, reason: collision with root package name */
    public final V f583h;

    /* renamed from: i, reason: collision with root package name */
    public final com.google.protobuf.I f584i;
    public final AbstractC0911k j;

    /* renamed from: k, reason: collision with root package name */
    public final j0 f585k;

    public U(V r42, com.google.protobuf.I r52, AbstractC0911k r6, j0 r7) {
        if (r7 != null) goto L5;
    L8:
        boolean r12 = true;
    L9:
        D5.b.B(r12, "Got cause for a target change that was not a removal", new Object[0]);
        this.f583h = r42;
        this.f584i = r52;
        this.j = r6;
        if (r7 != null) goto L12;
    L14:
        this.f585k = null;
        return;
    L12:
        if (r7.e() == true) goto L14;
        this.f585k = r7;
        return;
    L5:
        if (r42 == V.f588c) goto L8;
        r12 = false;
        goto L9
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L31:
        return false;
    L8:
        if (U.class != r52.getClass()) goto L31;
        U r53 = (U) r52;
        if (this.f583h == r53.f583h) goto L13;
        return false;
    L13:
        com.google.protobuf.I r22 = r53.f584i;
        if (((com.google.protobuf.G) this.f584i).equals(r22) == true) goto L17;
        return false;
    L17:
        if (this.j.equals(r53.j) == true) goto L19;
        return false;
    L19:
        j0 r54 = r53.f585k;
        j0 r23 = this.f585k;
        if (r23 == null) goto L27;
        if (r54 == null) goto L26;
        if (r23.f9995a.equals(r54.f9995a) == false) goto L26;
        return true;
    L26:
        return false;
    L27:
        if (r54 != null) goto L30;
        return true;
    L30:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f583h.hashCode() * 31;
        int r12 = (((com.google.protobuf.G) this.f584i).hashCode() + r02) * 31;
        int r03 = (this.j.hashCode() + r12) * 31;
        j0 r13 = this.f585k;
        if (r13 == null) goto L5;
        int r14 = r13.f9995a.hashCode();
    L7:
        return r03 + r14;
    L5:
        r14 = 0;
        goto L7
    }

    public final String toString() {
        return "WatchTargetChange{changeType=" + this.f583h + ", targetIds=" + this.f584i + '}';
    }
}
