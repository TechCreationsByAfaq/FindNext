package androidx.lifecycle;

import B3.RunnableC0078c;
import android.os.Looper;
import java.util.Map;
import p.C1516a;
import q.C1563c;
import q.C1564d;
import q.C1566f;

/* loaded from: classes.dex */
public class A {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f9308k = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f9309a;

    /* renamed from: b, reason: collision with root package name */
    public final C1566f f9310b;

    /* renamed from: c, reason: collision with root package name */
    public int f9311c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9312d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f9313e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f9314f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9315h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9316i;
    public final RunnableC0078c j;

    static {
        f9308k = new Object();
    }

    public A() {
        this.f9309a = new Object();
        this.f9310b = new C1566f();
        this.f9311c = 0;
        Object r02 = f9308k;
        this.f9314f = r02;
        this.j = new RunnableC0078c(this, 5);
        this.f9313e = r02;
        this.g = -1;
    }

    public static void a(String r32) {
        C1516a.a0().f14862w.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L6;
        return;
    L6:
        throw new IllegalStateException(f5.f.s("Cannot invoke ", r32, " on a background thread"));
    }

    public final void b(AbstractC0709z r32) {
        if (r32.f9423b == true) goto L6;
        return;
    L6:
        if (r32.j() == true) goto L9;
        r32.a(false);
        return;
    L9:
        int r02 = r32.f9424c;
        int r12 = this.g;
        if (r02 < r12) goto L12;
        return;
    L12:
        r32.f9424c = r12;
        r32.f9422a.t(this.f9313e);
    }

    public final void c(AbstractC0709z r52) {
        if (this.f9315h == false) goto L6;
        this.f9316i = true;
        return;
    L6:
        this.f9315h = true;
    L7:
        this.f9316i = false;
        if (r52 == null) goto L10;
        b(r52);
        r52 = null;
    L16:
        if (this.f9316i == true) goto L7;
        this.f9315h = false;
        return;
    L10:
        C1566f r12 = this.f9310b;
        r12.getClass();
        C1564d r22 = new C1564d(r12);
        r12.f14936c.put(r22, Boolean.FALSE);
    L12:
        if (r22.hasNext() == false) goto L16;
        b((AbstractC0709z) ((Map.Entry) r22.next()).getValue());
        if (this.f9316i == false) goto L12;
        goto L16
    }

    public final void d(InterfaceC0703t r42, B r52) {
        a("observe");
        if (r42.h().f9412c != EnumC0699o.f9401a) goto L5;
        return;
    L5:
        C0708y r02 = new C0708y(this, r42, r52);
        C1566f r12 = this.f9310b;
        C1563c r22 = r12.a(r52);
        if (r22 == null) goto L8;
        Object r53 = r22.f14928b;
    L13:
        AbstractC0709z r54 = (AbstractC0709z) r53;
        if (r54 != null) goto L16;
    L20:
        if (r54 == null) goto L22;
        return;
    L22:
        r42.h().a(r02);
        return;
    L16:
        if (r54.i(r42) == true) goto L20;
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    L8:
        C1563c r23 = new C1563c(r52, r02);
        r12.f14937d++;
        C1563c r55 = r12.f14935b;
        if (r55 != null) goto L11;
        r12.f14934a = r23;
        r12.f14935b = r23;
    L12:
        r53 = null;
        goto L13
    L11:
        r55.f14929c = r23;
        r23.f14930d = r55;
        r12.f14935b = r23;
        goto L12
    }

    public void g(B r22) {
        a("removeObserver");
        AbstractC0709z r23 = (AbstractC0709z) this.f9310b.c(r22);
        if (r23 != null) goto L5;
        return;
    L5:
        r23.g();
        r23.a(false);
    }

    public void h(Object r22) {
        a("setValue");
        this.g++;
        this.f9313e = r22;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
