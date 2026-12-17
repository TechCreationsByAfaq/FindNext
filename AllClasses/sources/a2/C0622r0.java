package a2;

import A.AbstractC0028w;

/* renamed from: a2.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0622r0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f8532a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8533b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8534c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8535d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8536e;

    public C0622r0(String r12, String r22, String r32, String r42, String r52) {
        this.f8532a = r12;
        this.f8533b = r22;
        this.f8534c = r32;
        this.f8535d = r42;
        this.f8536e = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0622r0) == true) goto L8;
        return false;
    L8:
        C0622r0 r53 = (C0622r0) r52;
        String r12 = r53.f8532a;
        if (kotlin.jvm.internal.l.c(this.f8532a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f8533b, r53.f8533b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f8534c, r53.f8534c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f8535d, r53.f8535d) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f8536e, r53.f8536e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(AbstractC0028w.m(AbstractC0028w.m(this.f8532a.hashCode() * 31, 31, this.f8533b), 31, this.f8534c), 31, this.f8535d);
        return this.f8536e.hashCode() + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Language(code=");
        r02.append(this.f8532a);
        r02.append(", name=");
        r02.append(this.f8533b);
        r02.append(", nativeName=");
        r02.append(this.f8534c);
        r02.append(", title=");
        r02.append(this.f8535d);
        r02.append(", continueLabel=");
        return S0.r.u(r02, this.f8536e, ")");
    }
}
