package M1;

import a.AbstractC0552a;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import c.C0741G;
import c.C0755k;
import c.InterfaceC0742H;

/* loaded from: classes.dex */
public final class o extends AbstractC0552a implements b0, InterfaceC0742H, f.i, C {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ p f3986A;

    /* renamed from: w, reason: collision with root package name */
    public final p f3987w;

    /* renamed from: x, reason: collision with root package name */
    public final p f3988x;

    /* renamed from: y, reason: collision with root package name */
    public final Handler f3989y;

    /* renamed from: z, reason: collision with root package name */
    public final z f3990z;

    public o(p r32) {
        this.f3986A = r32;
        Handler r02 = new Handler();
        this.f3990z = new z();
        this.f3987w = r32;
        this.f3988x = r32;
        this.f3989y = r02;
    }

    @Override // a.AbstractC0552a
    public final View Q(int r22) {
        return this.f3986A.findViewById(r22);
    }

    @Override // a.AbstractC0552a
    public final boolean R() {
        Window r02 = this.f3986A.getWindow();
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.peekDecorView() == null) goto L7;
        return true;
    }

    @Override // c.InterfaceC0742H
    public final C0741G a() {
        return this.f3986A.a();
    }

    @Override // f.i
    public final C0755k e() {
        return this.f3986A.f9605n;
    }

    @Override // androidx.lifecycle.b0
    public final a0 g() {
        return this.f3986A.g();
    }

    @Override // androidx.lifecycle.InterfaceC0703t
    public final C0705v h() {
        return this.f3986A.f3995z;
    }

    @Override // M1.C
    public final void f() {
    }
}
