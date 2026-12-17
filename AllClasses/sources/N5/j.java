package N5;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final i f4334b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f4335a;

    static {
        f4334b = new i();
    }

    public /* synthetic */ j(Object r12) {
        this.f4335a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof j) == false) goto L10;
        Object r33 = ((j) r32).f4335a;
        if (kotlin.jvm.internal.l.c(this.f4335a, r33) == false) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        Object r02 = this.f4335a;
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.hashCode();
    }

    public final String toString() {
        Object r02 = this.f4335a;
        if ((r02 instanceof h) == false) goto L6;
        return ((h) r02).toString();
    L6:
        return "Value(" + r02 + ')';
    }
}
