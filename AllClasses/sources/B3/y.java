package B3;

import c5.AbstractC0817e;
import c5.AbstractC0833v;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public final class y extends AbstractC0833v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0817e[] f677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Task f678b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f679c;

    public y(A r12, AbstractC0817e[] r22, Task r32) {
        this.f679c = r12;
        this.f677a = r22;
        this.f678b = r32;
    }

    @Override // c5.AbstractC0833v, c5.AbstractC0817e
    public final void b() {
        if (this.f677a[0] != null) goto L5;
        C3.e r02 = this.f679c.f510a.f926a;
        C0098x r12 = new C0098x(0);
        this.f678b.addOnSuccessListener(r02, r12);
        return;
    L5:
        super.b();
    }

    @Override // c5.AbstractC0833v
    public final AbstractC0817e f() {
        AbstractC0817e[] r02 = this.f677a;
        if (r02[0] == null) goto L5;
        boolean r22 = true;
    L6:
        D5.b.B(r22, "ClientCall used before onOpen() callback", new Object[0]);
        return r02[0];
    L5:
        r22 = false;
        goto L6
    }
}
