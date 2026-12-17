package D1;

import O5.InterfaceC0383i;
import com.mapbox.common.location.Location;
import com.mapbox.geojson.Point;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* renamed from: D1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0162t implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0383i f1532b;

    public /* synthetic */ C0162t(InterfaceC0383i r12, int r22) {
        this.f1531a = r22;
        this.f1532b = r12;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r11, InterfaceC1690d r12) {
        switch(this.f1531a) {
            case 0: goto L47;
            case 1: goto L25;
            default: goto L5;
        };
    L5:
        if ((r12 instanceof Q4.g) == false) goto L9;
        Q4.g r02 = (Q4.g) r12;
        int r13 = r02.f5887b;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L9;
        r02.f5887b = r13 - Integer.MIN_VALUE;
    L10:
        Object r122 = r02.f5886a;
        EnumC1740a r14 = EnumC1740a.f15587a;
        int r22 = r02.f5887b;
        if (r22 == 0) goto L16;
        if (r22 != 1) goto L15;
        K2.h.R(r122);
    L23:
        return C1514n.f14137a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        K2.h.R(r122);
        Double r112 = ((Location) r11).getBearing();
        if (r112 == null) goto L23;
        r02.f5887b = 1;
        if (this.f1532b.b(r112, r02) != r14) goto L23;
        return r14;
    L9:
        r02 = new Q4.g(this, r12);
        goto L10
    L25:
        if ((r12 instanceof Q4.b) == false) goto L29;
        Q4.b r03 = (Q4.b) r12;
        int r15 = r03.f5872b;
        if ((r15 & Integer.MIN_VALUE) == 0) goto L29;
        r03.f5872b = r15 - Integer.MIN_VALUE;
    L30:
        Object r123 = r03.f5871a;
        EnumC1740a r16 = EnumC1740a.f15587a;
        int r23 = r03.f5872b;
        if (r23 == 0) goto L36;
        if (r23 != 1) goto L35;
        K2.h.R(r123);
    L45:
        return C1514n.f14137a;
    L35:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L36:
        K2.h.R(r123);
        Location r113 = (Location) r11;
        if (r113.getAltitude() == null) goto L40;
        double r42 = r113.getLongitude();
        double r6 = r113.getLatitude();
        Double r124 = r113.getAltitude();
        kotlin.jvm.internal.l.d(r124);
        Point r125 = Point.fromLngLat(r42, r6, r124.doubleValue());
        if (r125 == null) goto L40;
    L41:
        r03.f5872b = 1;
        if (this.f1532b.b(r125, r03) != r16) goto L45;
        return r16;
    L40:
        r125 = Point.fromLngLat(r113.getLongitude(), r113.getLatitude());
    L29:
        r03 = new Q4.b(this, r12);
        goto L30
    L47:
        if ((r12 instanceof C0161s) == false) goto L51;
        C0161s r04 = (C0161s) r12;
        int r17 = r04.f1529b;
        if ((r17 & Integer.MIN_VALUE) == 0) goto L51;
        r04.f1529b = r17 - Integer.MIN_VALUE;
    L52:
        Object r126 = r04.f1528a;
        EnumC1740a r18 = EnumC1740a.f15587a;
        int r24 = r04.f1529b;
        boolean r32 = true;
        if (r24 == 0) goto L58;
        if (r24 != 1) goto L57;
        K2.h.R(r126);
    L66:
        return C1514n.f14137a;
    L57:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L58:
        K2.h.R(r126);
        k0 r114 = (k0) r11;
        if ((r114 instanceof d0) == true) goto L77;
        if ((r114 instanceof C0147d) == false) goto L68;
        Object r115 = ((C0147d) r114).f1446b;
        r04.f1529b = 1;
        if (this.f1532b.b(r115, r04) != r18) goto L66;
        return r18;
    L68:
        if ((r114 instanceof b0) == true) goto L71;
        r32 = r114 instanceof l0;
    L71:
        if (r32 == false) goto L75;
        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
    L75:
        throw new I0.f();
    L77:
        throw ((d0) r114).f1448b;
    L51:
        r04 = new C0161s(this, r12);
        goto L52
    }
}
