package a2;

import com.mapbox.geojson.Point;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0588i1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Point f8344a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f8345b;

    public C0588i1(Point r12, S.X r22, InterfaceC1690d r32) {
        this.f8344a = r12;
        this.f8345b = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        S.X r02 = this.f8345b;
        return new C0588i1(this.f8344a, r02, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C0588i1 r13 = (C0588i1) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r22) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r22);
        B5.c r23 = (B5.c) this.f8345b.getValue();
        if (r23 == null) goto L6;
        r23.invoke(this.f8344a);
    L6:
        return C1514n.f14137a;
    }
}
