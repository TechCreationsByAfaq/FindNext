package K;

import l0.C1278f;
import l0.C1279g;
import l0.C1284l;
import n0.C1387b;
import o5.C1514n;

/* renamed from: K.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0266g extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B5.a f3263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3264b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1279g f3265c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1284l f3266d;

    public C0266g(B5.a r12, boolean r22, C1279g r32, C1284l r42) {
        this.f3263a = r12;
        this.f3264b = r22;
        this.f3265c = r32;
        this.f3266d = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r11) {
        D0.H r112 = (D0.H) r11;
        r112.a();
        if (((Boolean) this.f3263a.invoke()).booleanValue() == false) goto L15;
        boolean r02 = this.f3264b;
        C1284l r12 = this.f3266d;
        C1279g r22 = this.f3265c;
        C1387b r113 = r112.f1091a;
        if (r02 == false) goto L13;
        long r32 = r113.M();
        C1278f r03 = r113.f13598b;
        long r52 = r03.z();
        r03.o().p();
        ((C.y) r03.f13045a).z(-1.0f, 1.0f, r32);     // Catch: Throwable -> L10
        r113.d(r22, r12);     // Catch: Throwable -> L10
        f5.f.z(r03, r52);
    L10:
        th = move-exception;
        f5.f.z(r03, r52);
        throw th;
    L13:
        r113.d(r22, r12);
    L15:
        return C1514n.f14137a;
    }
}
