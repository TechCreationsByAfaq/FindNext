package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import l0.C1278f;
import n.A;
import n.k;
import n.l;
import n.n;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements k, A, AdapterView.OnItemClickListener {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f8733b = null;

    /* renamed from: a, reason: collision with root package name */
    public l f8734a;

    static {
        f8733b = new int[]{R.attr.background, R.attr.divider};
    }

    public ExpandedMenuView(Context r32, AttributeSet r42) {
        super(r32, r42);
        setOnItemClickListener(this);
        C1278f r33 = C1278f.A(r32, r42, f8733b, R.attr.listViewStyle);
        TypedArray r43 = (TypedArray) r33.f13046b;
        if (r43.hasValue(0) == false) goto L6;
        setBackgroundDrawable(r33.t(0));
    L6:
        if (r43.hasValue(1) == false) goto L8;
        setDivider(r33.t(1));
    L8:
        r33.G();
    }

    @Override // n.A
    public final void b(l r12) {
        this.f8734a = r12;
    }

    @Override // n.k
    public final boolean c(n r42) {
        return this.f8734a.q(r42, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView r12, View r22, int r32, long r42) {
        c((n) getAdapter().getItem(r32));
    }
}
