package G;

import M0.C0327f;

/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public I.v f2690a;

    /* renamed from: b, reason: collision with root package name */
    public I.v f2691b;

    /* renamed from: c, reason: collision with root package name */
    public int f2692c;

    /* renamed from: d, reason: collision with root package name */
    public Long f2693d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2694e;

    public final void a(S0.B r6) {
        this.f2694e = false;
        I.v r02 = this.f2690a;
        if (r02 == null) goto L5;
        S0.B r03 = (S0.B) r02.f2903c;
    L7:
        if (r6.equals(r03) == false) goto L9;
        return;
    L9:
        C0327f r04 = r6.f6625a;
        String r22 = r04.f3739a;
        I.v r32 = this.f2690a;
        if (r32 == null) goto L12;
        String r33 = ((S0.B) r32.f2903c).f6625a.f3739a;
    L14:
        if (kotlin.jvm.internal.l.c(r22, r33) == false) goto L20;
        I.v r05 = this.f2690a;
        if (r05 == null) goto L40;
        r05.f2903c = r6;
        return;
    L40:
        return;
    L20:
        this.f2690a = new I.v(11, this.f2690a, r6);
        this.f2691b = null;
        int r06 = r04.f3739a.length() + this.f2692c;
        this.f2692c = r06;
        if (r06 <= 100000) goto L41;
        I.v r62 = this.f2690a;
        if (r62 == null) goto L25;
        I.v r07 = (I.v) r62.f2902b;
    L26:
        if (r07 == null) goto L42;
    L28:
        if (r62 == null) goto L32;
        I.v r08 = (I.v) r62.f2902b;
        if (r08 == null) goto L32;
        I.v r09 = (I.v) r08.f2902b;
    L33:
        if (r09 == null) goto L35;
        r62 = (I.v) r62.f2902b;
        goto L28
    L35:
        if (r62 == null) goto L43;
        r62.f2902b = null;
        return;
    L43:
        return;
    L32:
        r09 = null;
        goto L33
    L42:
        return;
    L25:
        r07 = null;
        goto L26
    L41:
        return;
    L12:
        r33 = null;
        goto L14
    L5:
        r03 = null;
        goto L7
    }
}
