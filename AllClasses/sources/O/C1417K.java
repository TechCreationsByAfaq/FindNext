package o;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;

/* renamed from: o.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1417K implements ListAdapter, SpinnerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public SpinnerAdapter f13706a;

    /* renamed from: b, reason: collision with root package name */
    public ListAdapter f13707b;

    @Override // android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        ListAdapter r02 = this.f13707b;
        if (r02 != null) goto L5;
        return true;
    L5:
        return r02.areAllItemsEnabled();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        SpinnerAdapter r02 = this.f13706a;
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.getCount();
    }

    @Override // android.widget.SpinnerAdapter
    public final View getDropDownView(int r22, View r32, ViewGroup r42) {
        SpinnerAdapter r02 = this.f13706a;
        if (r02 != null) goto L6;
        return null;
    L6:
        return r02.getDropDownView(r22, r32, r42);
    }

    @Override // android.widget.Adapter
    public final Object getItem(int r22) {
        SpinnerAdapter r02 = this.f13706a;
        if (r02 != null) goto L6;
        return null;
    L6:
        return r02.getItem(r22);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int r32) {
        SpinnerAdapter r02 = this.f13706a;
        if (r02 != null) goto L6;
        return -1;
    L6:
        return r02.getItemId(r32);
    }

    @Override // android.widget.Adapter
    public final int getItemViewType(int r12) {
        return 0;
    }

    @Override // android.widget.Adapter
    public final View getView(int r12, View r22, ViewGroup r32) {
        return getDropDownView(r12, r22, r32);
    }

    @Override // android.widget.Adapter
    public final int getViewTypeCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public final boolean hasStableIds() {
        SpinnerAdapter r02 = this.f13706a;
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.hasStableIds() == false) goto L7;
        return true;
    }

    @Override // android.widget.Adapter
    public final boolean isEmpty() {
        if (getCount() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.widget.ListAdapter
    public final boolean isEnabled(int r22) {
        ListAdapter r02 = this.f13707b;
        if (r02 != null) goto L5;
        return true;
    L5:
        return r02.isEnabled(r22);
    }

    @Override // android.widget.Adapter
    public final void registerDataSetObserver(DataSetObserver r22) {
        SpinnerAdapter r02 = this.f13706a;
        if (r02 == null) goto L6;
        r02.registerDataSetObserver(r22);
        return;
    }

    @Override // android.widget.Adapter
    public final void unregisterDataSetObserver(DataSetObserver r22) {
        SpinnerAdapter r02 = this.f13706a;
        if (r02 == null) goto L6;
        r02.unregisterDataSetObserver(r22);
        return;
    }
}
