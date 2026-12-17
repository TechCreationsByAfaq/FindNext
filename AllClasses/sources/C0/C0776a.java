package c0;

import o5.C1514n;

/* renamed from: c0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0776a extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9652a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f9653b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.c f9654c;

    public /* synthetic */ C0776a(B5.c r12, B5.c r22, int r32) {
        this.f9652a = r32;
        this.f9653b = r12;
        this.f9654c = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        switch(this.f9652a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f9653b.invoke(r52);
        this.f9654c.invoke(r52);
        return C1514n.f14137a;
    L6:
        this.f9653b.invoke(r52);
        this.f9654c.invoke(r52);
        return C1514n.f14137a;
    L8:
        k r53 = (k) r52;
        Object r02 = m.f9689b;
        monitor-enter(r02);
        int r12 = m.f9691d;     // Catch: Throwable -> L14
        m.f9691d = r12 + 1;     // Catch: Throwable -> L14
        monitor-exit(r02);
        return new C0778c(r12, r53, this.f9653b, this.f9654c);
    L14:
        th = move-exception;
        throw th;
    }
}
