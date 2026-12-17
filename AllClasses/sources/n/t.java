package n;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public abstract class t implements C, y, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Rect f13582a;

    public static int m(ListAdapter r10, Context r11, int r12) {
        int r02 = 0;
        int r13 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r22 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r32 = r10.getCount();
        int r52 = 0;
        int r6 = 0;
        FrameLayout r7 = null;
        View r8 = null;
    L3:
        if (r02 >= r32) goto L15;
        int r9 = r10.getItemViewType(r02);
        if (r9 == r6) goto L7;
        r8 = null;
        r6 = r9;
    L7:
        if (r7 != null) goto L9;
        r7 = new FrameLayout(r11);
    L9:
        r8 = r10.getView(r02, r8, r7);
        r8.measure(r13, r22);
        int r92 = r8.getMeasuredWidth();
        if (r92 >= r12) goto L11;
        if (r92 <= r52) goto L14;
        r52 = r92;
    L14:
        r02 = r02 + 1;
        goto L3
    L11:
        return r12;
    L15:
        return r52;
    }

    public static boolean u(l r52) {
        int r02 = r52.f13525f.size();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L15;
        MenuItem r32 = r52.getItem(r22);
        if (r32.isVisible() == false) goto L9;
        if (r32.getIcon() == null) goto L9;
        return true;
    L9:
        r22 = r22 + 1;
        goto L3
    L15:
        return false;
    }

    @Override // n.y
    public final boolean f(n r12) {
        return false;
    }

    @Override // n.y
    public final boolean k(n r12) {
        return false;
    }

    public abstract void l(l r12);

    public abstract void n(View r12);

    public abstract void o(boolean r12);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView r12, View r22, int r32, long r42) {
        ListAdapter r13 = (ListAdapter) r12.getAdapter();
        if ((r13 instanceof HeaderViewListAdapter) == false) goto L5;
        i r23 = (i) ((HeaderViewListAdapter) r13).getWrappedAdapter();
    L6:
        l r24 = r23.f13513a;
        MenuItem r14 = (MenuItem) r13.getItem(r32);
        if ((this instanceof f) == true) goto L9;
        int r33 = 0;
    L10:
        r24.q(r14, this, r33);
        return;
    L9:
        r33 = 4;
        goto L10
    L5:
        r23 = (i) r13;
        goto L6
    }

    public abstract void p(int r12);

    public abstract void q(int r12);

    public abstract void r(PopupWindow.OnDismissListener r12);

    public abstract void s(boolean r12);

    public abstract void t(int r12);

    @Override // n.y
    public final void g(Context r12, l r22) {
    }
}
