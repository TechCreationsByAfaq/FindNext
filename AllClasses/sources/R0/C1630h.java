package r0;

import android.graphics.Path;
import l0.AbstractC1288p;
import l0.C1281i;
import l0.C1282j;
import l0.M;
import n0.C1393h;
import n0.InterfaceC1389d;
import o5.EnumC1506f;
import p5.C1553s;

/* renamed from: r0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1630h extends AbstractC1615C {

    /* renamed from: b, reason: collision with root package name */
    public AbstractC1288p f15194b;

    /* renamed from: c, reason: collision with root package name */
    public float f15195c;

    /* renamed from: d, reason: collision with root package name */
    public Object f15196d;

    /* renamed from: e, reason: collision with root package name */
    public float f15197e;

    /* renamed from: f, reason: collision with root package name */
    public float f15198f;
    public AbstractC1288p g;

    /* renamed from: h, reason: collision with root package name */
    public int f15199h;

    /* renamed from: i, reason: collision with root package name */
    public int f15200i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f15201k;

    /* renamed from: l, reason: collision with root package name */
    public float f15202l;

    /* renamed from: m, reason: collision with root package name */
    public float f15203m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f15204n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f15205o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f15206p;

    /* renamed from: q, reason: collision with root package name */
    public C1393h f15207q;

    /* renamed from: r, reason: collision with root package name */
    public final C1281i f15208r;

    /* renamed from: s, reason: collision with root package name */
    public C1281i f15209s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f15210t;

    public C1630h() {
        this.f15195c = 1.0f;
        int r12 = AbstractC1619G.f15121a;
        this.f15196d = C1553s.f14914a;
        this.f15197e = 1.0f;
        this.f15199h = 0;
        this.f15200i = 0;
        this.j = 4.0f;
        this.f15202l = 1.0f;
        this.f15204n = true;
        this.f15205o = true;
        C1281i r02 = M.h();
        this.f15208r = r02;
        this.f15209s = r02;
        EnumC1506f[] r03 = EnumC1506f.f14125a;
        this.f15210t = I2.b.K(C1629g.f15191b);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    @Override // r0.AbstractC1615C
    public final void a(InterfaceC1389d r14) {
        if (this.f15204n == false) goto L6;
        AbstractC1624b.d(this.f15196d, this.f15208r);
        e();
    L8:
        this.f15204n = false;
        this.f15206p = false;
        AbstractC1288p r32 = this.f15194b;
        if (r32 == null) goto L11;
        f5.f.i(r14, this.f15209s, r32, this.f15195c, null, 56);
    L11:
        AbstractC1288p r9 = this.g;
        if (r9 == null) goto L21;
        C1393h r12 = this.f15207q;
        if (this.f15205o == true) goto L18;
        if (r12 == null) goto L18;
    L17:
        C1393h r11 = r12;
        f5.f.i(r14, this.f15209s, r9, this.f15197e, r11, 48);
        return;
    L18:
        r12 = new C1393h(this.f15198f, this.j, this.f15199h, this.f15200i, 16);
        this.f15207q = r12;
        this.f15205o = false;
        goto L17
    L21:
        return;
    L6:
        if (this.f15206p == false) goto L8;
        e();
        goto L8
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, o5.e] */
    public final void e() {
        float r02 = this.f15201k;
        C1281i r22 = this.f15208r;
        if (r02 != 0.0f) goto L8;
        if (this.f15202l != 1.0f) goto L8;
        this.f15209s = r22;
        return;
    L8:
        if (kotlin.jvm.internal.l.c(this.f15209s, r22) == false) goto L11;
        this.f15209s = M.h();
    L15:
        ?? r03 = this.f15210t;
        C1282j r52 = (C1282j) r03.getValue();
        if (r22 == null) goto L18;
        r52.getClass();
        Path r23 = r22.f13051a;
    L19:
        r52.f13054a.setPath(r23, false);
        float r24 = ((C1282j) r03.getValue()).f13054a.getLength();
        float r42 = this.f15201k;
        float r53 = this.f15203m;
        float r43 = ((r42 + r53) % 1.0f) * r24;
        float r6 = ((this.f15202l + r53) % 1.0f) * r24;
        if (r43 <= r6) goto L22;
        ((C1282j) r03.getValue()).a(r43, r24, this.f15209s);
        ((C1282j) r03.getValue()).a(0.0f, r6, this.f15209s);
        return;
    L22:
        ((C1282j) r03.getValue()).a(r43, r6, this.f15209s);
        return;
    L18:
        r23 = null;
        goto L19
    L11:
        if (this.f15209s.f13051a.getFillType() != Path.FillType.EVEN_ODD) goto L13;
        int r04 = 1;
    L14:
        this.f15209s.f13051a.rewind();
        this.f15209s.d(r04);
        goto L15
    L13:
        r04 = 0;
        goto L14
    }

    public final String toString() {
        return this.f15208r.toString();
    }
}
