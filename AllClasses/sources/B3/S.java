package B3;

import java.util.List;
import y3.C1969h;
import y3.C1972k;

/* loaded from: classes.dex */
public final class S extends T3.A {

    /* renamed from: h, reason: collision with root package name */
    public final List f578h;

    /* renamed from: i, reason: collision with root package name */
    public final com.google.protobuf.I f579i;
    public final C1969h j;

    /* renamed from: k, reason: collision with root package name */
    public final C1972k f580k;

    public S(List r12, com.google.protobuf.I r22, C1969h r32, C1972k r42) {
        this.f578h = r12;
        this.f579i = r22;
        this.j = r32;
        this.f580k = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if (S.class != r52.getClass()) goto L26;
        S r53 = (S) r52;
        if (this.f578h.equals(r53.f578h) == true) goto L13;
        return false;
    L13:
        com.google.protobuf.I r22 = r53.f579i;
        if (((com.google.protobuf.G) this.f579i).equals(r22) == true) goto L17;
        return false;
    L17:
        if (this.j.equals(r53.j) == true) goto L19;
        return false;
    L19:
        C1972k r54 = r53.f580k;
        C1972k r23 = this.f580k;
        if (r23 != null) goto L27;
        if (r54 != null) goto L25;
        return true;
    L25:
        return false;
    L27:
        return r23.equals(r54);
    }

    public final int hashCode() {
        int r02 = this.f578h.hashCode() * 31;
        int r12 = (((com.google.protobuf.G) this.f579i).hashCode() + r02) * 31;
        int r03 = (this.j.f17072a.hashCode() + r12) * 31;
        C1972k r13 = this.f580k;
        if (r13 == null) goto L5;
        int r14 = r13.hashCode();
    L7:
        return r03 + r14;
    L5:
        r14 = 0;
        goto L7
    }

    public final String toString() {
        return "DocumentChange{updatedTargetIds=" + this.f578h + ", removedTargetIds=" + this.f579i + ", key=" + this.j + ", newDocument=" + this.f580k + '}';
    }
}
