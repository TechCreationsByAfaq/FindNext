package v;

/* loaded from: classes.dex */
public final class X extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final X f15955b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final X f15956c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15957a;

    static {
        f15955b = new X(0, 0);
        f15956c = new X(0, 1);
    }

    public /* synthetic */ X(int r12, int r22) {
        this.f15957a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f15957a) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return new w0(0);
    L7:
        return new k0();
    L9:
        return F.f15911a;
    }
}
