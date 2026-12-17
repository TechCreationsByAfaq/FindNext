package C4;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f1010a;

    /* renamed from: b, reason: collision with root package name */
    public final l f1011b;

    public r(String r12, l r22) {
        this.f1010a = r12;
        this.f1011b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L14:
        return false;
    L8:
        if (getClass().equals(r52.getClass()) == false) goto L14;
        if (kotlin.jvm.internal.l.c(((r) r52).f1010a, this.f1010a) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public final int hashCode() {
        return this.f1010a.hashCode() + 31;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("pluginId = ");
        r02.append(this.f1010a);
        r02.append(", pluginInstance = ");
        l r12 = this.f1011b;
        if (r12 == null) goto L5;
        Class<?> r13 = r12.getClass();
    L6:
        r02.append(r13);
        return r02.toString();
    L5:
        r13 = null;
        goto L6
    }
}
