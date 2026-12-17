package kotlin.jvm.internal;

/* loaded from: classes.dex */
public abstract class i extends c implements h, I5.e {
    private final int arity;
    private final int flags;

    public i(int r9, int r10, Class r11, Object r12, String r13, String r14) {
        if ((r10 & 1) != 1) goto L5;
        boolean r7 = true;
    L6:
        super(r12, r11, r13, r14, r7);
        this.arity = r9;
        this.flags = 0;
        return;
    L5:
        r7 = false;
        goto L6
    }

    @Override // kotlin.jvm.internal.c
    public I5.b computeReflected() {
        y.f12982a.getClass();
        return this;
    }

    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof i) == false) goto L23;
        i r53 = (i) r52;
        if (getName().equals(r53.getName()) == false) goto L21;
        if (getSignature().equals(r53.getSignature()) == false) goto L21;
        if (this.flags != r53.flags) goto L21;
        if (this.arity != r53.arity) goto L21;
        if (l.c(getBoundReceiver(), r53.getBoundReceiver()) == false) goto L21;
        if (l.c(getOwner(), r53.getOwner()) == false) goto L21;
        return true;
    L21:
        return false;
    L23:
        if ((r52 instanceof I5.e) == true) goto L25;
        return false;
    L25:
        return r52.equals(compute());
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.jvm.internal.c
    public /* bridge */ /* synthetic */ I5.b getReflected() {
        return getReflected();
    }

    public int hashCode() {
        if (getOwner() != null) goto L5;
        int r02 = 0;
    L6:
        int r12 = (getName().hashCode() + r02) * 31;
        return getSignature().hashCode() + r12;
    L5:
        r02 = getOwner().hashCode() * 31;
        goto L6
    }

    @Override // I5.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // I5.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // I5.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // I5.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // I5.e
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        I5.b r02 = compute();
        if (r02 == this) goto L7;
        return r02.toString();
    L7:
        if ("<init>".equals(getName()) == false) goto L10;
        return "constructor (Kotlin reflection is not available)";
    L10:
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.c
    public I5.e getReflected() {
        I5.b r02 = compute();
        if (r02 == this) goto L7;
        return (I5.e) r02;
    L7:
        throw new A5.a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }
}
