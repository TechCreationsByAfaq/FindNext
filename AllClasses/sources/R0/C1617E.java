package r0;

import S.C0464d;
import S.C0467e0;
import S.Q;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import k0.C1246f;
import l0.C1275c;
import l0.C1279g;
import l0.C1284l;
import l0.C1285m;
import l0.C1292u;
import l0.M;
import n0.C1386a;
import n0.C1387b;
import n0.InterfaceC1389d;

/* renamed from: r0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1617E extends AbstractC1615C {

    /* renamed from: b, reason: collision with root package name */
    public final C1625c f15101b;

    /* renamed from: c, reason: collision with root package name */
    public String f15102c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15103d;

    /* renamed from: e, reason: collision with root package name */
    public final C1623a f15104e;

    /* renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.m f15105f;
    public final C0467e0 g;

    /* renamed from: h, reason: collision with root package name */
    public C1284l f15106h;

    /* renamed from: i, reason: collision with root package name */
    public final C0467e0 f15107i;
    public long j;

    /* renamed from: k, reason: collision with root package name */
    public float f15108k;

    /* renamed from: l, reason: collision with root package name */
    public float f15109l;

    /* renamed from: m, reason: collision with root package name */
    public final C1616D f15110m;

    public C1617E(C1625c r42) {
        this.f15101b = r42;
        r42.f15154i = new C1616D(this, 0);
        this.f15102c = "";
        this.f15103d = true;
        this.f15104e = new C1623a();
        this.f15105f = C1629g.f15192c;
        Q r43 = Q.f6396f;
        this.g = C0464d.M(null, r43);
        this.f15107i = C0464d.M(new C1246f(0), r43);
        this.j = 9205357640488583168L;
        this.f15108k = 1.0f;
        this.f15109l = 1.0f;
        this.f15110m = new C1616D(this, 1);
    }

    @Override // r0.AbstractC1615C
    public final void a(InterfaceC1389d r32) {
        e(r32, 1.0f, null);
    }

    public final void e(InterfaceC1389d r27, float r28, C1284l r29) {
        C1625c r12 = this.f15101b;
        boolean r22 = r12.f15150d;
        C0467e0 r32 = this.g;
        if (r22 == true) goto L5;
    L11:
        int r23 = 0;
    L12:
        boolean r6 = this.f15103d;
        C1623a r8 = this.f15104e;
        if (r6 == true) goto L25;
        if (C1246f.a(this.j, r27.e()) == false) goto L25;
        C1279g r62 = r8.f15141a;
        if (r62 == null) goto L19;
        int r63 = r62.a();
    L21:
        if (l0.E.a(r23, r63) == false) goto L25;
    L45:
        if (r29 == null) goto L48;
        C1284l r232 = r29;
    L52:
        C1279g r13 = r8.f15141a;
        if (r13 == null) goto L56;
        f5.f.g(r27, r13, r8.f15143c, 0, r28, r232, 0, 858);
        return;
    L56:
        D5.b.P("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        throw null;
    L48:
        if (((C1284l) r32.getValue()) == null) goto L51;
        C1284l r14 = (C1284l) r32.getValue();
    L50:
        r232 = r14;
        goto L52
    L51:
        r14 = this.f15106h;
        goto L50
    L19:
        r63 = 0;
    L25:
        if (l0.E.a(r23, 1) == false) goto L31;
        long r9 = r12.f15151e;
        if (Build.VERSION.SDK_INT < 29) goto L29;
        ColorFilter r42 = C1285m.f13058a.a(r9, 5);
    L30:
        C1284l r15 = new C1284l(r9, 5, r42);
    L32:
        this.f15106h = r15;
        float r16 = C1246f.d(r27.e());
        C0467e0 r43 = this.f15107i;
        this.f15108k = r16 / C1246f.d(((C1246f) r43.getValue()).f12886a);
        this.f15109l = C1246f.b(r27.e()) / C1246f.b(((C1246f) r43.getValue()).f12886a);
        long r92 = I2.b.g((int) Math.ceil(C1246f.d(r27.e())), (int) Math.ceil(C1246f.b(r27.e())));
        Y0.k r17 = r27.getLayoutDirection();
        C1279g r44 = r8.f15141a;
        C1275c r64 = r8.f15142b;
        if (r44 == null) goto L43;
        if (r64 == null) goto L43;
        int r142 = (int) (r92 >> 32);
        Bitmap r152 = r44.f13048a;
        if (r142 > r152.getWidth()) goto L43;
        if (((int) (r92 & 4294967295L)) > r152.getHeight()) goto L43;
        if (l0.E.a(r8.f15144d, r23) == false) goto L43;
        C1275c r65 = r64;
    L44:
        r8.f15143c = r92;
        long r93 = I2.b.V(r92);
        C1387b r24 = r8.f15145e;
        C1386a r52 = r24.f13597a;
        Y0.b r11 = r52.f13593a;
        Y0.k r122 = r52.f13594b;
        l0.r r132 = r52.f13595c;
        long r143 = r52.f13596d;
        r52.f13593a = r27;
        r52.f13594b = r17;
        r52.f13595c = r65;
        r52.f13596d = r93;
        r65.p();
        f5.f.k(r24, C1292u.f13066b, 0, 62);
        this.f15110m.invoke(r24);
        r65.m();
        C1386a r18 = r24.f13597a;
        r18.f13593a = r11;
        r18.f13594b = r122;
        r18.f13595c = r132;
        r18.f13596d = r143;
        r44.f13048a.prepareToDraw();
        this.f15103d = false;
        this.j = r27.e();
    L43:
        r44 = M.f((int) (r92 >> 32), (int) (r92 & 4294967295L), r23);
        r65 = M.a(r44);
        r8.f15141a = r44;
        r8.f15142b = r65;
        r8.f15144d = r23;
        goto L44
    L29:
        r42 = new PorterDuffColorFilter(M.D(r9), M.G(5));
        goto L30
    L31:
        r15 = null;
        goto L32
    L5:
        if (r12.f15151e == 16) goto L11;
        if (AbstractC1619G.a((C1284l) r32.getValue()) == false) goto L11;
        if (AbstractC1619G.a(r29) == false) goto L11;
        r23 = 1;
        goto L12
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Params: \tname: ");
        r02.append(this.f15102c);
        r02.append("\n\tviewportWidth: ");
        C0467e0 r12 = this.f15107i;
        r02.append(C1246f.d(((C1246f) r12.getValue()).f12886a));
        r02.append("\n\tviewportHeight: ");
        r02.append(C1246f.b(((C1246f) r12.getValue()).f12886a));
        r02.append("\n");
        String r03 = r02.toString();
        kotlin.jvm.internal.l.f(r03, "StringBuilder().apply(builderAction).toString()");
        return r03;
    }
}
