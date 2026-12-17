package A;

/* renamed from: A.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0010d0 implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final r0 f113a;

    public C0010d0(r0 r12) {
        this.f113a = r12;
    }

    @Override // A.v0
    public final int a(Y0.b r22) {
        if ((AbstractC0005b.g & 16) != 0) goto L7;
        return 0;
    L7:
        return this.f113a.a(r22);
    }

    @Override // A.v0
    public final int b(Y0.b r32, Y0.k r42) {
        if (r42 != Y0.k.f7360a) goto L5;
        int r02 = 8;
    L7:
        if ((r02 & AbstractC0005b.g) != 0) goto L11;
        return 0;
    L11:
        return this.f113a.b(r32, r42);
    L5:
        r02 = 2;
        goto L7
    }

    @Override // A.v0
    public final int c(Y0.b r32, Y0.k r42) {
        if (r42 != Y0.k.f7360a) goto L5;
        int r02 = 4;
    L7:
        if ((r02 & AbstractC0005b.g) != 0) goto L11;
        return 0;
    L11:
        return this.f113a.c(r32, r42);
    L5:
        r02 = 1;
        goto L7
    }

    @Override // A.v0
    public final int d(Y0.b r22) {
        if ((AbstractC0005b.g & 32) != 0) goto L7;
        return 0;
    L7:
        return this.f113a.d(r22);
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L6;
        return true;
    L6:
        if ((r32 instanceof C0010d0) == true) goto L8;
        return false;
    L8:
        r0 r33 = ((C0010d0) r32).f113a;
        return kotlin.jvm.internal.l.c(this.f113a, r33);
    }

    public final int hashCode() {
        return (this.f113a.hashCode() * 31) + AbstractC0005b.g;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("(");
        r02.append(this.f113a);
        r02.append(" only ");
        StringBuilder r12 = new StringBuilder("WindowInsetsSides(");
        StringBuilder r22 = new StringBuilder();
        int r32 = AbstractC0005b.g;
        int r42 = AbstractC0005b.f103c;
        if ((r32 & r42) != r42) goto L5;
        AbstractC0005b.m(r22, "Start");
    L5:
        int r43 = AbstractC0005b.f105e;
        if ((r32 & r43) != r43) goto L9;
        AbstractC0005b.m(r22, "Left");
    L9:
        if ((r32 & 16) != 16) goto L11;
        AbstractC0005b.m(r22, "Top");
    L11:
        int r44 = AbstractC0005b.f104d;
        if ((r32 & r44) != r44) goto L14;
        AbstractC0005b.m(r22, "End");
    L14:
        int r45 = AbstractC0005b.f106f;
        if ((r32 & r45) != r45) goto L18;
        AbstractC0005b.m(r22, "Right");
    L18:
        if ((r32 & 32) != 32) goto L20;
        AbstractC0005b.m(r22, "Bottom");
    L20:
        String r23 = r22.toString();
        kotlin.jvm.internal.l.f(r23, "StringBuilder().apply(builderAction).toString()");
        r12.append(r23);
        r12.append(')');
        r02.append(r12.toString());
        r02.append(')');
        return r02.toString();
    }
}
