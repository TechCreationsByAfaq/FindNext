package B;

/* loaded from: classes.dex */
public final class C extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f269a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f270b;

    public /* synthetic */ C(E r12, int r22) {
        this.f269a = r22;
        this.f270b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        switch(this.f269a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        int r53 = ((Number) r52).intValue();
        E r02 = this.f270b;
        C.A r12 = (C.A) r02.f274s.invoke();
        if (r53 >= 0) goto L7;
    L10:
        StringBuilder r54 = f5.f.u("Can't scroll to index ", r53, ", it is out of bounds [0, ");
        r54.append(r12.c());
        r54.append(')');
        throw new IllegalArgumentException(r54.toString().toString());
    L7:
        if (r53 >= r12.c()) goto L10;
        L5.F.x(r02.i0(), null, new D(r02, r53, null), 3);
        return Boolean.TRUE;
    L12:
        C.A r03 = (C.A) this.f270b.f274s.invoke();
        int r13 = r03.c();
        int r22 = 0;
    L13:
        if (r22 >= r13) goto L18;
        if (r03.d(r22).equals(r52) == true) goto L20;
        r22 = r22 + 1;
    L20:
        return Integer.valueOf(r22);
    L18:
        r22 = -1;
        goto L20
    }
}
