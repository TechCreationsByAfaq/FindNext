package u;

/* loaded from: classes.dex */
public final class a0 implements InterfaceC1755h {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f15684a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f15685b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15686c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15687d;

    /* renamed from: e, reason: collision with root package name */
    public final r f15688e;

    /* renamed from: f, reason: collision with root package name */
    public final r f15689f;
    public final r g;

    /* renamed from: h, reason: collision with root package name */
    public long f15690h;

    /* renamed from: i, reason: collision with root package name */
    public r f15691i;

    public a0(InterfaceC1759l r12, m0 r22, Object r32, Object r42, r r52) {
        this.f15684a = r12.a(r22);
        this.f15685b = r22;
        this.f15686c = r42;
        this.f15687d = r32;
        this.f15688e = (r) r22.f15795a.invoke(r32);
        B5.c r13 = r22.f15795a;
        this.f15689f = (r) r13.invoke(r42);
        if (r52 == null) goto L5;
        r r14 = AbstractC1751d.h(r52);
    L6:
        this.g = r14;
        this.f15690h = -1;
        return;
    L5:
        r14 = ((r) r13.invoke(r32)).c();
        goto L6
    }

    @Override // u.InterfaceC1755h
    public final boolean b() {
        return this.f15684a.b();
    }

    @Override // u.InterfaceC1755h
    public final Object c(long r8) {
        if (AbstractC1756i.a(this, r8) == true) goto L13;
        r r02 = this.f15684a.g(r8, this.f15688e, this.f15689f, this.g);
        int r12 = r02.b();
        int r22 = 0;
    L5:
        if (r22 >= r12) goto L16;
        if (Float.isNaN(r02.a(r22)) == true) goto L10;
        r22 = r22 + 1;
        goto L5
    L10:
        throw new IllegalStateException("AnimationVector cannot contain a NaN. " + r02 + ". Animation: " + this + ", playTimeNanos: " + r8);
    L16:
        return this.f15685b.f15796b.invoke(r02);
    L13:
        return this.f15686c;
    }

    @Override // u.InterfaceC1755h
    public final long d() {
        if (this.f15690h >= 0) goto L6;
        r r02 = this.f15689f;
        this.f15690h = this.f15684a.m(this.f15688e, r02, this.g);
    L6:
        return this.f15690h;
    }

    @Override // u.InterfaceC1755h
    public final m0 e() {
        return this.f15685b;
    }

    @Override // u.InterfaceC1755h
    public final Object f() {
        return this.f15686c;
    }

    @Override // u.InterfaceC1755h
    public final r g(long r8) {
        if (AbstractC1756i.a(this, r8) == true) goto L5;
        r r52 = this.f15689f;
        return this.f15684a.p(r8, this.f15688e, r52, this.g);
    L5:
        r r82 = this.f15691i;
        if (r82 != null) goto L10;
        r r83 = this.f15688e;
        r r9 = this.f15689f;
        r r02 = this.g;
        r r84 = this.f15684a.r(r83, r9, r02);
        this.f15691i = r84;
        return r84;
    L10:
        return r82;
    }

    @Override // u.InterfaceC1755h
    public final /* synthetic */ boolean h(long r12) {
        return AbstractC1756i.a(this, r12);
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f15687d + " -> " + this.f15686c + ",initial velocity: " + this.g + ", duration: " + (d() / 1000000) + " ms,animationSpec: " + this.f15684a;
    }
}
