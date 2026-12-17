package C;

import S.Q0;

/* renamed from: C.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0108j extends kotlin.jvm.internal.s implements I5.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f824b;

    public /* synthetic */ C0108j(int r7, int r8, Class r9, Object r10, String r11, String r12) {
        this.f824b = r8;
        super(r7, r9, r10, r11, r12);
    }

    @Override // kotlin.jvm.internal.c
    public final I5.b computeReflected() {
        kotlin.jvm.internal.y.f12982a.getClass();
        return this;
    }

    @Override // I5.g
    public final Object get() {
        switch(this.f824b) {
            case 0: goto L9;
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return this.receiver.getClass().getSimpleName();
    L7:
        return ((Q0) this.receiver).getValue();
    L9:
        return ((Q0) this.receiver).getValue();
    }

    @Override // B5.a
    public final Object invoke() {
        return get();
    }
}
