package n;

import B3.C0093s;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import i.C1154c;
import i.DialogInterfaceC1157f;

/* loaded from: classes.dex */
public final class h implements y, AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Context f13507a;

    /* renamed from: b, reason: collision with root package name */
    public LayoutInflater f13508b;

    /* renamed from: c, reason: collision with root package name */
    public l f13509c;

    /* renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f13510d;

    /* renamed from: e, reason: collision with root package name */
    public x f13511e;

    /* renamed from: f, reason: collision with root package name */
    public g f13512f;

    public h(ContextWrapper r12) {
        this.f13507a = r12;
        this.f13508b = LayoutInflater.from(r12);
    }

    @Override // n.y
    public final void b(l r22, boolean r32) {
        x r02 = this.f13511e;
        if (r02 == null) goto L6;
        r02.b(r22, r32);
        return;
    }

    @Override // n.y
    public final void d() {
        g r02 = this.f13512f;
        if (r02 == null) goto L6;
        r02.notifyDataSetChanged();
        return;
    }

    @Override // n.y
    public final boolean f(n r12) {
        return false;
    }

    @Override // n.y
    public final void g(Context r22, l r32) {
        if (this.f13507a == null) goto L7;
        this.f13507a = r22;
        if (this.f13508b != null) goto L7;
        this.f13508b = LayoutInflater.from(r22);
    L7:
        this.f13509c = r32;
        g r23 = this.f13512f;
        if (r23 == null) goto L11;
        r23.notifyDataSetChanged();
        return;
    }

    @Override // n.y
    public final boolean h(E r7) {
        if (r7.hasVisibleItems() == true) goto L6;
        return false;
    L6:
        m r02 = new m();
        r02.f13542a = r7;
        Context r22 = r7.f13520a;
        C0093s r12 = new C0093s(r22);
        C1154c r42 = (C1154c) r12.f658c;
        h r32 = new h(r42.f12327a);
        r02.f13544c = r32;
        r32.f13511e = r02;
        r7.b(r32, r22);
        h r23 = r02.f13544c;
        if (r23.f13512f != null) goto L9;
        r23.f13512f = new g(r23);
    L9:
        r42.f12338n = r23.f13512f;
        r42.f12339o = r02;
        View r24 = r7.f13532o;
        if (r24 == null) goto L12;
        r42.f12331e = r24;
    L13:
        r42.f12337m = r02;
        DialogInterfaceC1157f r13 = r12.c();
        r02.f13543b = r13;
        r13.setOnDismissListener(r02);
        WindowManager.LayoutParams r14 = r02.f13543b.getWindow().getAttributes();
        r14.type = 1003;
        r14.flags |= 131072;
        r02.f13543b.show();
        x r03 = this.f13511e;
        if (r03 == null) goto L18;
        r03.i(r7);
        return true;
    L18:
        return true;
    L12:
        r42.f12329c = r7.f13531n;
        r42.f12330d = r7.f13530m;
        goto L13
    }

    @Override // n.y
    public final boolean i() {
        return false;
    }

    @Override // n.y
    public final void j(x r12) {
        throw null;
    }

    @Override // n.y
    public final boolean k(n r12) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView r12, View r22, int r32, long r42) {
        this.f13509c.q(this.f13512f.b(r32), this, 0);
    }
}
