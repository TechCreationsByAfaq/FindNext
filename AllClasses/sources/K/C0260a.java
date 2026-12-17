package K;

/* renamed from: K.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0260a extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3237a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0271l f3238b;

    public /* synthetic */ C0260a(InterfaceC0271l r12, int r22) {
        this.f3237a = r22;
        this.f3238b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f3237a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Boolean.valueOf(I2.b.I(this.f3238b.a()));
    L7:
        return Boolean.valueOf(I2.b.I(this.f3238b.a()));
    }
}
