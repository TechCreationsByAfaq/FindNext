package c;

import o5.C1514n;

/* renamed from: c.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0736B extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9548a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0741G f9549b;

    public /* synthetic */ C0736B(C0741G r12, int r22) {
        this.f9548a = r22;
        this.f9549b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f9548a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f9549b.c();
        return C1514n.f14137a;
    L6:
        this.f9549b.b();
        return C1514n.f14137a;
    L8:
        this.f9549b.c();
        return C1514n.f14137a;
    }
}
