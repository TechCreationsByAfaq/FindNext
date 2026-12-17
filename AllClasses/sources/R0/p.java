package R0;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final o f6255a;

    /* renamed from: b, reason: collision with root package name */
    public final k f6256b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6257c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6258d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f6259e;

    public p(o r12, k r22, int r32, int r42, Object r52) {
        this.f6255a = r12;
        this.f6256b = r22;
        this.f6257c = r32;
        this.f6258d = r42;
        this.f6259e = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof p) == true) goto L8;
        return false;
    L8:
        p r53 = (p) r52;
        o r12 = r53.f6255a;
        if (kotlin.jvm.internal.l.c(this.f6255a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f6256b, r53.f6256b) == true) goto L15;
        return false;
    L15:
        if (i.a(this.f6257c, r53.f6257c) == true) goto L18;
        return false;
    L18:
        if (j.a(this.f6258d, r53.f6258d) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f6259e, r53.f6259e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        o r12 = this.f6255a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = ((((((r13 * 31) + this.f6256b.f6251a) * 31) + this.f6257c) * 31) + this.f6258d) * 31;
        Object r22 = this.f6259e;
        if (r22 == null) goto L11;
        r02 = r22.hashCode();
    L11:
        return r14 + r02;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("TypefaceRequest(fontFamily=");
        r02.append(this.f6255a);
        r02.append(", fontWeight=");
        r02.append(this.f6256b);
        r02.append(", fontStyle=");
        int r22 = this.f6257c;
        if (i.a(r22, 0) == false) goto L6;
        String r12 = "Normal";
    L9:
        r02.append(r12);
        r02.append(", fontSynthesis=");
        r02.append(j.b(this.f6258d));
        r02.append(", resourceLoaderCacheKey=");
        r02.append(this.f6259e);
        r02.append(')');
        return r02.toString();
    L6:
        if (i.a(r22, 1) == false) goto L8;
        r12 = "Italic";
        goto L9
    L8:
        r12 = "Invalid";
        goto L9
    }
}
