package M0;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final B f3708a;

    /* renamed from: b, reason: collision with root package name */
    public final B f3709b;

    /* renamed from: c, reason: collision with root package name */
    public final B f3710c;

    /* renamed from: d, reason: collision with root package name */
    public final B f3711d;

    public H(B r12, B r22, B r32, B r42) {
        this.f3708a = r12;
        this.f3709b = r22;
        this.f3710c = r32;
        this.f3711d = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if ((r52 instanceof H) == false) goto L23;
        H r53 = (H) r52;
        B r22 = r53.f3708a;
        if (kotlin.jvm.internal.l.c(this.f3708a, r22) == true) goto L14;
        return false;
    L14:
        if (kotlin.jvm.internal.l.c(this.f3709b, r53.f3709b) == true) goto L17;
        return false;
    L17:
        if (kotlin.jvm.internal.l.c(this.f3710c, r53.f3710c) == true) goto L20;
        return false;
    L20:
        if (kotlin.jvm.internal.l.c(this.f3711d, r53.f3711d) == true) goto L22;
        return false;
    L22:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        B r12 = this.f3708a;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L6:
        int r14 = r13 * 31;
        B r22 = this.f3709b;
        if (r22 == null) goto L9;
        int r23 = r22.hashCode();
    L10:
        int r15 = (r14 + r23) * 31;
        B r24 = this.f3710c;
        if (r24 == null) goto L13;
        int r25 = r24.hashCode();
    L14:
        int r16 = (r15 + r25) * 31;
        B r26 = this.f3711d;
        if (r26 == null) goto L18;
        r02 = r26.hashCode();
    L18:
        return r16 + r02;
    L13:
        r25 = 0;
        goto L14
    L9:
        r23 = 0;
        goto L10
    L5:
        r13 = 0;
        goto L6
    }
}
