package E0;

/* renamed from: E0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0178d extends AbstractC0172b {

    /* renamed from: e, reason: collision with root package name */
    public static C0178d f2028e;

    /* renamed from: c, reason: collision with root package name */
    public M0.G f2029c;

    /* renamed from: d, reason: collision with root package name */
    public K0.o f2030d;

    @Override // E0.AbstractC0172b
    public final int[] e(int r6) {
        if (i().length() > 0) goto L6;
        return null;
    L6:
        if (r6 < i().length()) goto L47;
        return null;
    L47:
        K0.o r02 = this.f2030d;     // Catch: IllegalStateException -> L46
        if (r02 == null) goto L44;
        int r03 = Math.round(r02.e().b());     // Catch: IllegalStateException -> L46
        if (r6 > 0) goto L14;
        r6 = 0;
    L14:
        M0.G r22 = this.f2029c;
        if (r22 == null) goto L42;
        int r23 = r22.e(r6);
        M0.G r42 = this.f2029c;
        if (r42 == null) goto L40;
        float r24 = r42.f3703b.d(r23) + r03;
        M0.G r04 = this.f2029c;
        if (r04 == null) goto L38;
        if (r04 != null) goto L22;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L22:
        if (r24 >= r04.f3703b.d(r0.f3766f - 1)) goto L29;
        M0.G r05 = this.f2029c;
        if (r05 == null) goto L27;
        int r06 = r05.f3703b.c(r24);
    L33:
        return h(r6, m(r06 - 1, X0.h.f7269a) + 1);
    L27:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L29:
        M0.G r07 = this.f2029c;
        if (r07 == null) goto L34;
        r06 = r07.f3703b.f3766f;
        goto L33
    L34:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L38:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L40:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L42:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L44:
        kotlin.jvm.internal.l.l("node");     // Catch: IllegalStateException -> L46
        throw null;     // Catch: IllegalStateException -> L46
    L46:
        return null;
    }

    @Override // E0.AbstractC0172b
    public final int[] k(int r6) {
        if (i().length() > 0) goto L5;
        return null;
    L5:
        if (r6 > 0) goto L39;
        return null;
    L39:
        K0.o r02 = this.f2030d;     // Catch: IllegalStateException -> L38
        if (r02 == null) goto L36;
        int r03 = Math.round(r02.e().b());     // Catch: IllegalStateException -> L38
        int r22 = i().length();
        if (r22 > r6) goto L14;
        r6 = r22;
    L14:
        M0.G r23 = this.f2029c;
        if (r23 == null) goto L34;
        int r24 = r23.e(r6);
        M0.G r42 = this.f2029c;
        if (r42 == null) goto L32;
        float r43 = r42.f3703b.d(r24) - r03;
        if (r43 <= 0.0f) goto L25;
        M0.G r04 = this.f2029c;
        if (r04 == null) goto L23;
        int r05 = r04.f3703b.c(r43);
    L27:
        if (r6 != i().length()) goto L31;
        if (r05 >= r24) goto L31;
        r05 = r05 + 1;
    L31:
        return h(m(r05, X0.h.f7270b), r6);
    L23:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L25:
        r05 = 0;
        goto L27
    L32:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L34:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L36:
        kotlin.jvm.internal.l.l("node");     // Catch: IllegalStateException -> L38
        throw null;     // Catch: IllegalStateException -> L38
    L38:
        return null;
    }

    public final int m(int r52, X0.h r6) {
        M0.G r02 = this.f2029c;
        if (r02 == null) goto L21;
        int r03 = r02.h(r52);
        M0.G r32 = this.f2029c;
        if (r32 != null) goto L7;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L7:
        if (r6 == r32.i(r03)) goto L14;
        M0.G r62 = this.f2029c;
        if (r62 != null) goto L23;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L23:
        return r62.h(r52);
    L14:
        if (this.f2029c != null) goto L16;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L16:
        return r6.d(r52, false) - 1;
    L21:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    }
}
