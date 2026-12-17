package E0;

import S.C0495t;
import S.InterfaceC0490q;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0703t;
import com.neartrack.familygps.R;

/* loaded from: classes.dex */
public final class E1 implements InterfaceC0490q, androidx.lifecycle.r {

    /* renamed from: a, reason: collision with root package name */
    public final B f1807a;

    /* renamed from: b, reason: collision with root package name */
    public final C0495t f1808b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1809c;

    /* renamed from: d, reason: collision with root package name */
    public C0705v f1810d;

    /* renamed from: e, reason: collision with root package name */
    public a0.a f1811e;

    public E1(B r12, C0495t r22) {
        this.f1807a = r12;
        this.f1808b = r22;
        this.f1811e = AbstractC0224y0.f2149a;
    }

    public final void a() {
        if (this.f1809c == true) goto L7;
        this.f1809c = true;
        this.f1807a.getView().setTag(R.id.wrapped_composition_tag, null);
        C0705v r02 = this.f1810d;
        if (r02 == null) goto L7;
        r02.f(this);
    L7:
        this.f1808b.l();
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r12, EnumC0698n r22) {
        if (r22 != EnumC0698n.ON_DESTROY) goto L6;
        a();
        return;
    L6:
        if (r22 == EnumC0698n.ON_CREATE) goto L8;
        return;
    L8:
        if (this.f1809c == true) goto L13;
        g(this.f1811e);
        return;
    }

    public final void g(a0.a r32) {
        A.x0 r02 = new A.x0(10, this, r32);
        this.f1807a.setOnViewTreeOwnersAvailable(r02);
    }
}
