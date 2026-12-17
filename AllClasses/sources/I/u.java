package I;

import S0.C0513j;
import S0.InterfaceC0512i;

/* loaded from: classes.dex */
public final class u implements InterfaceC0512i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0512i[] f2900a;

    public u(InterfaceC0512i[] r12) {
        this.f2900a = r12;
    }

    @Override // S0.InterfaceC0512i
    public final void a(C0513j r52) {
        InterfaceC0512i[] r02 = this.f2900a;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02[r22].a(r52);
        r22 = r22 + 1;
        goto L3
    }
}
