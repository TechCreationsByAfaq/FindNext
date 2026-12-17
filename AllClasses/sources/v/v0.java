package v;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16094a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f16095b;

    public /* synthetic */ v0(w0 r12, int r22) {
        this.f16094a = r22;
        this.f16095b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f16094a) {
            case 0: goto L11;
            default: goto L4;
        };
    L4:
        w0 r02 = this.f16095b;
        if (r02.f16097a.f() >= r02.f16100d.f()) goto L7;
        boolean r03 = true;
    L9:
        return Boolean.valueOf(r03);
    L7:
        r03 = false;
        goto L9
    L11:
        if (this.f16095b.f16097a.f() <= 0) goto L13;
        boolean r04 = true;
    L15:
        return Boolean.valueOf(r04);
    L13:
        r04 = false;
        goto L15
    }
}
