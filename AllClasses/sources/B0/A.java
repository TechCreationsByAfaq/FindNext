package B0;

import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.s0;
import D0.t0;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class A implements X {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f394a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f395b;

    public A(B r12, Object r22) {
        this.f394a = r12;
        this.f395b = r22;
    }

    @Override // B0.X
    public final void a() {
        B r02 = this.f394a;
        r02.b();
        D0.F r12 = (D0.F) r02.f405o.remove(this.f395b);
        if (r12 != null) goto L5;
        return;
    L5:
        if (r02.f410t <= 0) goto L12;
        D0.F r22 = r02.f396a;
        int r13 = ((U.a) r22.p()).f6948a.k(r12);
        int r32 = ((U.a) r22.p()).f6948a.f6956c;
        int r42 = r02.f410t;
        if (r13 < (r32 - r42)) goto L10;
        r02.f409s++;
        r02.f410t = r42 - 1;
        int r33 = (((U.a) r22.p()).f6948a.f6956c - r02.f410t) - r02.f409s;
        r22.f1073q = true;
        r22.I(r13, r33, 1);
        r22.f1073q = false;
        r02.a(r33);
        return;
    L10:
        throw new IllegalStateException("Item is not in pre-composed item range");
    L12:
        throw new IllegalStateException("No pre-composed items to dispose");
    }

    @Override // B0.X
    public final int b() {
        D0.F r02 = (D0.F) this.f394a.f405o.get(this.f395b);
        if (r02 != null) goto L7;
        return 0;
    L7:
        return ((U.a) r02.n()).f6948a.f6956c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [A.J] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // B0.X
    public final void c(A.J r13) {
        D0.F r02 = (D0.F) this.f394a.f405o.get(this.f395b);
        if (r02 == null) goto L59;
        D0.Y r03 = r02.f1052B;
        if (r03 == null) goto L81;
        AbstractC1005p r04 = (AbstractC1005p) r03.f1205f;
        if (r04 == null) goto L82;
        AbstractC1005p r05 = r04.f11168a;
        if (r05.f11180r == false) goto L57;
        U.d r12 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r42 = r05.f11173f;
        if (r42 != null) goto L13;
        AbstractC0124f.b(r12, r05);
    L15:
        if (r12.m() == false) goto L83;
        AbstractC1005p r06 = (AbstractC1005p) r12.o(r12.f6956c - 1);
        if ((r06.f11171d & 262144) == 0) goto L56;
        AbstractC1005p r52 = r06;
    L19:
        if (r52 == null) goto L56;
        if ((r52.f11170c & 262144) == 0) goto L55;
        ?? r8 = 0;
        AbstractC0132n r7 = r52;
    L23:
        if (r7 == 0) goto L55;
        if ((r7 instanceof t0) == true) goto L26;
        if ((r7.f11170c & 262144) == 0) goto L54;
        if ((r7 instanceof AbstractC0132n) == false) goto L54;
        AbstractC1005p r9 = r7.f1296t;
        int r10 = 0;
        r7 = r7;
        r8 = r8;
    L40:
        if (r9 == null) goto L52;
        if ((r9.f11170c & 262144) == 0) goto L51;
        r10 = r10 + 1;
        r8 = r8;
        if (r10 != 1) goto L46;
        r7 = r9;
        goto L51
    L46:
        if (r8 != 0) goto L48;
        r8 = new U.d(new AbstractC1005p[16]);
    L48:
        if (r7 == 0) goto L50;
        r8.b(r7);
        r7 = 0;
    L50:
        r8.b(r9);
    L51:
        r9 = r9.f11173f;
        r7 = r7;
        r8 = r8;
        goto L40
    L52:
        if (r10 == 1) goto L23;
    L54:
        r7 = AbstractC0124f.f(r8);
        goto L23
    L26:
        t0 r72 = (t0) r7;
        boolean r92 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode".equals(r72.o());
        s0 r102 = s0.f1314b;
        if (r92 == false) goto L29;
        r13.invoke(r72);
        s0 r73 = r102;
    L31:
        if (r73 == s0.f1315c) goto L84;
        if (r73 == r102) goto L15;
    L84:
        return;
    L29:
        r73 = s0.f1313a;
    L55:
        r52 = r52.f11173f;
    L56:
        AbstractC0124f.b(r12, r06);
        goto L15
    L83:
        return;
    L13:
        r12.b(r42);
        goto L15
    L57:
        D5.b.P("visitSubtreeIf called on an unattached node");
        throw null;
    L82:
        return;
    L81:
        return;
    }

    @Override // B0.X
    public final void d(int r42, long r52) {
        B r02 = this.f394a;
        D0.F r12 = (D0.F) r02.f405o.get(this.f395b);
        if (r12 != null) goto L5;
        return;
    L5:
        if (r12.E() == false) goto L17;
        int r22 = ((U.a) r12.n()).f6948a.f6956c;
        if (r42 < 0) goto L15;
        if (r42 >= r22) goto L15;
        if (r12.F() == true) goto L13;
        D0.F r03 = r02.f396a;
        r03.f1073q = true;
        ((E0.B) D0.I.a(r12)).x((D0.F) ((U.a) r12.n()).get(r42), r52);
        r03.f1073q = false;
        return;
    L13:
        throw new IllegalArgumentException("Pre-measure called on node that is not placed");
    L15:
        throw new IndexOutOfBoundsException("Index (" + r42 + ") is out of bound of [0, " + r22 + ')');
    }
}
