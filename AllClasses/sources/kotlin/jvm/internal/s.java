package kotlin.jvm.internal;

/* loaded from: classes.dex */
public abstract class s extends c implements I5.j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12976a;

    public s(int r10, Class r11, Object r12, String r13, String r14) {
        boolean r15 = false;
        if ((r10 & 1) != 1) goto L5;
        boolean r8 = true;
    L6:
        super(r12, r11, r13, r14, r8);
        if ((r10 & 2) != 2) goto L9;
        r15 = true;
    L9:
        this.f12976a = r15;
        return;
    L5:
        r8 = false;
        goto L6
    }

    public final I5.j b() {
        if (this.f12976a == true) goto L11;
        I5.b r02 = compute();
        if (r02 == this) goto L9;
        return (I5.j) r02;
    L9:
        throw new A5.a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    L11:
        throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
    }

    @Override // kotlin.jvm.internal.c
    public final I5.b compute() {
        if (this.f12976a == false) goto L6;
        return this;
    L6:
        return super.compute();
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof s) == false) goto L19;
        s r53 = (s) r52;
        if (getOwner().equals(r53.getOwner()) == false) goto L17;
        if (getName().equals(r53.getName()) == false) goto L17;
        if (getSignature().equals(r53.getSignature()) == false) goto L17;
        if (l.c(getBoundReceiver(), r53.getBoundReceiver()) == false) goto L17;
        return true;
    L17:
        return false;
    L19:
        if ((r52 instanceof I5.j) == true) goto L21;
        return false;
    L21:
        return r52.equals(compute());
    }

    @Override // kotlin.jvm.internal.c
    public final /* bridge */ /* synthetic */ I5.b getReflected() {
        return b();
    }

    public final int hashCode() {
        int r02 = getOwner().hashCode() * 31;
        int r12 = (getName().hashCode() + r02) * 31;
        return getSignature().hashCode() + r12;
    }

    public final String toString() {
        I5.b r02 = compute();
        if (r02 == this) goto L7;
        return r02.toString();
    L7:
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
