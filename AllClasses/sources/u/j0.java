package u;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15775a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f15776b;

    public /* synthetic */ j0(f0 r12, int r22) {
        this.f15775a = r22;
        this.f15776b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f15775a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        S.F r33 = (S.F) r32;
        return new i0(this.f15776b, 1);
    L6:
        S.F r34 = (S.F) r32;
        return new i0(this.f15776b, 0);
    }
}
