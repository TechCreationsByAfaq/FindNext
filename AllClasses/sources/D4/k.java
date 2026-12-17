package D4;

import d.C0962d;
import o5.C1514n;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1615a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1616b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1617c;

    public /* synthetic */ k(int r12, Object r22, boolean r32) {
        this.f1615a = r12;
        this.f1617c = r22;
        this.f1616b = r32;
        super(0);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v9, types: [B5.a, kotlin.jvm.internal.j] */
    @Override // B5.a
    public final Object invoke() {
        switch(this.f1615a) {
            case 0: goto L16;
            case 1: goto L14;
            case 2: goto L9;
            default: goto L5;
        };
    L9:
        C0962d r02 = (C0962d) this.f1617c;
        r02.f9631a = this.f1616b;
        ?? r03 = r02.f9633c;
        if (r03 == 0) goto L13;
        r03.invoke();
    L13:
        return C1514n.f14137a;
    L14:
        ((B5.c) this.f1617c).invoke(Boolean.valueOf(!this.f1616b));
        return C1514n.f14137a;
    L16:
        boolean r04 = this.f1616b;
        E4.d r12 = (E4.d) this.f1617c;
        if (r04 == false) goto L19;
        r12.cancel();
    L19:
        r12.p();
        r12.q();
        return C1514n.f14137a;
    L5:
        if (this.f1616b == false) goto L8;
        ((kotlin.jvm.internal.m) this.f1617c).invoke();
    L8:
        return C1514n.f14137a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(B5.a r22, boolean r32) {
        this.f1615a = 3;
        this.f1616b = r32;
        this.f1617c = (kotlin.jvm.internal.m) r22;
        super(0);
    }

    public k(boolean r22, E4.d r32) {
        this.f1615a = 0;
        this.f1616b = r22;
        this.f1617c = r32;
        super(0);
    }
}
