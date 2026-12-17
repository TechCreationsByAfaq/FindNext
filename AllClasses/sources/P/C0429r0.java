package P;

/* renamed from: P.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0429r0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public static final C0429r0 f5393b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0429r0 f5394c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0429r0 f5395d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0429r0 f5396e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5397a;

    static {
        f5393b = new C0429r0(2, 0);
        f5394c = new C0429r0(2, 1);
        f5395d = new C0429r0(2, 2);
        f5396e = new C0429r0(2, 3);
    }

    public /* synthetic */ C0429r0(int r12, int r22) {
        this.f5397a = r22;
        super(r12);
    }

    @Override // B5.e
    public final Object invoke(Object r22, Object r32) {
        switch(this.f5397a) {
            case 0: goto L11;
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L5:
        return Integer.valueOf(((B0.E) r22).R(((Number) r32).intValue()));
    L7:
        return Integer.valueOf(((B0.E) r22).U(((Number) r32).intValue()));
    L9:
        return Integer.valueOf(((B0.E) r22).T(((Number) r32).intValue()));
    L11:
        return Integer.valueOf(((B0.E) r22).c(((Number) r32).intValue()));
    }
}
