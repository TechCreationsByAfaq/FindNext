package B0;

/* renamed from: B0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0060j implements E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f463a;

    /* renamed from: b, reason: collision with root package name */
    public final E f464b;

    /* renamed from: c, reason: collision with root package name */
    public final int f465c;

    /* renamed from: d, reason: collision with root package name */
    public final int f466d;

    public /* synthetic */ C0060j(E r12, int r22, int r32, int r42) {
        this.f463a = r42;
        this.f464b = r12;
        this.f465c = r22;
        this.f466d = r32;
    }

    @Override // B0.E
    public final int R(int r22) {
        switch(this.f463a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return this.f464b.R(r22);
    L7:
        return this.f464b.R(r22);
    L9:
        return this.f464b.R(r22);
    }

    @Override // B0.E
    public final int T(int r22) {
        switch(this.f463a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return this.f464b.T(r22);
    L7:
        return this.f464b.T(r22);
    L9:
        return this.f464b.T(r22);
    }

    @Override // B0.E
    public final int U(int r22) {
        switch(this.f463a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return this.f464b.U(r22);
    L7:
        return this.f464b.U(r22);
    L9:
        return this.f464b.U(r22);
    }

    @Override // B0.E
    public final O a(long r7) {
        switch(this.f463a) {
            case 0: goto L38;
            case 1: goto L21;
            default: goto L4;
        };
    L4:
        int r02 = this.f466d;
        int r22 = 32767;
        int r42 = this.f465c;
        E r52 = this.f464b;
        if (r02 != 1) goto L13;
        if (r42 != 2) goto L8;
        int r03 = r52.T(Y0.a.g(r7));
    L10:
        if (Y0.a.c(r7) == false) goto L55;
        r22 = Y0.a.g(r7);
    L55:
        return new C0061k(r03, r22, 2);
    L8:
        r03 = r52.R(Y0.a.g(r7));
        goto L10
    L13:
        if (r42 != 2) goto L15;
        int r04 = r52.c(Y0.a.h(r7));
    L17:
        if (Y0.a.d(r7) == false) goto L20;
        r22 = Y0.a.h(r7);
    L20:
        return new C0061k(r22, r04, 2);
    L15:
        r04 = r52.U(Y0.a.h(r7));
        goto L17
    L21:
        int r05 = this.f466d;
        int r23 = 32767;
        int r43 = this.f465c;
        E r53 = this.f464b;
        if (r05 != 1) goto L30;
        if (r43 != 2) goto L25;
        int r06 = r53.T(Y0.a.g(r7));
    L27:
        if (Y0.a.c(r7) == false) goto L56;
        r23 = Y0.a.g(r7);
    L56:
        return new C0061k(r06, r23, 1);
    L25:
        r06 = r53.R(Y0.a.g(r7));
        goto L27
    L30:
        if (r43 != 2) goto L32;
        int r07 = r53.c(Y0.a.h(r7));
    L34:
        if (Y0.a.d(r7) == false) goto L37;
        r23 = Y0.a.h(r7);
    L37:
        return new C0061k(r23, r07, 1);
    L32:
        r07 = r53.U(Y0.a.h(r7));
        goto L34
    L38:
        int r08 = this.f466d;
        int r24 = 32767;
        int r44 = this.f465c;
        E r54 = this.f464b;
        if (r08 != 1) goto L47;
        if (r44 != 2) goto L42;
        int r09 = r54.T(Y0.a.g(r7));
    L44:
        if (Y0.a.c(r7) == false) goto L57;
        r24 = Y0.a.g(r7);
    L57:
        return new C0061k(r09, r24, 0);
    L42:
        r09 = r54.R(Y0.a.g(r7));
        goto L44
    L47:
        if (r44 != 2) goto L49;
        int r010 = r54.c(Y0.a.h(r7));
    L51:
        if (Y0.a.d(r7) == false) goto L54;
        r24 = Y0.a.h(r7);
    L54:
        return new C0061k(r24, r010, 0);
    L49:
        r010 = r54.U(Y0.a.h(r7));
        goto L51
    }

    @Override // B0.E
    public final int c(int r22) {
        switch(this.f463a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return this.f464b.c(r22);
    L7:
        return this.f464b.c(r22);
    L9:
        return this.f464b.c(r22);
    }

    @Override // B0.E
    public final Object j() {
        switch(this.f463a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return this.f464b.j();
    L7:
        return this.f464b.j();
    L9:
        return this.f464b.j();
    }
}
