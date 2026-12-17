package a2;

import com.mapbox.maps.MapView;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0572e1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S.X f8256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f8257b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8258c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8260e;

    public C0572e1(S.X r12, double r22, S.X r42, S.X r52, S.X r6, InterfaceC1690d r7) {
        this.f8256a = r12;
        this.f8257b = r22;
        this.f8258c = r42;
        this.f8259d = r52;
        this.f8260e = r6;
        super(2, r7);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        S.X r52 = this.f8259d;
        S.X r12 = this.f8256a;
        S.X r42 = this.f8258c;
        return new C0572e1(r12, this.f8257b, r42, r52, this.f8260e, r10);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C0572e1 r13 = (C0572e1) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r7);
        MapView r52 = (MapView) this.f8256a.getValue();
        if (r52 == null) goto L6;
        S.X r22 = this.f8258c;
        S.X r32 = this.f8259d;
        S.X r42 = this.f8260e;
        AbstractC0623r1.c(this.f8257b, r22, r32, r42, r52);
    L6:
        return C1514n.f14137a;
    }
}
