package B;

import B0.X;
import B0.Z;
import android.os.Trace;
import java.util.List;
import p5.C1553s;

/* loaded from: classes.dex */
public final class N implements y {

    /* renamed from: a, reason: collision with root package name */
    public final int f306a;

    /* renamed from: b, reason: collision with root package name */
    public final long f307b;

    /* renamed from: c, reason: collision with root package name */
    public final P f308c;

    /* renamed from: d, reason: collision with root package name */
    public X f309d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f310e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f311f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f312l;

    /* renamed from: m, reason: collision with root package name */
    public M f313m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f314n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ O f315o;

    public N(O r12, int r22, long r32, P r52) {
        this.f315o = r12;
        this.f306a = r22;
        this.f307b = r32;
        this.f308c = r52;
    }

    @Override // B.y
    public final void a() {
        this.f314n = true;
    }

    public final boolean b(C0032a r16) {
        if (c() == true) goto L5;
        return false;
    L5:
        ((C.A) ((C0047p) this.f315o.f318b).f362b.invoke()).getClass();
        if (this.f309d == null) goto L8;
        boolean r02 = true;
    L9:
        P r8 = this.f308c;
        if (r02 == true) goto L29;
        long r9 = r8.f321a;
        long r11 = r16.a();
        if (this.f314n == false) goto L16;
        if (r11 <= 0) goto L16;
    L17:
        long r92 = System.nanoTime();
        Trace.beginSection("compose:lazy:prefetch:compose");
        d();     // Catch: Throwable -> L24
        Trace.endSection();
        long r112 = System.nanoTime() - r92;
        long r93 = r8.f321a;
        if (r93 == 0) goto L23;
        long r13 = 4;
        r112 = (r112 / r13) + ((r93 / r13) * 3);
    L23:
        r8.f321a = r112;
    L24:
        th = move-exception;
        Trace.endSection();
        throw th;
    L16:
        if (r9 < r11) goto L17;
        return true;
    L29:
        if (this.f314n == true) goto L90;
        if (this.f312l == false) goto L33;
    L54:
        M r03 = this.f313m;
        if (r03 == null) goto L90;
        List[] r6 = (List[]) r03.f304d;
        int r7 = r03.f301a;
        List r94 = (List) r03.f303c;
        if (r7 >= r94.size()) goto L90;
        if (((N) r03.f305e).f311f == true) goto L87;
        Trace.beginSection("compose:lazy:prefetch:nested");
    L117:
        if (r03.f301a >= r94.size()) goto L83;
        if (r6[r03.f301a] == null) goto L68;
    L73:
        List r72 = r6[r03.f301a];     // Catch: Throwable -> L71
        kotlin.jvm.internal.l.d(r72);     // Catch: Throwable -> L71
    L75:
        if (r03.f302b >= r72.size()) goto L81;
        if (((N) r72.get(r03.f302b)).b(r16) == true) goto L69;
        r03.f302b++;
    L69:
        Trace.endSection();
        return true;
    L81:
        r03.f302b = 0;     // Catch: Throwable -> L71
        r03.f301a++;
        goto L117
    L68:
        if (r16.a() <= 0) goto L69;
        int r73 = r03.f301a;     // Catch: Throwable -> L71
        ((z) r94.get(r73)).getClass();     // Catch: Throwable -> L71
        r6[r73] = C1553s.f14914a;     // Catch: Throwable -> L71
        goto L73
    L83:
        Trace.endSection();
    L71:
        th = move-exception;
        Trace.endSection();
        throw th;
    L87:
        throw new IllegalStateException("Should not execute nested prefetch on canceled request");
    L33:
        if (r16.a() <= 0) goto L53;
        Trace.beginSection("compose:lazy:prefetch:resolve-nested");
        X r04 = this.f309d;     // Catch: Throwable -> L47
        if (r04 == null) goto L50;
        kotlin.jvm.internal.x r62 = new kotlin.jvm.internal.x();     // Catch: Throwable -> L47
        r04.c(new A.J(r62, 2));     // Catch: Throwable -> L47
        List r05 = (List) r62.f12981a;     // Catch: Throwable -> L47
        if (r05 == null) goto L44;
        M r63 = new M();     // Catch: Throwable -> L47
        r63.f305e = this;     // Catch: Throwable -> L47
        r63.f303c = r05;     // Catch: Throwable -> L47
        r63.f304d = new List[r05.size()];     // Catch: Throwable -> L47
        if (r05.isEmpty() == true) goto L43;
    L45:
        this.f313m = r63;     // Catch: Throwable -> L47
        this.f312l = true;     // Catch: Throwable -> L47
        Trace.endSection();
        goto L54
    L43:
        throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");     // Catch: Throwable -> L47
    L44:
        r63 = null;
        goto L45
    L50:
        throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        Trace.endSection();
        throw th;
    L53:
        return true;
    L90:
        if (this.f310e == true) goto L114;
        long r64 = this.f307b;
        int r06 = (int) (3 & r64);
        int r07 = (((r06 & 2) >> 1) * 3) + ((r06 & 1) << 1);
        if (((((int) (r64 >> 33)) & ((1 << (r07 + 13)) - 1)) - 1) == 0) goto L114;
        if (((((1 << (18 - r07)) - 1) & ((int) (r64 >> (r07 + 46)))) - 1) == 0) goto L114;
        long r95 = r8.f322b;
        long r113 = r16.a();
        if (this.f314n == false) goto L102;
        if (r113 <= 0) goto L102;
    L103:
        long r96 = System.nanoTime();
        Trace.beginSection("compose:lazy:prefetch:measure");
        e(r64);     // Catch: Throwable -> L110
        Trace.endSection();
        long r65 = System.nanoTime() - r96;
        long r97 = r8.f322b;
        if (r97 == 0) goto L109;
        long r32 = 4;
        r65 = (r65 / r32) + ((r97 / r32) * 3);
    L109:
        r8.f322b = r65;
    L110:
        th = move-exception;
        Trace.endSection();
        throw th;
    L102:
        if (r95 < r113) goto L103;
        return true;
    L114:
        return false;
    L8:
        r02 = false;
        goto L9
    }

    public final boolean c() {
        if (this.f311f == true) goto L8;
        int r02 = ((C.A) ((C0047p) this.f315o.f318b).f362b.invoke()).c();
        int r12 = this.f306a;
        if (r12 < 0) goto L8;
        if (r12 >= r02) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // B.y
    public final void cancel() {
        if (this.f311f == true) goto L9;
        this.f311f = true;
        X r02 = this.f309d;
        if (r02 == null) goto L7;
        r02.a();
    L7:
        this.f309d = null;
        return;
    }

    public final void d() {
        if (c() == false) goto L11;
        if (this.f309d != null) goto L9;
        O r02 = this.f315o;
        C.A r12 = (C.A) ((C0047p) r02.f318b).f362b.invoke();
        int r22 = this.f306a;
        Object r13 = r12.d(r22);
        B5.e r23 = ((C0047p) r02.f318b).a(r22, r13);
        this.f309d = ((Z) r02.f319c).a().d(r13, r23);
        return;
    L9:
        throw new IllegalArgumentException("Request was already composed!");
    L11:
        throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
    }

    public final void e(long r42) {
        if (this.f311f == true) goto L17;
        if (this.f310e == true) goto L15;
        this.f310e = true;
        X r02 = this.f309d;
        if (r02 == null) goto L13;
        int r12 = r02.b();
        int r22 = 0;
    L9:
        if (r22 >= r12) goto L11;
        r02.d(r22, r42);
        r22 = r22 + 1;
        goto L9
    L11:
        return;
    L13:
        throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
    L15:
        throw new IllegalArgumentException("Request was already measured!");
    L17:
        throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("HandleAndRequestImpl { index = ");
        r02.append(this.f306a);
        r02.append(", constraints = ");
        r02.append(Y0.a.k(this.f307b));
        r02.append(", isComposed = ");
        if (this.f309d == null) goto L5;
        boolean r12 = true;
    L6:
        r02.append(r12);
        r02.append(", isMeasured = ");
        r02.append(this.f310e);
        r02.append(", isCanceled = ");
        r02.append(this.f311f);
        r02.append(" }");
        return r02.toString();
    L5:
        r12 = false;
        goto L6
    }
}
