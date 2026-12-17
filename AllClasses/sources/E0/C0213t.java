package E0;

/* renamed from: E0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0213t extends kotlin.jvm.internal.o implements I5.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2120b;

    public /* synthetic */ C0213t(int r7, int r8, Class r9, Object r10, String r11, String r12) {
        this.f2120b = r8;
        super(r7, r9, r10, r11, r12);
    }

    @Override // kotlin.jvm.internal.c
    public final I5.b computeReflected() {
        kotlin.jvm.internal.y.f12982a.getClass();
        return this;
    }

    @Override // I5.g
    public final Object get() {
        switch(this.f2120b) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((S.X) this.receiver).getValue();
    L7:
        return ((B) this.receiver).getLayoutDirection();
    }

    @Override // B5.a
    public final Object invoke() {
        return get();
    }
}
