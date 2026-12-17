package n;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.neartrack.familygps.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    public int f13505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f13506b;

    public g(h r12) {
        this.f13506b = r12;
        this.f13505a = -1;
        a();
    }

    public final void a() {
        l r02 = this.f13506b.f13509c;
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
        this.f13505a = r32;
        return;
    L11:
        this.f13505a = -1;
    }

    public final n b(int r32) {
        h r02 = this.f13506b;
        l r12 = r02.f13509c;
        r12.i();
        ArrayList r13 = r12.j;
        r02.getClass();
        int r03 = this.f13505a;
        if (r03 < 0) goto L7;
        if (r32 < r03) goto L7;
        r32 = r32 + 1;
    L7:
        return (n) r13.get(r32);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        h r02 = this.f13506b;
        l r12 = r02.f13509c;
        r12.i();
        int r13 = r12.j.size();
        r02.getClass();
        if (this.f13505a >= 0) goto L6;
        return r13;
    L6:
        return r13 - 1;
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
    public final View getView(int r32, View r42, ViewGroup r52) {
        if (r42 != null) goto L4;
        r42 = this.f13506b.f13508b.inflate(R.layout.abc_list_menu_item_layout, r52, false);
    L4:
        ((z) r42).a(b(r32));
        return r42;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
