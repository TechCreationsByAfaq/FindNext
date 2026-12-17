package z3;

import T3.t0;
import c3.C0803o;
import com.google.protobuf.J;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class c implements p {

    /* renamed from: a, reason: collision with root package name */
    public final List f17136a;

    public c(J r12) {
        this.f17136a = Collections.unmodifiableList(r12);
    }

    @Override // z3.p
    public final t0 a(t0 r12) {
        return null;
    }

    @Override // z3.p
    public final t0 b(t0 r12, t0 r22) {
        return d(r12);
    }

    @Override // z3.p
    public final t0 c(t0 r12, C0803o r22) {
        return d(r12);
    }

    public abstract t0 d(t0 r12);

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (getClass() == r32.getClass()) goto L10;
        return false;
    L10:
        return this.f17136a.equals(((c) r32).f17136a);
    }

    public final int hashCode() {
        int r02 = getClass().hashCode() * 31;
        return this.f17136a.hashCode() + r02;
    }
}
