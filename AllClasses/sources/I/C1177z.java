package i;

import B3.C0092q;
import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import c5.p0;
import java.lang.ref.WeakReference;
import o.C1448i;

/* renamed from: i.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1177z extends m.a implements n.j {

    /* renamed from: c, reason: collision with root package name */
    public final Context f12469c;

    /* renamed from: d, reason: collision with root package name */
    public final n.l f12470d;

    /* renamed from: e, reason: collision with root package name */
    public p0 f12471e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f12472f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1151A f12473l;

    public C1177z(C1151A r12, Context r22, p0 r32) {
        this.f12473l = r12;
        this.f12469c = r22;
        this.f12471e = r32;
        n.l r13 = new n.l(r22);
        r13.f13529l = 1;
        this.f12470d = r13;
        r13.f13524e = this;
    }

    @Override // m.a
    public final void a() {
        C1151A r02 = this.f12473l;
        if (r02.f12311o == this) goto L6;
        return;
    L6:
        if (r02.f12318v == false) goto L8;
        r02.f12312p = this;
        r02.f12313q = this.f12471e;
    L9:
        this.f12471e = null;
        r02.Y(false);
        ActionBarContextView r22 = r02.f12308l;
        if (r22.f8771p != null) goto L12;
        r22.e();
    L12:
        r02.f12306i.setHideOnContentScrollEnabled(r02.f12322z);
        r02.f12311o = null;
        return;
    L8:
        this.f12471e.r(this);
        goto L9
    }

    @Override // m.a
    public final View b() {
        WeakReference r02 = this.f12472f;
        if (r02 != null) goto L7;
        return null;
    L7:
        return (View) r02.get();
    }

    @Override // m.a
    public final n.l c() {
        return this.f12470d;
    }

    @Override // m.a
    public final m.h d() {
        return new m.h(this.f12469c);
    }

    @Override // m.a
    public final CharSequence e() {
        return this.f12473l.f12308l.getSubtitle();
    }

    @Override // m.a
    public final CharSequence f() {
        return this.f12473l.f12308l.getTitle();
    }

    @Override // m.a
    public final void g() {
        if (this.f12473l.f12311o == this) goto L5;
        return;
    L5:
        n.l r02 = this.f12470d;
        r02.w();
        this.f12471e.s(this, r02);     // Catch: Throwable -> L9
        r02.v();
        return;
    L9:
        th = move-exception;
        r02.v();
        throw th;
    }

    @Override // m.a
    public final boolean h() {
        return this.f12473l.f12308l.f8779x;
    }

    @Override // m.a
    public final void i(View r22) {
        this.f12473l.f12308l.setCustomView(r22);
        this.f12472f = new WeakReference(r22);
    }

    @Override // m.a
    public final void j(int r22) {
        k(this.f12473l.g.getResources().getString(r22));
    }

    @Override // m.a
    public final void k(CharSequence r22) {
        this.f12473l.f12308l.setSubtitle(r22);
    }

    @Override // m.a
    public final void l(int r22) {
        m(this.f12473l.g.getResources().getString(r22));
    }

    @Override // m.a
    public final void m(CharSequence r22) {
        this.f12473l.f12308l.setTitle(r22);
    }

    @Override // m.a
    public final void n(boolean r22) {
        this.f13260b = r22;
        this.f12473l.f12308l.setTitleOptional(r22);
    }

    @Override // n.j
    public final boolean o(n.l r12, MenuItem r22) {
        p0 r13 = this.f12471e;
        if (r13 != null) goto L5;
        return false;
    L5:
        return ((C0092q) r13.f10032b).F(this, r22);
    }

    @Override // n.j
    public final void p(n.l r12) {
        if (this.f12471e != null) goto L5;
        return;
    L5:
        g();
        C1448i r13 = this.f12473l.f12308l.f8764d;
        if (r13 == null) goto L9;
        r13.l();
        return;
    }
}
