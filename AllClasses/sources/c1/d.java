package c1;

import A.AbstractC0028w;
import A.B;
import B0.E;
import B0.F;
import B0.G;
import B0.H;
import B0.InterfaceC0063m;
import B0.O;
import B0.S;
import java.util.ArrayList;
import java.util.List;
import p5.AbstractC1546l;
import p5.C1554t;

/* loaded from: classes.dex */
public final class d implements F {

    /* renamed from: b, reason: collision with root package name */
    public static final d f9752b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final d f9753c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9754a;

    static {
        f9752b = new d(0);
        f9753c = new d(1);
    }

    public /* synthetic */ d(int r12) {
        this.f9754a = r12;
    }

    @Override // B0.F
    public final /* synthetic */ int c(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f9754a;
        return AbstractC0028w.e(this, r22, r32, r42);
    }

    @Override // B0.F
    public final /* synthetic */ int d(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f9754a;
        return AbstractC0028w.h(this, r22, r32, r42);
    }

    @Override // B0.F
    public final /* synthetic */ int e(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f9754a;
        return AbstractC0028w.k(this, r22, r32, r42);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // B0.F
    public final G i(H r10, List r11, long r12) {
        switch(this.f9754a) {
            case 0: goto L23;
            default: goto L4;
        };
    L4:
        int r02 = r11.size();
        C1554t r13 = C1554t.f14915a;
        int r22 = 0;
        if (r02 == 0) goto L22;
        if (r02 == 1) goto L20;
        ArrayList r03 = new ArrayList(r11.size());
        int r32 = r11.size();
        int r42 = 0;
    L9:
        if (r42 >= r32) goto L11;
        r03.add(((E) r11.get(r42)).a(r12));
        r42 = r42 + 1;
        goto L9
    L11:
        int r112 = AbstractC1546l.d0(r03);
        if (r112 < 0) goto L18;
        int r122 = 0;
        int r132 = 0;
    L14:
        O r33 = (O) r03.get(r22);
        r122 = Math.max(r122, r33.f423a);
        r132 = Math.max(r132, r33.f424b);
        if (r22 == r112) goto L17;
        r22 = r22 + 1;
        goto L14
    L17:
        r22 = r122;
    L63:
        return r10.i(r22, r132, r13, new S(3, r03));
    L18:
        r132 = 0;
        goto L63
    L20:
        O r113 = ((E) r11.get(0)).a(r12);
        return r10.i(r113.f423a, r113.f424b, r13, new B(r113, 7));
    L22:
        return r10.i(0, 0, r13, C0784b.f9745f);
    L23:
        ArrayList r04 = new ArrayList(r11.size());
        int r14 = r11.size();
        int r34 = 0;
    L24:
        if (r34 >= r14) goto L26;
        r04.add(((E) r11.get(r34)).a(r12));
        r34 = r34 + 1;
        goto L24
    L26:
        int r15 = 1;
        O r35 = null;
        if (r04.isEmpty() == false) goto L29;
        Object r114 = null;
    L37:
        O r115 = (O) r114;
        if (r115 == null) goto L40;
        int r116 = r115.f423a;
    L42:
        if (r04.isEmpty() == true) goto L52;
        ?? r23 = r04.get(0);
        int r36 = ((O) r23).f424b;
        int r43 = AbstractC1546l.d0(r04);
        boolean r24 = r23;
        if (1 > r43) goto L51;
    L46:
        Object r52 = r04.get(r15);
        int r6 = ((O) r52).f424b;
        r23 = r24;
        if (r36 >= r6) goto L49;
        r23 = r52;
        r36 = r6;
    L49:
        if (r15 == r43) goto L51;
        r15 = r15 + 1;
        r24 = r23;
    L51:
        r35 = r23;
    L52:
        O r37 = r35;
        if (r37 == null) goto L55;
        int r123 = r37.f424b;
    L57:
        return r10.i(r116, r123, C1554t.f14915a, new S(2, r04));
    L55:
        r123 = Y0.a.i(r12);
        goto L57
    L40:
        r116 = Y0.a.j(r12);
        goto L42
    L29:
        r114 = r04.get(0);
        int r44 = ((O) r114).f423a;
        int r53 = AbstractC1546l.d0(r04);
        if (1 > r53) goto L37;
        int r62 = 1;
    L32:
        Object r7 = r04.get(r62);
        int r8 = ((O) r7).f423a;
        if (r44 >= r8) goto L35;
        r114 = r7;
        r44 = r8;
    L35:
        if (r62 == r53) goto L37;
        r62 = r62 + 1;
        goto L32
    }

    @Override // B0.F
    public final /* synthetic */ int j(InterfaceC0063m r22, List r32, int r42) {
        int r02 = this.f9754a;
        return AbstractC0028w.b(this, r22, r32, r42);
    }
}
