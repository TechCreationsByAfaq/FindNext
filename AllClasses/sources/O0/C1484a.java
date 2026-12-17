package o0;

import l0.C1292u;
import n0.InterfaceC1389d;
import o5.C1514n;

/* renamed from: o0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1484a extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C1484a f13988b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1484a f13989c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13990a;

    static {
        f13988b = new C1484a(1, 0);
        f13989c = new C1484a(1, 1);
    }

    public /* synthetic */ C1484a(int r12, int r22) {
        this.f13990a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        switch(this.f13990a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        f5.f.k((InterfaceC1389d) r8, C1292u.f13070f, 0, 126);
        return C1514n.f14137a;
    L6:
        InterfaceC1389d r82 = (InterfaceC1389d) r8;
        return C1514n.f14137a;
    }
}
