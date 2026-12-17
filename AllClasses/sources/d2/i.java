package d2;

/* loaded from: classes.dex */
public final class i extends AbstractC0978a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f11080a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11081b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11082c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11083d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11084e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11085f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final String f11086h;

    /* renamed from: i, reason: collision with root package name */
    public final String f11087i;
    public final String j;

    /* renamed from: k, reason: collision with root package name */
    public final String f11088k;

    /* renamed from: l, reason: collision with root package name */
    public final String f11089l;

    public i(Integer r12, String r22, String r32, String r42, String r52, String r6, String r7, String r8, String r9, String r10, String r11, String r122) {
        this.f11080a = r12;
        this.f11081b = r22;
        this.f11082c = r32;
        this.f11083d = r42;
        this.f11084e = r52;
        this.f11085f = r6;
        this.g = r7;
        this.f11086h = r8;
        this.f11087i = r9;
        this.j = r10;
        this.f11088k = r11;
        this.f11089l = r122;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof AbstractC0978a) == false) goto L94;
        AbstractC0978a r53 = (AbstractC0978a) r52;
        Integer r12 = this.f11080a;
        if (r12 != null) goto L13;
        if (((i) r53).f11080a != null) goto L93;
    L14:
        String r13 = this.f11081b;
        if (r13 != null) goto L20;
        if (((i) r53).f11081b != null) goto L93;
    L21:
        String r14 = this.f11082c;
        if (r14 != null) goto L27;
        if (((i) r53).f11082c != null) goto L93;
    L28:
        String r15 = this.f11083d;
        if (r15 != null) goto L34;
        if (((i) r53).f11083d != null) goto L93;
    L35:
        String r16 = this.f11084e;
        if (r16 != null) goto L41;
        if (((i) r53).f11084e != null) goto L93;
    L42:
        String r17 = this.f11085f;
        if (r17 != null) goto L48;
        if (((i) r53).f11085f != null) goto L93;
    L49:
        String r18 = this.g;
        if (r18 != null) goto L55;
        if (((i) r53).g != null) goto L93;
    L56:
        String r19 = this.f11086h;
        if (r19 != null) goto L62;
        if (((i) r53).f11086h != null) goto L93;
    L63:
        String r110 = this.f11087i;
        if (r110 != null) goto L69;
        if (((i) r53).f11087i != null) goto L93;
    L70:
        String r111 = this.j;
        if (r111 != null) goto L76;
        if (((i) r53).j != null) goto L93;
    L77:
        String r112 = this.f11088k;
        if (r112 != null) goto L83;
        if (((i) r53).f11088k != null) goto L93;
    L84:
        String r113 = this.f11089l;
        if (r113 != null) goto L90;
        if (((i) r53).f11089l != null) goto L93;
        return true;
    L90:
        if (r113.equals(((i) r53).f11089l) == false) goto L93;
        return true;
    L83:
        if (r112.equals(((i) r53).f11088k) == false) goto L93;
    L76:
        if (r111.equals(((i) r53).j) == false) goto L93;
    L69:
        if (r110.equals(((i) r53).f11087i) == false) goto L93;
    L62:
        if (r19.equals(((i) r53).f11086h) == false) goto L93;
    L55:
        if (r18.equals(((i) r53).g) == false) goto L93;
    L48:
        if (r17.equals(((i) r53).f11085f) == false) goto L93;
    L41:
        if (r16.equals(((i) r53).f11084e) == false) goto L93;
    L34:
        if (r15.equals(((i) r53).f11083d) == false) goto L93;
    L27:
        if (r14.equals(((i) r53).f11082c) == false) goto L93;
    L20:
        if (r13.equals(((i) r53).f11081b) == true) goto L21;
    L93:
        return false;
    L13:
        if (r12.equals(((i) r53).f11080a) == false) goto L93;
    L94:
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        Integer r12 = this.f11080a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = (r13 ^ 1000003) * 1000003;
        String r32 = this.f11081b;
        if (r32 != null) goto L9;
        int r33 = 0;
    L10:
        int r15 = (r14 ^ r33) * 1000003;
        String r34 = this.f11082c;
        if (r34 != null) goto L13;
        int r35 = 0;
    L14:
        int r16 = (r15 ^ r35) * 1000003;
        String r36 = this.f11083d;
        if (r36 != null) goto L17;
        int r37 = 0;
    L18:
        int r17 = (r16 ^ r37) * 1000003;
        String r38 = this.f11084e;
        if (r38 != null) goto L21;
        int r39 = 0;
    L22:
        int r18 = (r17 ^ r39) * 1000003;
        String r310 = this.f11085f;
        if (r310 != null) goto L25;
        int r311 = 0;
    L26:
        int r19 = (r18 ^ r311) * 1000003;
        String r312 = this.g;
        if (r312 != null) goto L29;
        int r313 = 0;
    L30:
        int r110 = (r19 ^ r313) * 1000003;
        String r314 = this.f11086h;
        if (r314 != null) goto L33;
        int r315 = 0;
    L34:
        int r111 = (r110 ^ r315) * 1000003;
        String r316 = this.f11087i;
        if (r316 != null) goto L37;
        int r317 = 0;
    L38:
        int r112 = (r111 ^ r317) * 1000003;
        String r318 = this.j;
        if (r318 != null) goto L41;
        int r319 = 0;
    L42:
        int r113 = (r112 ^ r319) * 1000003;
        String r320 = this.f11088k;
        if (r320 != null) goto L45;
        int r321 = 0;
    L46:
        int r114 = (r113 ^ r321) * 1000003;
        String r22 = this.f11089l;
        if (r22 == null) goto L51;
        r02 = r22.hashCode();
    L51:
        return r02 ^ r114;
    L45:
        r321 = r320.hashCode();
        goto L46
    L41:
        r319 = r318.hashCode();
        goto L42
    L37:
        r317 = r316.hashCode();
        goto L38
    L33:
        r315 = r314.hashCode();
        goto L34
    L29:
        r313 = r312.hashCode();
        goto L30
    L25:
        r311 = r310.hashCode();
        goto L26
    L21:
        r39 = r38.hashCode();
        goto L22
    L17:
        r37 = r36.hashCode();
        goto L18
    L13:
        r35 = r34.hashCode();
        goto L14
    L9:
        r33 = r32.hashCode();
        goto L10
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        r02.append(this.f11080a);
        r02.append(", model=");
        r02.append(this.f11081b);
        r02.append(", hardware=");
        r02.append(this.f11082c);
        r02.append(", device=");
        r02.append(this.f11083d);
        r02.append(", product=");
        r02.append(this.f11084e);
        r02.append(", osBuild=");
        r02.append(this.f11085f);
        r02.append(", manufacturer=");
        r02.append(this.g);
        r02.append(", fingerprint=");
        r02.append(this.f11086h);
        r02.append(", locale=");
        r02.append(this.f11087i);
        r02.append(", country=");
        r02.append(this.j);
        r02.append(", mccMnc=");
        r02.append(this.f11088k);
        r02.append(", applicationBuild=");
        return S0.r.u(r02, this.f11089l, "}");
    }
}
