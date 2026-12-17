package H1;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f2771a;

    public e(String r22) {
        l.g(r22, "name");
        this.f2771a = r22;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof e) == false) goto L5;
        String r23 = ((e) r22).f2771a;
        return l.c(this.f2771a, r23);
    L5:
        return false;
    }

    public final int hashCode() {
        return this.f2771a.hashCode();
    }

    public final String toString() {
        return this.f2771a;
    }
}
