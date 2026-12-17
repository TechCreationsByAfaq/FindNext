package m;

import B3.C0092q;
import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import c5.p0;
import java.lang.ref.WeakReference;
import o.C1448i;

/* loaded from: classes.dex */
public final class d extends a implements n.j {

    /* renamed from: c, reason: collision with root package name */
    public Context f13265c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContextView f13266d;

    /* renamed from: e, reason: collision with root package name */
    public p0 f13267e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f13268f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f13269l;

    /* renamed from: m, reason: collision with root package name */
    public n.l f13270m;

    @Override // m.a
    public final void a() {
        if (this.f13269l == false) goto L5;
        return;
    L5:
        this.f13269l = true;
        this.f13267e.r(this);
    }

    @Override // m.a
    public final View b() {
        WeakReference r02 = this.f13268f;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (View) r02.get();
    }

    @Override // m.a
    public final n.l c() {
        return this.f13270m;
    }

    @Override // m.a
    public final h d() {
        return new h(this.f13266d.getContext());
    }

    @Override // m.a
    public final CharSequence e() {
        return this.f13266d.getSubtitle();
    }

    @Override // m.a
    public final CharSequence f() {
        return this.f13266d.getTitle();
    }

    @Override // m.a
    public final void g() {
        n.l r02 = this.f13270m;
        this.f13267e.s(this, r02);
    }

    @Override // m.a
    public final boolean h() {
        return this.f13266d.f8779x;
    }

    @Override // m.a
    public final void i(View r22) {
        this.f13266d.setCustomView(r22);
        if (r22 == null) goto L5;
        WeakReference r02 = new WeakReference(r22);
    L6:
        this.f13268f = r02;
        return;
    L5:
        r02 = null;
        goto L6
    }

    @Override // m.a
    public final void j(int r22) {
        k(this.f13265c.getString(r22));
    }

    @Override // m.a
    public final void k(CharSequence r22) {
        this.f13266d.setSubtitle(r22);
    }

    @Override // m.a
    public final void l(int r22) {
        m(this.f13265c.getString(r22));
    }

    @Override // m.a
    public final void m(CharSequence r22) {
        this.f13266d.setTitle(r22);
    }

    @Override // m.a
    public final void n(boolean r22) {
        this.f13260b = r22;
        this.f13266d.setTitleOptional(r22);
    }

    @Override // n.j
    public final boolean o(n.l r12, MenuItem r22) {
        return ((C0092q) this.f13267e.f10032b).F(this, r22);
    }

    @Override // n.j
    public final void p(n.l r12) {
        g();
        C1448i r13 = this.f13266d.f8764d;
        if (r13 == null) goto L6;
        r13.l();
        return;
    }
}
