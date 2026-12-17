package b1;

import B0.N;
import B3.RunnableC0079d;
import android.view.View;
import o5.C1514n;

/* renamed from: b1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0727a extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0727a f9463b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0727a f9464c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0727a f9465d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0727a f9466e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9467a;

    static {
        f9463b = new C0727a(1, 0);
        f9464c = new C0727a(1, 1);
        f9465d = new C0727a(1, 2);
        f9466e = new C0727a(1, 3);
    }

    public /* synthetic */ C0727a(int r12, int r22) {
        this.f9467a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f9467a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        View r43 = (View) r42;
        return C1514n.f14137a;
    L6:
        K0.j r44 = (K0.j) r42;
        return C1514n.f14137a;
    L8:
        N r45 = (N) r42;
        return C1514n.f14137a;
    L10:
        i r46 = (i) r42;
        r46.getHandler().post(new RunnableC0079d(r46.f9503s, 15));
        return C1514n.f14137a;
    }
}
