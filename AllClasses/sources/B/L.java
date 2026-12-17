package B;

import o5.C1514n;

/* loaded from: classes.dex */
public final class L extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f298b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r.w f299c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K f300d;

    public L(int r12, int r22, r.w r32, K r42) {
        this.f297a = r12;
        this.f298b = r22;
        this.f299c = r32;
        this.f300d = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r7) {
        C0039h r72 = (C0039h) r7;
        I.v r02 = r72.f343c;
        int r12 = this.f297a;
        int r22 = r72.f341a;
        int r13 = Math.max(r12, r22);
        int r73 = Math.min(this.f298b, (r72.f342b + r22) - 1);
        if (r13 > r73) goto L13;
    L4:
        B5.c r32 = (B5.c) r02.f2902b;
        if (r32 == null) goto L8;
        Object r33 = r32.invoke(Integer.valueOf(r13 - r22));
        if (r33 == null) goto L8;
    L9:
        this.f299c.f(r13, r33);
        K r42 = this.f300d;
        ((Object[]) r42.f296d)[r13 - r42.f294b] = r33;
        if (r13 == r73) goto L13;
        r13 = r13 + 1;
    L8:
        r33 = new C0037f(r13);
    L13:
        return C1514n.f14137a;
    }
}
