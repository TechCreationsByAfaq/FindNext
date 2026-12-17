package D0;

import e0.InterfaceC1004o;
import o5.C1514n;

/* renamed from: D0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0120b extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1209a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0121c f1210b;

    public /* synthetic */ C0120b(C0121c r12, int r22) {
        this.f1209a = r22;
        this.f1210b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1209a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C0121c r02 = this.f1210b;
        InterfaceC1004o r12 = r02.f1218s;
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
        ((A.Y) r12).j(r02);
        return C1514n.f14137a;
    L6:
        this.f1210b.w0();
        return C1514n.f14137a;
    }
}
