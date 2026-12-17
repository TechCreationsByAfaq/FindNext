package c;

import E0.C0206p;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0703t;

/* renamed from: c.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0739E implements androidx.lifecycle.r, InterfaceC0747c {

    /* renamed from: a, reason: collision with root package name */
    public final C0705v f9556a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0770z f9557b;

    /* renamed from: c, reason: collision with root package name */
    public C0740F f9558c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0741G f9559d;

    public C0739E(C0741G r22, C0705v r32, AbstractC0770z r42) {
        kotlin.jvm.internal.l.g(r42, "onBackPressedCallback");
        this.f9559d = r22;
        this.f9556a = r32;
        this.f9557b = r42;
        r32.a(this);
    }

    @Override // c.InterfaceC0747c
    public final void cancel() {
        this.f9556a.f(this);
        this.f9557b.f9632b.remove(this);
        C0740F r02 = this.f9558c;
        if (r02 == null) goto L5;
        r02.cancel();
    L5:
        this.f9558c = null;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r10, EnumC0698n r11) {
        if (r11 != EnumC0698n.ON_START) goto L6;
        C0741G r22 = this.f9559d;
        r22.getClass();
        AbstractC0770z r112 = this.f9557b;
        kotlin.jvm.internal.l.g(r112, "onBackPressedCallback");
        r22.f9563b.addLast(r112);
        C0740F r102 = new C0740F(r22, r112);
        r112.f9632b.add(r102);
        r22.e();
        int r12 = 0;
        Class<C0741G> r32 = C0741G.class;
        String r42 = "updateEnabledCallbacks";
        r112.f9633c = new C0206p(r12, r22, r32, r42, "updateEnabledCallbacks()V", 0, 5);
        this.f9558c = r102;
        return;
    L6:
        if (r11 != EnumC0698n.ON_STOP) goto L11;
        C0740F r103 = this.f9558c;
        if (r103 == null) goto L15;
        r103.cancel();
        return;
    L15:
        return;
    L11:
        if (r11 != EnumC0698n.ON_DESTROY) goto L17;
        cancel();
        return;
    }
}
