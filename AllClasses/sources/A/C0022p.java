package A;

import B0.InterfaceC0063m;
import a.AbstractC0552a;
import e0.InterfaceC0993d;
import java.util.List;
import p5.C1554t;

/* renamed from: A.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0022p implements B0.F {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0993d f180a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f181b;

    public C0022p(InterfaceC0993d r12, boolean r22) {
        this.f180a = r12;
        this.f181b = r22;
    }

    @Override // B0.F
    public final /* synthetic */ int c(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.e(this, r12, r22, r32);
    }

    @Override // B0.F
    public final /* synthetic */ int d(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.h(this, r12, r22, r32);
    }

    @Override // B0.F
    public final /* synthetic */ int e(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.k(this, r12, r22, r32);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0022p) == true) goto L8;
        return false;
    L8:
        C0022p r53 = (C0022p) r52;
        InterfaceC0993d r12 = r53.f180a;
        if (kotlin.jvm.internal.l.c(this.f180a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f181b == r53.f181b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f180a.hashCode() * 31;
        if (this.f181b == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // B0.F
    public final B0.G i(B0.H r18, List r19, long r20) {
        boolean r02 = r19.isEmpty();
        C1554t r8 = C1554t.f14915a;
        if (r02 == false) goto L7;
        return r18.i(Y0.a.j(r20), Y0.a.i(r20), r8, C0017k.f146c);
    L7:
        if (this.f181b == false) goto L9;
        long r03 = r20;
    L10:
        boolean r42 = true;
        if (r19.size() != 1) goto L33;
        B0.E r22 = (B0.E) r19.get(0);
        Object r32 = r22.j();
        if ((r32 instanceof C0015i) == false) goto L15;
        C0015i r33 = (C0015i) r32;
    L16:
        if (r33 == null) goto L18;
        boolean r34 = r33.f141t;
    L19:
        if (r34 == true) goto L22;
        B0.O r04 = r22.a(r03);
        int r12 = Math.max(Y0.a.j(r20), r04.f423a);
        int r35 = Math.max(Y0.a.i(r20), r04.f424b);
    L21:
        int r10 = r12;
        int r11 = r35;
        return r18.i(r10, r11, r8, new C0020n(r04, r22, r18, r10, r11, this));
    L22:
        r12 = Y0.a.j(r20);
        r35 = Y0.a.i(r20);
        int r05 = Y0.a.j(r20);
        int r102 = Y0.a.i(r20);
        if (r05 < 0) goto L26;
        if (r102 < 0) goto L26;
    L27:
        if (r42 == false) goto L31;
        r04 = r22.a(AbstractC0552a.E(r05, r05, r102, r102));
        goto L21
    L31:
        v0.c.Y("width(" + r05 + ") and height(" + r102 + ") must be >= 0");
        throw null;
    L26:
        r42 = false;
        goto L27
    L18:
        r34 = false;
        goto L19
    L15:
        r33 = null;
        goto L16
    L33:
        B0.O[] r36 = new B0.O[r19.size()];
        kotlin.jvm.internal.v r103 = new kotlin.jvm.internal.v();
        r103.f12979a = Y0.a.j(r20);
        kotlin.jvm.internal.v r112 = new kotlin.jvm.internal.v();
        r112.f12979a = Y0.a.i(r20);
        int r122 = r19.size();
        int r13 = 0;
        boolean r14 = false;
    L34:
        if (r13 >= r122) goto L46;
        B0.E r15 = (B0.E) r19.get(r13);
        Object r43 = r15.j();
        if ((r43 instanceof C0015i) == false) goto L38;
        C0015i r44 = (C0015i) r43;
    L39:
        if (r44 == null) goto L41;
        boolean r45 = r44.f141t;
    L42:
        if (r45 == true) goto L44;
        B0.O r46 = r15.a(r03);
        r36[r13] = r46;
        r103.f12979a = Math.max(r103.f12979a, r46.f423a);
        r112.f12979a = Math.max(r112.f12979a, r46.f424b);
    L45:
        r13 = r13 + 1;
        goto L34
    L44:
        r14 = true;
        goto L45
    L41:
        r45 = false;
        goto L42
    L38:
        r44 = null;
        goto L39
    L46:
        if (r14 == false) goto L68;
        int r06 = r103.f12979a;
        if (r06 == Integer.MAX_VALUE) goto L50;
        int r47 = r06;
    L51:
        int r52 = r112.f12979a;
        if (r52 == Integer.MAX_VALUE) goto L54;
        int r16 = r52;
    L55:
        long r07 = AbstractC0552a.k(r47, r06, r16, r52);
        int r48 = r19.size();
        int r53 = 0;
    L56:
        if (r53 >= r48) goto L68;
        B0.E r123 = (B0.E) r19.get(r53);
        Object r132 = r123.j();
        if ((r132 instanceof C0015i) == false) goto L60;
        C0015i r133 = (C0015i) r132;
    L61:
        if (r133 == null) goto L63;
        boolean r134 = r133.f141t;
    L64:
        if (r134 == false) goto L66;
        r36[r53] = r123.a(r07);
    L66:
        r53 = r53 + 1;
        goto L56
    L63:
        r134 = false;
        goto L64
    L60:
        r133 = null;
        goto L61
    L54:
        r16 = 0;
        goto L55
    L50:
        r47 = 0;
    L68:
        return r18.i(r103.f12979a, r112.f12979a, r8, new C0021o(r36, r19, r18, r103, r112, this));
    L9:
        r03 = Y0.a.a(r20, 0, 0, 0, 0, 10);
        goto L10
    }

    @Override // B0.F
    public final /* synthetic */ int j(InterfaceC0063m r12, List r22, int r32) {
        return AbstractC0028w.b(this, r12, r22, r32);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f180a + ", propagateMinConstraints=" + this.f181b + ')';
    }
}
