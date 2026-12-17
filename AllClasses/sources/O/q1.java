package o;

import android.content.Context;
import android.view.View;
import android.view.Window;
import n.C1381a;

/* loaded from: classes.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final C1381a f13894a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r1 f13895b;

    public q1(r1 r42) {
        this.f13895b = r42;
        Context r12 = r42.f13903a.getContext();
        CharSequence r43 = r42.f13909h;
        C1381a r02 = new C1381a();
        r02.f13463e = 4096;
        r02.g = 4096;
        r02.f13468l = null;
        r02.f13469m = null;
        r02.f13470n = false;
        r02.f13471o = false;
        r02.f13472p = 16;
        r02.f13466i = r12;
        r02.f13459a = r43;
        this.f13894a = r02;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r32) {
        r1 r33 = this.f13895b;
        Window.Callback r02 = r33.f13911k;
        if (r02 != null) goto L5;
        return;
    L5:
        if (r33.f13912l == false) goto L9;
        r02.onMenuItemSelected(0, this.f13894a);
        return;
    }
}
