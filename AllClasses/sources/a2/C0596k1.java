package a2;

import S.C0461b0;
import android.content.Context;
import android.location.Location;
import com.mapbox.geojson.Point;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0596k1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0554a f8384a;

    /* renamed from: b, reason: collision with root package name */
    public int f8385b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8386c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f8387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8389f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.X f8390l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.X f8391m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0461b0 f8392n;

    public C0596k1(Context r12, kotlin.jvm.internal.x r22, S.X r32, S.X r42, S.X r52, S.X r6, C0461b0 r7, InterfaceC1690d r8) {
        this.f8386c = r12;
        this.f8387d = r22;
        this.f8388e = r32;
        this.f8389f = r42;
        this.f8390l = r52;
        this.f8391m = r6;
        this.f8392n = r7;
        super(2, r8);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r10, InterfaceC1690d r11) {
        S.X r6 = this.f8391m;
        C0461b0 r7 = this.f8392n;
        return new C0596k1(this.f8386c, this.f8387d, this.f8388e, this.f8389f, this.f8390l, r6, r7, r11);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0596k1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r13) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8385b;
        S.X r22 = this.f8389f;
        C1514n r32 = C1514n.f14137a;
        kotlin.jvm.internal.x r42 = this.f8387d;
        S.X r52 = this.f8391m;
        S.X r6 = this.f8390l;
        boolean r7 = true;
        if (r12 == 0) goto L12;
        if (r12 != 1) goto L11;
        EnumC0554a r03 = this.f8384a;
        K2.h.R(r13);     // Catch: Throwable -> L8
    L27:
        Location r132 = (Location) r13;     // Catch: Throwable -> L8
        if (r132 == null) goto L30;
        Point r8 = Point.fromLngLat(r132.getLongitude(), r132.getLatitude());     // Catch: Throwable -> L8
        kotlin.jvm.internal.l.f(r8, "fromLngLat(...)");     // Catch: Throwable -> L8
        r22.setValue(new C0646x0(r8, r03, this.f8392n.f()));     // Catch: Throwable -> L8
    L30:
        if (r132 == null) goto L33;
        r7 = false;
    L33:
        r52.setValue(Boolean.valueOf(r7));     // Catch: Throwable -> L8
        r42.f12981a = r03;     // Catch: Throwable -> L8
        r6.setValue(Boolean.FALSE);
        return r32;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r13);
        Context r133 = this.f8386c;
        EnumC0554a r14 = AbstractC0623r1.j(r133);
        S.X r82 = this.f8388e;
        if (r14 == ((EnumC0554a) r82.getValue())) goto L15;
        r22.setValue(null);
    L15:
        r82.setValue(r14);
        if (r14 != EnumC0554a.f8161a) goto L20;
        r42.f12981a = null;
        return r32;
    L20:
        if (r14 != r42.f12981a) goto L22;
        return r32;
    L22:
        r6.setValue(Boolean.TRUE);
        r52.setValue(Boolean.FALSE);
        this.f8384a = r14;     // Catch: Throwable -> L8
        this.f8385b = 1;     // Catch: Throwable -> L8
        r13 = AbstractC0623r1.i(r133, r14, this);     // Catch: Throwable -> L8
        if (r13 != r02) goto L26;
        return r02;
    L26:
        r03 = r14;
    L8:
        th = move-exception;
        r6.setValue(Boolean.FALSE);
        throw th;
    }
}
