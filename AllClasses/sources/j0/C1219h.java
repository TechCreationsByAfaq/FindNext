package j0;

import o5.C1514n;

/* renamed from: j0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1219h extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C1219h f12636b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1219h f12637c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1219h f12638d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C1219h f12639e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C1219h f12640f = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12641a;

    static {
        f12636b = new C1219h(1, 0);
        f12637c = new C1219h(1, 1);
        f12638d = new C1219h(1, 2);
        f12639e = new C1219h(1, 3);
        f12640f = new C1219h(1, 4);
    }

    public /* synthetic */ C1219h(int r12, int r22) {
        this.f12641a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f12641a) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L7;
            default: goto L5;
        };
    L8:
        int r23 = ((C1213b) r22).f12625a;
        return n.f12652b;
    L10:
        int r24 = ((C1213b) r22).f12625a;
        return n.f12652b;
    L12:
        ((InterfaceC1220i) r22).c(false);
        return C1514n.f14137a;
    L5:
        return Boolean.valueOf(AbstractC1215d.B((r) r22));
    L7:
        return Boolean.valueOf(AbstractC1215d.B((r) r22));
    }
}
