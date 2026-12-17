package A1;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import f5.f;
import o.g1;

/* loaded from: classes.dex */
public abstract class c extends BaseAdapter implements Filterable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f248a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f249b;

    /* renamed from: c, reason: collision with root package name */
    public Cursor f250c;

    /* renamed from: d, reason: collision with root package name */
    public int f251d;

    /* renamed from: e, reason: collision with root package name */
    public a f252e;

    /* renamed from: f, reason: collision with root package name */
    public b f253f;

    /* renamed from: l, reason: collision with root package name */
    public d f254l;

    public abstract void a(View r12, Cursor r22);

    public void b(Cursor r32) {
        Cursor r02 = this.f250c;
        if (r32 != r02) goto L5;
        r02 = null;
    L22:
        if (r02 == null) goto L25;
        r02.close();
        return;
    L25:
        return;
    L5:
        if (r02 == null) goto L12;
        a r12 = this.f252e;
        if (r12 == null) goto L9;
        r02.unregisterContentObserver(r12);
    L9:
        b r13 = this.f253f;
        if (r13 == null) goto L12;
        r02.unregisterDataSetObserver(r13);
    L12:
        this.f250c = r32;
        if (r32 == null) goto L21;
        a r14 = this.f252e;
        if (r14 == null) goto L17;
        r32.registerContentObserver(r14);
    L17:
        b r15 = this.f253f;
        if (r15 == null) goto L20;
        r32.registerDataSetObserver(r15);
    L20:
        this.f251d = r32.getColumnIndexOrThrow("_id");
        this.f248a = true;
        notifyDataSetChanged();
        goto L22
    L21:
        this.f251d = -1;
        this.f248a = false;
        notifyDataSetInvalidated();
        goto L22
    }

    public abstract String c(Cursor r12);

    public abstract View d(ViewGroup r12);

    @Override // android.widget.Adapter
    public final int getCount() {
        if (this.f248a == false) goto L8;
        Cursor r02 = this.f250c;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.getCount();
    L8:
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int r22, View r32, ViewGroup r42) {
        if (this.f248a == false) goto L9;
        this.f250c.moveToPosition(r22);
        if (r32 != null) goto L7;
        g1 r23 = (g1) this;
        int r33 = r23.f13798n;
        r32 = r23.f13799o.inflate(r33, r42, false);
    L7:
        a(r32, this.f250c);
        return r32;
    L9:
        return null;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f254l != null) goto L6;
        d r02 = new d();
        r02.f255a = this;
        this.f254l = r02;
    L6:
        return this.f254l;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int r22) {
        if (this.f248a == false) goto L8;
        Cursor r02 = this.f250c;
        if (r02 == null) goto L10;
        r02.moveToPosition(r22);
        return this.f250c;
    L10:
        return null;
    L8:
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int r42) {
        if (this.f248a == false) goto L10;
        Cursor r02 = this.f250c;
        if (r02 == null) goto L10;
        if (r02.moveToPosition(r42) == false) goto L10;
        return this.f250c.getLong(this.f251d);
    L10:
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int r22, View r32, ViewGroup r42) {
        if (this.f248a == false) goto L13;
        if (this.f250c.moveToPosition(r22) == false) goto L11;
        if (r32 != null) goto L8;
        r32 = d(r42);
    L8:
        a(r32, this.f250c);
        return r32;
    L11:
        throw new IllegalStateException(f.q(r22, "couldn't move cursor to position "));
    L13:
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }
}
