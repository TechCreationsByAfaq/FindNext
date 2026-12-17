package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: classes.dex */
public final class M0 extends C1475v0 {

    /* renamed from: r, reason: collision with root package name */
    public final int f13712r;

    /* renamed from: s, reason: collision with root package name */
    public final int f13713s;

    /* renamed from: t, reason: collision with root package name */
    public I0 f13714t;

    /* renamed from: u, reason: collision with root package name */
    public n.n f13715u;

    public M0(Context r32, boolean r42) {
        super(r32, r42);
        if (1 != L0.a(r32.getResources().getConfiguration())) goto L5;
        this.f13712r = 21;
        this.f13713s = 22;
        return;
    L5:
        this.f13712r = 22;
        this.f13713s = 21;
    }

    @Override // o.C1475v0, android.view.View
    public final boolean onHoverEvent(MotionEvent r52) {
        if (this.f13714t == null) goto L27;
        ListAdapter r02 = getAdapter();
        if ((r02 instanceof HeaderViewListAdapter) == false) goto L7;
        HeaderViewListAdapter r03 = (HeaderViewListAdapter) r02;
        int r12 = r03.getHeadersCount();
        n.i r04 = (n.i) r03.getWrappedAdapter();
    L9:
        if (r52.getAction() == 10) goto L17;
        int r22 = pointToPosition((int) r52.getX(), (int) r52.getY());
        if (r22 == (-1)) goto L17;
        int r23 = r22 - r12;
        if (r23 < 0) goto L17;
        if (r23 >= r04.getCount()) goto L17;
        n.n r13 = r04.b(r23);
    L18:
        n.n r24 = this.f13715u;
        if (r24 == r13) goto L27;
        n.l r05 = r04.f13513a;
        if (r24 == null) goto L23;
        this.f13714t.g(r05, r24);
    L23:
        this.f13715u = r13;
        if (r13 == null) goto L27;
        this.f13714t.r(r05, r13);
    L17:
        r13 = null;
        goto L18
    L7:
        r04 = (n.i) r02;
        r12 = 0;
    L27:
        return super.onHoverEvent(r52);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int r52, KeyEvent r6) {
        ListMenuItemView r02 = (ListMenuItemView) getSelectedView();
        if (r02 != null) goto L5;
    L12:
        if (r02 == null) goto L22;
        if (r52 != this.f13713s) goto L22;
        setSelection(-1);
        ListAdapter r53 = getAdapter();
        if ((r53 instanceof HeaderViewListAdapter) == false) goto L18;
        n.i r54 = (n.i) ((HeaderViewListAdapter) r53).getWrappedAdapter();
    L19:
        r54.f13513a.c(false);
        return true;
    L18:
        r54 = (n.i) r53;
    L22:
        return super.onKeyDown(r52, r6);
    L5:
        if (r52 != this.f13712r) goto L12;
        if (r02.isEnabled() == true) goto L9;
    L11:
        return true;
    L9:
        if (r02.getItemData().hasSubMenu() == false) goto L11;
        performItemClick(r02, getSelectedItemPosition(), getSelectedItemId());
        goto L11
    }

    public void setHoverListener(I0 r12) {
        this.f13714t = r12;
    }

    @Override // o.C1475v0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable r12) {
        super.setSelector(r12);
    }
}
