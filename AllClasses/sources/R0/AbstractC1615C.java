package r0;

import i0.C1180c;
import n0.InterfaceC1389d;

/* renamed from: r0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1615C {

    /* renamed from: a, reason: collision with root package name */
    public C1180c f15098a;

    public abstract void a(InterfaceC1389d r12);

    public B5.c b() {
        return this.f15098a;
    }

    public final void c() {
        B5.c r02 = b();
        if (r02 == null) goto L6;
        r02.invoke(this);
        return;
    }

    public void d(C1180c r12) {
        this.f15098a = r12;
    }
}
