package o;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class N0 extends H0 implements I0 {

    /* renamed from: I, reason: collision with root package name */
    public static final Method f13720I = null;

    /* renamed from: H, reason: collision with root package name */
    public x2.i f13721H;

    static {
    L6:
        Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        return;
    L3:
        if (Build.VERSION.SDK_INT > 28) goto L10;
        f13720I = PopupWindow.class.getDeclaredMethod("setTouchModal", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L6
        return;
    }

    @Override // o.I0
    public final void g(n.l r22, n.n r32) {
        x2.i r02 = this.f13721H;
        if (r02 == null) goto L6;
        r02.g(r22, r32);
        return;
    }

    @Override // o.H0
    public final C1475v0 p(Context r22, boolean r32) {
        M0 r02 = new M0(r22, r32);
        r02.setHoverListener(this);
        return r02;
    }

    @Override // o.I0
    public final void r(n.l r22, n.n r32) {
        x2.i r02 = this.f13721H;
        if (r02 == null) goto L6;
        r02.r(r22, r32);
        return;
    }
}
