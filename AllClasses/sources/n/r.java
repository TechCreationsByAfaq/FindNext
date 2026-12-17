package n;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f13578a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f13579b;

    public r(s r12, MenuItem.OnMenuItemClickListener r22) {
        this.f13579b = r12;
        this.f13578a = r22;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem r22) {
        MenuItem r23 = this.f13579b.g(r22);
        return this.f13578a.onMenuItemClick(r23);
    }
}
