package a2;

import S.C0461b0;
import android.content.Context;
import android.location.Location;
import com.mapbox.geojson.Point;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.h1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0584h1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f8320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f8321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8322c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0461b0 f8323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8325f;

    public C0584h1(Context r12, S.X r22, S.X r32, C0461b0 r42, S.X r52, S.X r6, InterfaceC1690d r7) {
        this.f8320a = r12;
        this.f8321b = r22;
        this.f8322c = r32;
        this.f8323d = r42;
        this.f8324e = r52;
        this.f8325f = r6;
        super(2, r7);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        S.X r22 = this.f8321b;
        S.X r32 = this.f8322c;
        C0461b0 r42 = this.f8323d;
        return new C0584h1(this.f8320a, r22, r32, r42, this.f8324e, this.f8325f, r10);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        C0584h1 r13 = (C0584h1) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r8);
        Location r82 = (Location) this.f8321b.getValue();
        C1514n r03 = C1514n.f14137a;
        if (r82 != null) goto L5;
        return r03;
    L5:
        EnumC0554a r12 = AbstractC0623r1.j(this.f8320a);
        if (r12 == EnumC0554a.f8161a) goto L8;
        this.f8322c.setValue(r12);
        Point r83 = Point.fromLngLat(r82.getLongitude(), r82.getLatitude());
        kotlin.jvm.internal.l.f(r83, "fromLngLat(...)");
        C0646x0 r22 = new C0646x0(r83, r12, this.f8323d.f());
        this.f8324e.setValue(r22);
        Boolean r84 = Boolean.FALSE;
        this.f8325f.setValue(r84);
    L8:
        return r03;
    }
}
