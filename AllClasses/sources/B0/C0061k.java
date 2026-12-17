package B0;

/* renamed from: B0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0061k extends O {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f467f;

    public C0061k(int r12, int r22, int r32) {
        this.f467f = r32;
        switch(r32) {
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        b0(I2.b.g(r12, r22));
        return;
    L6:
        b0(I2.b.g(r12, r22));
        return;
    L8:
        b0(I2.b.g(r12, r22));
    }

    @Override // B0.O
    public final int V(C0062l r12) {
        switch(this.f467f) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        return Integer.MIN_VALUE;
    L6:
        return Integer.MIN_VALUE;
    L8:
        return Integer.MIN_VALUE;
    }

    @Override // B0.O
    public final void a0(long r12, float r32, B5.c r42) {
        int r13 = this.f467f;
    }

    private final void e0(long r12, float r32, B5.c r42) {
    }

    private final void g0(long r12, float r32, B5.c r42) {
    }

    private final void i0(long r12, float r32, B5.c r42) {
    }
}
