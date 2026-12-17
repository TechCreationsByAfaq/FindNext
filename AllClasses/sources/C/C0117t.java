package C;

/* renamed from: C.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0117t extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0102d f865b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q5.c f866c;

    public /* synthetic */ C0117t(C0102d r12, Q5.c r22, int r32) {
        this.f864a = r32;
        this.f865b = r12;
        this.f866c = r22;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f864a) {
            case 0: goto L22;
            case 1: goto L16;
            case 2: goto L10;
            default: goto L4;
        };
    L4:
        Q5.c r02 = this.f866c;
        C0102d r12 = this.f865b;
        if (r12.c() == false) goto L7;
        L5.F.x(r02, null, new w(r12, null), 3);
        boolean r03 = true;
    L9:
        return Boolean.valueOf(r03);
    L7:
        r03 = false;
        goto L9
    L10:
        Q5.c r04 = this.f866c;
        C0102d r13 = this.f865b;
        if (r13.a() == false) goto L13;
        L5.F.x(r04, null, new v(r13, null), 3);
        boolean r05 = true;
    L15:
        return Boolean.valueOf(r05);
    L13:
        r05 = false;
        goto L15
    L16:
        Q5.c r06 = this.f866c;
        C0102d r14 = this.f865b;
        if (r14.c() == false) goto L19;
        L5.F.x(r06, null, new w(r14, null), 3);
        boolean r07 = true;
    L21:
        return Boolean.valueOf(r07);
    L19:
        r07 = false;
        goto L21
    L22:
        Q5.c r08 = this.f866c;
        C0102d r15 = this.f865b;
        if (r15.a() == false) goto L25;
        L5.F.x(r08, null, new v(r15, null), 3);
        boolean r09 = true;
    L27:
        return Boolean.valueOf(r09);
    L25:
        r09 = false;
        goto L27
    }
}
