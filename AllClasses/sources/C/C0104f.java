package C;

/* renamed from: C.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0104f extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f811a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0102d f812b;

    public /* synthetic */ C0104f(C0102d r12, int r22) {
        this.f811a = r22;
        this.f812b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f811a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Integer.valueOf(this.f812b.l());
    L7:
        return Integer.valueOf(this.f812b.l());
    }
}
