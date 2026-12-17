package a2;

import com.mapbox.maps.MapView;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0576f1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S.X f8282a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f8283b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8284c;

    public C0576f1(S.X r12, S.X r22, S.X r32, InterfaceC1690d r42) {
        this.f8282a = r12;
        this.f8283b = r22;
        this.f8284c = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        S.X r02 = this.f8283b;
        return new C0576f1(this.f8282a, r02, this.f8284c, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C0576f1 r13 = (C0576f1) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r32) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r32);
        MapView r33 = (MapView) this.f8282a.getValue();
        if (r33 == null) goto L6;
        AbstractC0623r1.d(this.f8283b, this.f8284c, r33);
    L6:
        return C1514n.f14137a;
    }
}
