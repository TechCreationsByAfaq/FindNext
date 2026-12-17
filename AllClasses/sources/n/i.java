package n;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final l f13513a;

    /* renamed from: b, reason: collision with root package name */
    public int f13514b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13515c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13516d;

    /* renamed from: e, reason: collision with root package name */
    public final LayoutInflater f13517e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13518f;

    public i(l r22, LayoutInflater r32, boolean r42, int r52) {
        this.f13514b = -1;
        this.f13516d = r42;
        this.f13517e = r32;
        this.f13513a = r22;
        this.f13518f = r52;
        a();
    }

    public final void a() {
        l r02 = this.f13513a;
        n r12 = r02.f13539v;
        if (r12 == null) goto L11;
        r02.i();
        ArrayList r03 = r02.j;
        int r22 = r03.size();
        int r32 = 0;
    L5:
        if (r32 >= r22) goto L11;
        if (((n) r03.get(r32)) == r12) goto L8;
        r32 = r32 + 1;
        goto L5
    L8:
        this.f13514b = r32;
        return;
    L11:
        this.f13514b = -1;
    }

    public final n b(int r32) {
        l r02 = this.f13513a;
        if (this.f13516d == false) goto L5;
        r02.i();
        ArrayList r03 = r02.j;
    L6:
        int r12 = this.f13514b;
        if (r12 < 0) goto L11;
        if (r32 < r12) goto L11;
        r32 = r32 + 1;
    L11:
        return (n) r03.get(r32);
    L5:
        r03 = r02.l();
        goto L6
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        l r02 = this.f13513a;
        if (this.f13516d == false) goto L5;
        r02.i();
        ArrayList r03 = r02.j;
    L7:
        if (this.f13514b >= 0) goto L11;
        return r03.size();
    L11:
        return r03.size() - 1;
    L5:
        r03 = r02.l();
        goto L7
    }

    @Override // android.widget.Adapter
    public final /* bridge */ /* synthetic */ Object getItem(int r12) {
        return b(r12);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int r32) {
        return r32;
    }

    @Override // android.widget.Adapter
    public final View getView(int r6, View r7, ViewGroup r8) {
        boolean r02 = false;
        if (r7 != null) goto L5;
        r7 = this.f13517e.inflate(this.f13518f, r8, false);
    L5:
        int r82 = b(r6).f13549b;
        int r12 = r6 - 1;
        if (r12 < 0) goto L8;
        int r13 = b(r12).f13549b;
    L9:
        ListMenuItemView r22 = (ListMenuItemView) r7;
        if (this.f13513a.m() == false) goto L13;
        if (r82 == r13) goto L13;
        r02 = true;
    L13:
        r22.setGroupDividerEnabled(r02);
        z r83 = (z) r7;
        if (this.f13515c == false) goto L16;
        r22.setForceShowIcon(true);
    L16:
        r83.a(b(r6));
        return r7;
    L8:
        r13 = r82;
        goto L9
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
