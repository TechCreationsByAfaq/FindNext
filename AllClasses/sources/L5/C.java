package L5;

import A.AbstractC0028w;
import s5.AbstractC1687a;

/* loaded from: classes.dex */
public final class C extends AbstractC1687a {

    /* renamed from: b, reason: collision with root package name */
    public static final A f3531b = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f3532a;

    static {
        f3531b = new A();
    }

    public C(String r22) {
        super(f3531b);
        this.f3532a = r22;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C) == true) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(this.f3532a, ((C) r42).f3532a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f3532a.hashCode();
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("CoroutineName("), this.f3532a, ')');
    }
}
