package X0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7279a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f7280b;

    public /* synthetic */ m(n r12, int r22) {
        this.f7279a = r22;
        this.f7280b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f7279a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f7280b;
    L7:
        return Float.valueOf(this.f7280b.a());
    }
}
