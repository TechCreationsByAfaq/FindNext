package v;

/* loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f16075b;

    public /* synthetic */ s0(t0 r12, int r22) {
        this.f16074a = r22;
        this.f16075b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f16074a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Float.valueOf(this.f16075b.f16084s.f16100d.f());
    L7:
        return Float.valueOf(this.f16075b.f16084s.f16097a.f());
    }
}
