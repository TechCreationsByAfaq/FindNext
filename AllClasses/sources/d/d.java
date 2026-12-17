package D;

import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d extends AbstractC1005p {

    /* renamed from: s, reason: collision with root package name */
    public c f1023s;

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        c r02 = this.f1023s;
        if ((r02 instanceof c) == false) goto L6;
        l.e(r02, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
        r02.f1022a.n(this);
    L6:
        if ((r02 instanceof c) == false) goto L8;
        r02.f1022a.b(this);
    L8:
        this.f1023s = r02;
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        c r02 = this.f1023s;
        if ((r02 instanceof c) == false) goto L6;
        l.e(r02, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
        r02.f1022a.n(this);
        return;
    }
}
