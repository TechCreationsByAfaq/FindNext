package o5;

import java.io.Serializable;

/* renamed from: o5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1510j implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f14129a;

    public /* synthetic */ C1510j(Object r12) {
        this.f14129a = r12;
    }

    public static final Throwable a(Object r12) {
        if ((r12 instanceof C1509i) == true) goto L7;
        return null;
    L7:
        return ((C1509i) r12).f14128a;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1510j) == false) goto L10;
        Object r33 = ((C1510j) r32).f14129a;
        if (kotlin.jvm.internal.l.c(this.f14129a, r33) == false) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        Object r02 = this.f14129a;
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.hashCode();
    }

    public final String toString() {
        Object r02 = this.f14129a;
        if ((r02 instanceof C1509i) == false) goto L6;
        return ((C1509i) r02).toString();
    L6:
        return "Success(" + r02 + ')';
    }
}
