package l5;

import c5.AbstractC0819g;
import c5.j0;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: l5.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1325q extends AbstractC0819g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1326r f13233b;

    public C1325q(C1326r r12) {
        this.f13233b = r12;
    }

    @Override // c5.AbstractC0819g
    public final void m(j0 r42) {
        C1319k r02 = this.f13233b.f13234a;
        boolean r43 = r42.e();
        C1323o r12 = r02.f13211a;
        if (r12.f13229e == null) goto L5;
    L7:
        if (r43 == false) goto L9;
        ((AtomicLong) r02.f13212b.f10032b).getAndIncrement();
        return;
    L9:
        ((AtomicLong) r02.f13212b.f10033c).getAndIncrement();
        return;
    L5:
        if (r12.f13230f != null) goto L7;
    }
}
