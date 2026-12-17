package z3;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final f f17139b = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f17140a;

    static {
        f17139b = new f(new HashSet());
    }

    public f(HashSet r12) {
        this.f17140a = r12;
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (f.class == r32.getClass()) goto L10;
        return false;
    L10:
        return this.f17140a.equals(((f) r32).f17140a);
    }

    public final int hashCode() {
        return this.f17140a.hashCode();
    }

    public final String toString() {
        return "FieldMask{mask=" + this.f17140a.toString() + "}";
    }
}
