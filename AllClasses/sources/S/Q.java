package S;

import s5.InterfaceC1695i;

/* loaded from: classes.dex */
public final class Q implements InterfaceC1695i, F0 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ Q f6392b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Q f6393c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Q f6394d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Q f6395e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Q f6396f = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6397a;

    static {
        f6392b = new Q(0);
        f6393c = new Q(1);
        f6394d = new Q(2);
        f6395e = new Q(3);
        f6396f = new Q(4);
    }

    public /* synthetic */ Q(int r12) {
        this.f6397a = r12;
    }

    public static final void b(Q r9) {
        O5.S r02 = C0494s0.f6548v;
    L3:
        O5.S r03 = C0494s0.f6548v;
        Object r12 = (V.e) r03.getValue();
        Y.b r22 = (Y.b) r12;
        X.c r32 = r22.f7343c;
        Y.a r42 = (Y.a) r32.get(r9);
        if (r42 == null) goto L30;
        boolean r52 = false;
        if (r9 == null) goto L9;
        int r6 = r9.hashCode();
    L10:
        X.n r7 = r32.f7223a;
        X.n r62 = r7.v(r6, r9, 0);
        if (r7 == r62) goto L16;
        if (r62 != null) goto L15;
        r32 = X.c.f7222c;
        goto L16
    L15:
        r32 = new X.c(r62, r32.f7224b - 1);
    L16:
        Z.b r63 = Z.b.f7596a;
        Object r72 = r42.f7338a;
        if (r72 == r63) goto L19;
        r52 = true;
    L19:
        Object r43 = r42.f7339b;
        if (r52 == false) goto L22;
        Object r53 = r32.get(r72);
        kotlin.jvm.internal.l.d(r53);
        r32 = r32.c(r72, new Y.a(((Y.a) r53).f7338a, r43));
    L22:
        if (r43 == r63) goto L24;
        Object r54 = r32.get(r43);
        kotlin.jvm.internal.l.d(r54);
        r32 = r32.c(r43, new Y.a(r72, ((Y.a) r54).f7339b));
    L24:
        if (r72 == r63) goto L26;
        Object r55 = r22.f7341a;
    L27:
        if (r43 == r63) goto L29;
        r72 = r22.f7342b;
    L29:
        r22 = new Y.b(r55, r72, r32);
        goto L30
    L26:
        r55 = r43;
        goto L27
    L9:
        r6 = 0;
    L30:
        if (r12 == r22) goto L36;
        Object r33 = P5.c.f5608b;
        if (r12 != null) goto L35;
        r12 = r33;
    L35:
        if (r03.h(r12, r22) == false) goto L3;
        return;
    }

    @Override // S.F0
    public boolean a(Object r22, Object r32) {
        switch(this.f6397a) {
            case 1: goto L10;
            case 2: goto L6;
            default: goto L5;
        };
    L6:
        if (r22 != r32) goto L8;
        return true;
    L8:
        return false;
    L10:
        return false;
    L5:
        return kotlin.jvm.internal.l.c(r22, r32);
    }

    public String toString() {
        switch(this.f6397a) {
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L5;
            case 4: goto L8;
            case 5: goto L6;
            default: goto L5;
        };
    L6:
        return "Empty";
    L8:
        return "StructuralEqualityPolicy";
    L10:
        return "ReferentialEqualityPolicy";
    L12:
        return "NeverEqualPolicy";
    L5:
        return super.toString();
    }
}
