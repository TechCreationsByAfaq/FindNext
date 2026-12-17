package E0;

import android.view.ViewParent;

/* loaded from: classes.dex */
public final class F1 {

    /* renamed from: a, reason: collision with root package name */
    public static final F1 f1815a = null;

    static {
        f1815a = new F1();
    }

    public final void a(B r22) {
        ViewParent r02 = r22.getParent();
        if (r02 == null) goto L6;
        D3.i.v(r02, r22, r22);
        return;
    }
}
