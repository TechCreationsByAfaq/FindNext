package n;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class q implements MenuItem.OnActionExpandListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f13576a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f13577b;

    public q(s r12, MenuItem.OnActionExpandListener r22) {
        this.f13577b = r12;
        this.f13576a = r22;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem r22) {
        MenuItem r23 = this.f13577b.g(r22);
        return this.f13576a.onMenuItemActionCollapse(r23);
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem r22) {
        MenuItem r23 = this.f13577b.g(r22);
        return this.f13576a.onMenuItemActionExpand(r23);
    }
}
