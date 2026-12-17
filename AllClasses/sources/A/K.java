package A;

/* loaded from: classes.dex */
public final class K extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f40b;

    public /* synthetic */ K(int[] r12, int r22) {
        this.f39a = r22;
        this.f40b = r12;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r22, Object r32, Object r42) {
        switch(this.f39a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        B0.E r23 = (B0.E) r22;
        int r24 = ((Number) r32).intValue();
        ((Number) r42).intValue();
        return Integer.valueOf(this.f40b[r24]);
    L6:
        B0.E r25 = (B0.E) r22;
        int r26 = ((Number) r32).intValue();
        ((Number) r42).intValue();
        return Integer.valueOf(this.f40b[r26]);
    }
}
