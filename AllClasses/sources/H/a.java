package H;

import B5.e;
import K2.h;
import java.util.List;
import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x.Q0;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1926o;
import x0.C1927p;
import x0.EnumC1919h;
import x0.y;

/* loaded from: classes.dex */
public final class a extends AbstractC1788h implements e {

    /* renamed from: b, reason: collision with root package name */
    public C1927p f2748b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC1919h f2749c;

    /* renamed from: d, reason: collision with root package name */
    public int f2750d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f2752f;

    public a(c r12, InterfaceC1690d r22) {
        this.f2752f = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        a r02 = new a(this.f2752f, r42);
        r02.f2751e = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((a) create((y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c6 -> B:41:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0156 -> B:69:0x0159). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r19) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f2750d;
        c r32 = this.f2752f;
        C1514n r42 = C1514n.f14137a;
        EnumC1919h r52 = EnumC1919h.f16738a;
        int r7 = 2;
        if (r22 == 0) goto L12;
        if (r22 == 1) goto L11;
        if (r22 == 2) goto L10;
        if (r22 != 3) goto L9;
        C1927p r23 = this.f2748b;
        y r33 = (y) this.f2751e;
        h.R(r19);
        Object r6 = r19;
    L69:
        ?? r62 = ((C1918g) r6).f16734a;
        int r9 = r62.size();
        int r10 = 0;
    L70:
        if (r10 >= r9) goto L79;
        Object r11 = r62.get(r10);
        C1927p r122 = (C1927p) r11;
        if (r122.b() == true) goto L78;
        if (C1926o.a(r122.f16748a, r23.f16748a) == false) goto L78;
        if (r122.f16751d == false) goto L78;
    L80:
        C1927p r112 = (C1927p) r11;
        if (r112 != null) goto L83;
        return r42;
    L83:
        r112.a();
    L66:
        this.f2751e = r33;
        this.f2748b = r23;
        this.f2749c = null;
        this.f2750d = 3;
        r6 = r33.a(r52, this);
        if (r6 != r12) goto L69;
        return r12;
    L78:
        r10 = r10 + 1;
        goto L70
    L79:
        r11 = null;
        goto L80
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        EnumC1919h r24 = this.f2749c;
        C1927p r63 = this.f2748b;
        y r113 = (y) this.f2751e;
        h.R(r19);
        Object r8 = r19;
    L41:
        ?? r82 = ((C1918g) r8).f16734a;
        int r92 = r82.size();
        int r123 = 0;
        List r83 = r82;
    L42:
        if (r123 >= r92) goto L52;
        Object r13 = r83.get(r123);
        C1927p r14 = (C1927p) r13;
        List r16 = r83;
        if (r14.b() == true) goto L50;
        y r192 = r113;
        if (C1926o.a(r14.f16748a, r63.f16748a) == false) goto L51;
        if (r14.f16751d == false) goto L51;
    L53:
        C1927p r132 = (C1927p) r13;
        if (r132 != null) goto L57;
    L58:
        r132 = null;
    L61:
        if (r132 != null) goto L63;
    L84:
        return r42;
    L63:
        if (((Boolean) r32.f2756u.invoke()).booleanValue() == false) goto L84;
        r132.a();
        r33 = r192;
        r23 = r63;
        goto L66
    L57:
        if ((r132.f16749b - r63.f16749b) >= r192.d().c()) goto L58;
        if (C1243c.c(C1243c.h(r132.f16750c, r63.f16750c)) > r192.d().e()) goto L61;
        r113 = r192;
        r7 = 2;
    L38:
        this.f2751e = r113;
        this.f2748b = r63;
        this.f2749c = r24;
        this.f2750d = r7;
        r8 = r113.a(r24, this);
        if (r8 != r12) goto L41;
        return r12;
    L51:
        r123 = r123 + 1;
        r113 = r192;
        r83 = r16;
        goto L42
    L50:
        r192 = r113;
        goto L51
    L52:
        r192 = r113;
        r13 = null;
        goto L53
    L11:
        y r25 = (y) this.f2751e;
        h.R(r19);
        Object r114 = r19;
    L15:
        C1927p r115 = (C1927p) r114;
        if (AbstractC1925n.e(r115.f16755i, 3) == false) goto L18;
    L21:
        long r124 = r115.f16750c;
        if (C1243c.d(r124) >= 0.0f) goto L24;
    L30:
        boolean r64 = false;
    L32:
        if (r32.f2757v == true) goto L36;
        if (r64 == true) goto L36;
        EnumC1919h r65 = EnumC1919h.f16739b;
    L37:
        r113 = r25;
        r24 = r65;
        r63 = r115;
    L36:
        r65 = r52;
        goto L37
    L24:
        if (C1243c.d(r124) >= ((int) (r25.f16790e.f16705A >> 32))) goto L30;
        if (C1243c.e(r124) < 0.0f) goto L30;
        if (C1243c.e(r124) >= ((int) (r25.f16790e.f16705A & 4294967295L))) goto L30;
        r64 = true;
        goto L32
    L18:
        if (AbstractC1925n.e(r115.f16755i, 4) == true) goto L21;
        return r42;
    L12:
        h.R(r19);
        r25 = (y) this.f2751e;
        this.f2751e = r25;
        this.f2750d = 1;
        r114 = Q0.b(r25, true, r52, this);
        if (r114 != r12) goto L15;
        return r12;
    }
}
