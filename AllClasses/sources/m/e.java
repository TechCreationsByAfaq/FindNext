package m;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import n.B;

/* loaded from: classes.dex */
public final class e extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13271a;

    /* renamed from: b, reason: collision with root package name */
    public final a f13272b;

    public e(Context r12, a r22) {
        this.f13271a = r12;
        this.f13272b = r22;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f13272b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f13272b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        n.l r12 = this.f13272b.c();
        return new B(this.f13271a, r12);
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f13272b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f13272b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f13272b.f13259a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f13272b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f13272b.f13260b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f13272b.g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f13272b.h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View r22) {
        this.f13272b.i(r22);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence r22) {
        this.f13272b.k(r22);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object r22) {
        this.f13272b.f13259a = r22;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence r22) {
        this.f13272b.m(r22);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean r22) {
        this.f13272b.n(r22);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int r22) {
        this.f13272b.j(r22);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int r22) {
        this.f13272b.l(r22);
    }
}
