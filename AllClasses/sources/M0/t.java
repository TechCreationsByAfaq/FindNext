package M0;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final long f3787a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f3788b = 0;

    static {
        Y0.n[] r02 = Y0.m.f7364b;
        f3787a = Y0.m.f7365c;
    }

    public static final s a(s r14, int r15, int r16, long r17, X0.p r19, u r20, X0.g r21, int r22, int r23, X0.q r24) {
        int r12 = r15;
        int r25 = r16;
        X0.p r32 = r19;
        u r42 = r20;
        X0.g r52 = r21;
        int r6 = r22;
        int r7 = r23;
        X0.q r8 = r24;
        if (X0.i.a(r15, Integer.MIN_VALUE) == true) goto L9;
        if (X0.i.a(r15, r14.f3779a) == true) goto L9;
        long r122 = r17;
    L41:
        if (K2.h.G(r17) == false) goto L43;
        long r10 = r14.f3781c;
    L44:
        if (r32 != null) goto L47;
        r32 = r14.f3782d;
    L47:
        if (X0.i.a(r15, Integer.MIN_VALUE) == false) goto L51;
        r12 = r14.f3779a;
    L51:
        if (X0.k.a(r25, Integer.MIN_VALUE) == false) goto L54;
        r25 = r14.f3780b;
    L54:
        u r123 = r14.f3783e;
        if (r123 == null) goto L59;
        if (r42 != null) goto L59;
        r42 = r123;
    L59:
        if (r52 != null) goto L61;
        r52 = r14.f3784f;
    L61:
        if (r6 != 0) goto L64;
        r6 = r14.g;
    L64:
        if (X0.d.a(r7, Integer.MIN_VALUE) == false) goto L67;
        r7 = r14.f3785h;
    L67:
        if (r8 != null) goto L70;
        r8 = r14.f3786i;
    L70:
        return new s(r12, r25, r10, r32, r42, r52, r6, r7, r8);
    L43:
        r10 = r122;
    L9:
        if (K2.h.G(r17) == true) goto L13;
        r122 = r17;
        if (Y0.m.a(r122, r14.f3781c) == false) goto L41;
    L14:
        if (r32 == null) goto L18;
        if (r32.equals(r14.f3782d) == false) goto L41;
    L18:
        if (X0.k.a(r25, Integer.MIN_VALUE) == false) goto L20;
    L21:
        if (r42 != null) goto L23;
    L24:
        if (r52 != null) goto L26;
    L27:
        if (r6 == 0) goto L32;
        if (r6 != r14.g) goto L41;
    L32:
        if (X0.d.a(r7, Integer.MIN_VALUE) == false) goto L34;
    L35:
        if (r8 != null) goto L37;
    L39:
        return r14;
    L37:
        if (r8.equals(r14.f3786i) == true) goto L39;
    L34:
        if (X0.d.a(r7, r14.f3785h) == false) goto L41;
    L26:
        if (r52.equals(r14.f3784f) == false) goto L41;
    L23:
        if (r42.equals(r14.f3783e) == false) goto L41;
    L20:
        if (X0.k.a(r25, r14.f3780b) == false) goto L41;
    L13:
        r122 = r17;
        goto L14
    }
}
