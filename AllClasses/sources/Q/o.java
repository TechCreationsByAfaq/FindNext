package Q;

import u.c0;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5705a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f5706b;

    public /* synthetic */ o(c0 r12, int r22) {
        this.f5705a = r22;
        this.f5706b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f5705a) {
            case 0: goto L11;
            default: goto L5;
        };
    L5:
        if (((Number) this.f5706b.f15711m.getValue()).floatValue() <= 0.0f) goto L7;
        boolean r02 = true;
    L9:
        return Boolean.valueOf(r02);
    L7:
        r02 = false;
        goto L9
    L11:
        if (((Number) this.f5706b.f15711m.getValue()).floatValue() <= 0.0f) goto L13;
        boolean r03 = true;
    L15:
        return Boolean.valueOf(r03);
    L13:
        r03 = false;
        goto L15
    }
}
