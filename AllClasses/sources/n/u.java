package n;

import android.widget.PopupWindow;

/* loaded from: classes.dex */
public final class u implements PopupWindow.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f13583a;

    public u(w r12) {
        this.f13583a = r12;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f13583a.c();
    }
}
