package h0;

import Y0.k;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import k0.C1246f;
import l0.AbstractC1276d;
import l0.C1275c;
import l0.r;
import n0.C1386a;
import n0.C1387b;

/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1134a extends View.DragShadowBuilder {

    /* renamed from: a, reason: collision with root package name */
    public final Y0.c f12229a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12230b;

    /* renamed from: c, reason: collision with root package name */
    public final B5.c f12231c;

    public C1134a(Y0.c r12, long r22, B5.c r42) {
        this.f12229a = r12;
        this.f12230b = r22;
        this.f12231c = r42;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas r11) {
        C1387b r02 = new C1387b();
        k r12 = k.f7360a;
        Canvas r22 = AbstractC1276d.f13043a;
        C1275c r23 = new C1275c();
        r23.f13040a = r11;
        C1386a r112 = r02.f13597a;
        Y0.b r32 = r112.f13593a;
        k r42 = r112.f13594b;
        r r52 = r112.f13595c;
        long r6 = r112.f13596d;
        r112.f13593a = this.f12229a;
        r112.f13594b = r12;
        r112.f13595c = r23;
        r112.f13596d = this.f12230b;
        r23.p();
        this.f12231c.invoke(r02);
        r23.m();
        r112.f13593a = r32;
        r112.f13594b = r42;
        r112.f13595c = r52;
        r112.f13596d = r6;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point r6, Point r7) {
        long r02 = this.f12230b;
        float r22 = C1246f.d(r02);
        Y0.c r32 = this.f12229a;
        r6.set(S0.r.c(r22 / r32.b(), r32), S0.r.c(C1246f.b(r02) / r32.b(), r32));
        r7.set(r6.x / 2, r6.y / 2);
    }
}
