package P;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public final T0 f4941a;

    /* renamed from: b, reason: collision with root package name */
    public final a0.a f4942b;

    public Q(T0 r12, a0.a r22) {
        this.f4941a = r12;
        this.f4942b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof Q) == true) goto L8;
        return false;
    L8:
        Q r53 = (Q) r52;
        T0 r12 = r53.f4941a;
        if (kotlin.jvm.internal.l.c(this.f4941a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f4942b.equals(r53.f4942b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        T0 r02 = this.f4941a;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r12 = this.f4942b.hashCode();
        return r12 + (r03 * 31);
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f4941a + ", transition=" + this.f4942b + ')';
    }
}
