package d;

import f.AbstractC1102c;
import o5.C1514n;

/* renamed from: d.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0966h extends AbstractC1102c {

    /* renamed from: a, reason: collision with root package name */
    public final C0959a f11022a;

    public C0966h(C0959a r12) {
        this.f11022a = r12;
    }

    @Override // f.AbstractC1102c
    public final void a(Object r22) {
        f.h r02 = this.f11022a.f11011a;
        if (r02 == null) goto L5;
        r02.a(r22);
        C1514n r23 = C1514n.f14137a;
    L6:
        if (r23 == null) goto L9;
        return;
    L9:
        throw new IllegalStateException("Launcher has not been initialized");
    L5:
        r23 = null;
        goto L6
    }
}
