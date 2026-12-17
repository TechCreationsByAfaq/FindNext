package B;

import S.X;

/* renamed from: B.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0049s extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f373a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f374b;

    public /* synthetic */ C0049s(X r12, int r22) {
        this.f373a = r22;
        this.f374b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f373a) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        Boolean r02 = (Boolean) this.f374b.getValue();
        r02.booleanValue();
        return r02;
    L5:
        return (O.h) this.f374b.getValue();
    L9:
        return (C.A) ((B5.a) this.f374b.getValue()).invoke();
    }
}
