package G;

import A.C0016j;
import S.C0459a0;
import S.C0464d;
import S.C0467e0;
import b0.AbstractC0726n;
import d4.AbstractC0984a;
import k0.C1244d;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class w0 {

    /* renamed from: f, reason: collision with root package name */
    public static final I.v f2661f = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0459a0 f2662a;

    /* renamed from: b, reason: collision with root package name */
    public final C0459a0 f2663b;

    /* renamed from: c, reason: collision with root package name */
    public C1244d f2664c;

    /* renamed from: d, reason: collision with root package name */
    public long f2665d;

    /* renamed from: e, reason: collision with root package name */
    public final C0467e0 f2666e;

    static {
        v0 r02 = v0.f2651a;
        C0236h r12 = C0236h.f2484r;
        C0016j r22 = new C0016j(r02);
        kotlin.jvm.internal.A.d(1, r12);
        I.v r03 = AbstractC0726n.f9462a;
        f2661f = new I.v(27, r22, r12);
    }

    public w0(EnumC1865P r32, float r42) {
        this.f2662a = C0464d.K(r42);
        this.f2663b = C0464d.K(0.0f);
        this.f2664c = C1244d.f12874e;
        this.f2665d = M0.I.f3712b;
        this.f2666e = C0464d.M(r32, S.Q.f6396f);
    }

    public final void a(EnumC1865P r8, C1244d r9, int r10, int r11) {
        float r112 = r11 - r10;
        this.f2663b.g(r112);
        C1244d r02 = this.f2664c;
        float r12 = r02.f12875a;
        float r22 = r9.f12875a;
        C0459a0 r32 = this.f2662a;
        float r52 = r9.f12876b;
        if (r22 != r12) goto L8;
        if (r52 != r02.f12876b) goto L8;
    L30:
        r32.g(AbstractC0984a.v(r32.f(), 0.0f, r112));
        return;
    L8:
        if (r8 != EnumC1865P.f16471a) goto L10;
        boolean r82 = true;
    L11:
        if (r82 == false) goto L13;
        r22 = r52;
    L13:
        if (r82 == false) goto L15;
        float r83 = r9.f12878d;
    L16:
        float r03 = r32.f();
        float r102 = r10;
        float r13 = r03 + r102;
        if (r83 <= r13) goto L20;
    L18:
        float r84 = r83 - r13;
    L29:
        r32.g(r32.f() + r84);
        this.f2664c = r9;
        goto L30
    L20:
        if (r22 < r03) goto L22;
    L24:
        if (r22 < r03) goto L26;
    L28:
        r84 = 0.0f;
        goto L29
    L26:
        if ((r83 - r22) > r102) goto L28;
        r84 = r22 - r03;
        goto L29
    L22:
        if ((r83 - r22) <= r102) goto L24;
    L15:
        r83 = r9.f12877c;
        goto L16
    L10:
        r82 = false;
        goto L11
    }
}
