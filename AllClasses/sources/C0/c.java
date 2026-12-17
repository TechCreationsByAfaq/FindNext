package C0;

import A.Y;
import B.J;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.C0121c;
import D0.F;
import E0.B;
import e0.AbstractC1005p;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final B f882a;

    /* renamed from: b, reason: collision with root package name */
    public final U.d f883b;

    /* renamed from: c, reason: collision with root package name */
    public final U.d f884c;

    /* renamed from: d, reason: collision with root package name */
    public final U.d f885d;

    /* renamed from: e, reason: collision with root package name */
    public final U.d f886e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f887f;

    public c(B r32) {
        this.f882a = r32;
        this.f883b = new U.d(new C0121c[16]);
        this.f884c = new U.d(new g[16]);
        this.f885d = new U.d(new F[16]);
        this.f886e = new U.d(new g[16]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void b(AbstractC1005p r10, g r11, HashSet r12) {
        AbstractC1005p r102 = r10.f11168a;
        if (r102.f11180r == false) goto L53;
        U.d r02 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r32 = r102.f11173f;
        if (r32 != null) goto L7;
        AbstractC0124f.b(r02, r102);
    L9:
        if (r02.m() == false) goto L52;
        AbstractC1005p r103 = (AbstractC1005p) r02.o(r02.f6956c - 1);
        if ((r103.f11171d & 32) == 0) goto L51;
        AbstractC1005p r42 = r103;
    L13:
        if (r42 == null) goto L51;
        if ((r42.f11170c & 32) == 0) goto L50;
        ?? r6 = 0;
        AbstractC0132n r52 = r42;
    L17:
        if (r52 == 0) goto L50;
        if ((r52 instanceof d) == true) goto L20;
        if ((r52.f11170c & 32) == 0) goto L49;
        if ((r52 instanceof AbstractC0132n) == false) goto L49;
        AbstractC1005p r7 = r52.f1296t;
        int r8 = 0;
        r52 = r52;
        r6 = r6;
    L35:
        if (r7 == null) goto L47;
        if ((r7.f11170c & 32) == 0) goto L46;
        r8 = r8 + 1;
        r6 = r6;
        if (r8 != 1) goto L41;
        r52 = r7;
        goto L46
    L41:
        if (r6 != 0) goto L43;
        r6 = new U.d(new AbstractC1005p[16]);
    L43:
        if (r52 == 0) goto L45;
        r6.b(r52);
        r52 = 0;
    L45:
        r6.b(r7);
    L46:
        r7 = r7.f11173f;
        r52 = r52;
        r6 = r6;
        goto L35
    L47:
        if (r8 == 1) goto L17;
    L49:
        r52 = AbstractC0124f.f(r6);
        goto L17
    L20:
        d r53 = (d) r52;
        if ((r53 instanceof C0121c) == false) goto L28;
        C0121c r72 = (C0121c) r53;
        if ((r72.f1218s instanceof Y) == false) goto L28;
        if (r72.f1220u.contains(r11) == false) goto L28;
        r12.add(r53);
    L28:
        if (r53.j().A(r11) == false) goto L49;
    L50:
        r42 = r42.f11173f;
    L51:
        AbstractC0124f.b(r02, r103);
        goto L9
    L52:
        return;
    L7:
        r02.b(r32);
        goto L9
    L53:
        D5.b.P("visitSubtreeIf called on an unattached node");
        throw null;
    }

    public final void a() {
        if (this.f887f == true) goto L8;
        this.f887f = true;
        J r02 = new J(this, 4);
        U.d r12 = this.f882a.f1782v0;
        if (r12.i(r02) == true) goto L9;
        r12.b(r02);
        return;
    L9:
        return;
    }
}
