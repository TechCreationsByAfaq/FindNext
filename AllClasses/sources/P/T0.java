package P;

import L5.C0309n;

/* loaded from: classes.dex */
public final class T0 {

    /* renamed from: a, reason: collision with root package name */
    public final U0 f4959a;

    /* renamed from: b, reason: collision with root package name */
    public final C0309n f4960b;

    public T0(U0 r12, C0309n r22) {
        this.f4959a = r12;
        this.f4960b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (T0.class != r52.getClass()) goto L17;
        T0 r53 = (T0) r52;
        if (kotlin.jvm.internal.l.c(this.f4959a, r53.f4959a) == true) goto L14;
        return false;
    L14:
        if (this.f4960b.equals(r53.f4960b) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f4959a.hashCode() * 31;
        return this.f4960b.hashCode() + r02;
    }
}
