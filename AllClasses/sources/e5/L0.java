package e5;

import c5.AbstractC0816d;
import c5.AbstractC0817e;
import c5.C0815c;
import e.C0988a;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class L0 extends AbstractC0816d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0 f11333d;

    public L0(O0 r12) {
        this.f11333d = r12;
    }

    @Override // c5.AbstractC0816d
    public final AbstractC0817e o(C.G r9, C0815c r10) {
        R0 r02 = this.f11333d.g;
        Logger r12 = R0.f11398g0;
        r02.getClass();
        Executor r13 = r10.f9936b;
        if (r13 != null) goto L5;
        Executor r22 = r02.f11440k;
    L6:
        R0 r03 = this.f11333d.g;
        C0988a r42 = r03.f11433d0;
        if (r03.M == false) goto L10;
        ScheduledExecutorService r04 = null;
    L9:
        ScheduledExecutorService r52 = r04;
        C1076s r7 = new C1076s(r9, r22, r10, r42, r52, this.f11333d.g.f11418P);
        this.f11333d.g.getClass();
        r7.f11788p = this.f11333d.g.f11446q;
        return r7;
    L10:
        r04 = this.f11333d.g.f11439i.f11713a.f11993d;
        goto L9
    L5:
        r22 = r13;
        goto L6
    }
}
