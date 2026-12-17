package S;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final r.z f6401a;

    public /* synthetic */ W(r.z r12) {
        this.f6401a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof W) == false) goto L10;
        r.z r33 = ((W) r32).f6401a;
        if (kotlin.jvm.internal.l.c(this.f6401a, r33) == false) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f6401a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f6401a + ')';
    }
}
