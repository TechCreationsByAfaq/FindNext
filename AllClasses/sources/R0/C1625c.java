package r0;

import i0.C1180c;
import java.util.ArrayList;
import java.util.List;
import l0.AbstractC1288p;
import l0.C1278f;
import l0.C1281i;
import l0.C1292u;
import l0.M;
import l0.U;
import n0.InterfaceC1389d;
import p5.C1553s;

/* renamed from: r0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1625c extends AbstractC1615C {

    /* renamed from: b, reason: collision with root package name */
    public float[] f15148b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f15149c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15150d;

    /* renamed from: e, reason: collision with root package name */
    public long f15151e;

    /* renamed from: f, reason: collision with root package name */
    public List f15152f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public C1281i f15153h;

    /* renamed from: i, reason: collision with root package name */
    public kotlin.jvm.internal.m f15154i;
    public final C1180c j;

    /* renamed from: k, reason: collision with root package name */
    public String f15155k;

    /* renamed from: l, reason: collision with root package name */
    public float f15156l;

    /* renamed from: m, reason: collision with root package name */
    public float f15157m;

    /* renamed from: n, reason: collision with root package name */
    public float f15158n;

    /* renamed from: o, reason: collision with root package name */
    public float f15159o;

    /* renamed from: p, reason: collision with root package name */
    public float f15160p;

    /* renamed from: q, reason: collision with root package name */
    public float f15161q;

    /* renamed from: r, reason: collision with root package name */
    public float f15162r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f15163s;

    public C1625c() {
        this.f15149c = new ArrayList();
        this.f15150d = true;
        this.f15151e = C1292u.g;
        int r12 = AbstractC1619G.f15121a;
        this.f15152f = C1553s.f14914a;
        this.g = true;
        this.j = new C1180c(this, 5);
        this.f15155k = "";
        this.f15159o = 1.0f;
        this.f15160p = 1.0f;
        this.f15163s = true;
    }

    @Override // r0.AbstractC1615C
    public final void a(InterfaceC1389d r8) {
        int r12 = 0;
        if (this.f15163s == false) goto L10;
        float[] r02 = this.f15148b;
        if (r02 != null) goto L7;
        r02 = l0.G.a();
        this.f15148b = r02;
    L8:
        l0.G.h(r02, this.f15161q + this.f15157m, this.f15162r + this.f15158n);
        l0.G.e(r02, this.f15156l);
        l0.G.f(r02, this.f15159o, this.f15160p);
        l0.G.h(r02, -this.f15157m, -this.f15158n);
        this.f15163s = false;
        goto L10
    L7:
        l0.G.d(r02);
    L10:
        if (this.g == true) goto L12;
    L18:
        C1278f r03 = r8.w();
        long r22 = r03.z();
        r03.o().p();
        C.y r42 = (C.y) r03.f13045a;     // Catch: Throwable -> L31
        float[] r52 = this.f15148b;     // Catch: Throwable -> L31
        C1278f r43 = (C1278f) r42.f877b;
        if (r52 == null) goto L23;
        r43.o().t(r52);     // Catch: Throwable -> L31
    L23:
        C1281i r53 = this.f15153h;     // Catch: Throwable -> L31
        if (this.f15152f.isEmpty() == true) goto L27;
        if (r53 == null) goto L27;
        r43.o().s(r53);     // Catch: Throwable -> L31
    L27:
        ArrayList r44 = this.f15149c;     // Catch: Throwable -> L31
        int r54 = r44.size();     // Catch: Throwable -> L31
    L28:
        if (r12 >= r54) goto L33;
        ((AbstractC1615C) r44.get(r12)).a(r8);     // Catch: Throwable -> L31
        r12 = r12 + 1;
        goto L28
    L33:
        f5.f.z(r03, r22);
        return;
    L31:
        th = move-exception;
        f5.f.z(r03, r22);
        throw th;
    L12:
        if (this.f15152f.isEmpty() == true) goto L17;
        C1281i r04 = this.f15153h;
        if (r04 != null) goto L16;
        r04 = M.h();
        this.f15153h = r04;
    L16:
        AbstractC1624b.d(this.f15152f, r04);
    L17:
        this.g = false;
        goto L18
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // r0.AbstractC1615C
    public final B5.c b() {
        return this.f15154i;
    }

    @Override // r0.AbstractC1615C
    public final void d(C1180c r12) {
        this.f15154i = r12;
    }

    public final void e(int r32, AbstractC1615C r42) {
        ArrayList r02 = this.f15149c;
        if (r32 >= r02.size()) goto L5;
        r02.set(r32, r42);
    L6:
        g(r42);
        r42.d(this.j);
        c();
        return;
    L5:
        r02.add(r42);
        goto L6
    }

    public final void f(long r52) {
        if (this.f15150d == true) goto L6;
        return;
    L6:
        if (r52 == 16) goto L19;
        long r22 = this.f15151e;
        if (r22 != 16) goto L10;
        this.f15151e = r52;
        return;
    L10:
        int r02 = AbstractC1619G.f15121a;
        if (C1292u.h(r22) == C1292u.h(r52)) goto L13;
    L17:
        this.f15150d = false;
        this.f15151e = C1292u.g;
        return;
    L13:
        if (C1292u.g(r22) != C1292u.g(r52)) goto L17;
        if (C1292u.e(r22) != C1292u.e(r52)) goto L17;
        return;
    }

    public final void g(AbstractC1615C r52) {
        if ((r52 instanceof C1630h) == false) goto L21;
        C1630h r53 = (C1630h) r52;
        AbstractC1288p r02 = r53.f15194b;
        if (this.f15150d == false) goto L12;
        if (r02 == null) goto L12;
        if ((r02 instanceof U) == false) goto L11;
        f(((U) r02).f13033a);
        goto L12
    L11:
        this.f15150d = false;
        this.f15151e = C1292u.g;
    L12:
        AbstractC1288p r54 = r53.g;
        if (this.f15150d == false) goto L34;
        if (r54 != null) goto L17;
        return;
    L17:
        if ((r54 instanceof U) == false) goto L19;
        f(((U) r54).f13033a);
        return;
    L19:
        this.f15150d = false;
        this.f15151e = C1292u.g;
        return;
    L34:
        return;
    L21:
        if ((r52 instanceof C1625c) == false) goto L32;
        C1625c r55 = (C1625c) r52;
        if (r55.f15150d == true) goto L25;
    L27:
        this.f15150d = false;
        this.f15151e = C1292u.g;
        return;
    L25:
        if (this.f15150d == false) goto L27;
        f(r55.f15151e);
        return;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("VGroup: ");
        r02.append(this.f15155k);
        ArrayList r12 = this.f15149c;
        int r22 = r12.size();
        int r32 = 0;
    L3:
        if (r32 >= r22) goto L6;
        AbstractC1615C r42 = (AbstractC1615C) r12.get(r32);
        r02.append("\t");
        r02.append(r42.toString());
        r02.append("\n");
        r32 = r32 + 1;
        goto L3
    L6:
        return r02.toString();
    }
}
