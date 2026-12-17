package A;

/* renamed from: A.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0007c implements InterfaceC0009d, InterfaceC0012f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f109a;

    /* renamed from: b, reason: collision with root package name */
    public final float f110b;

    public C0007c(int r12) {
        this.f109a = r12;
        switch(r12) {
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        this.f110b = 0;
        return;
    L6:
        this.f110b = 0;
        return;
    L8:
        this.f110b = 0;
        return;
    L10:
        this.f110b = 0;
    }

    @Override // A.InterfaceC0009d, A.InterfaceC0012f
    public final float a() {
        switch(this.f109a) {
            case 0: goto L11;
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L5:
        return this.f110b;
    L7:
        return this.f110b;
    L9:
        return this.f110b;
    L11:
        return this.f110b;
    }

    @Override // A.InterfaceC0009d
    public final void b(Y0.b r12, int r22, int[] r32, Y0.k r42, int[] r52) {
        switch(this.f109a) {
            case 0: goto L20;
            case 1: goto L15;
            case 2: goto L10;
            default: goto L5;
        };
    L5:
        if (r42 != Y0.k.f7360a) goto L7;
        AbstractC0014h.f(r22, r32, r52, false);
        return;
    L7:
        AbstractC0014h.f(r22, r32, r52, true);
        return;
    L10:
        if (r42 != Y0.k.f7360a) goto L12;
        AbstractC0014h.e(r22, r32, r52, false);
        return;
    L12:
        AbstractC0014h.e(r22, r32, r52, true);
        return;
    L15:
        if (r42 != Y0.k.f7360a) goto L17;
        AbstractC0014h.d(r22, r32, r52, false);
        return;
    L17:
        AbstractC0014h.d(r22, r32, r52, true);
        return;
    L20:
        if (r42 != Y0.k.f7360a) goto L22;
        AbstractC0014h.a(r22, r32, r52, false);
        return;
    L22:
        AbstractC0014h.a(r22, r32, r52, true);
    }

    @Override // A.InterfaceC0012f
    public final void c(int r12, B0.H r22, int[] r32, int[] r42) {
        switch(this.f109a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        AbstractC0014h.f(r12, r32, r42, false);
        return;
    L6:
        AbstractC0014h.e(r12, r32, r42, false);
        return;
    L8:
        AbstractC0014h.d(r12, r32, r42, false);
        return;
    L10:
        AbstractC0014h.a(r12, r32, r42, false);
    }

    public final String toString() {
        switch(this.f109a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        return "Arrangement#SpaceEvenly";
    L6:
        return "Arrangement#SpaceBetween";
    L8:
        return "Arrangement#SpaceAround";
    L10:
        return "Arrangement#Center";
    }
}
