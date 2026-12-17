package f0;

import android.view.ViewStructure;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f11889a = null;

    static {
        f11889a = new c();
    }

    public final int a(ViewStructure r12, int r22) {
        return r12.addChildCount(r22);
    }

    public final ViewStructure b(ViewStructure r12, int r22) {
        return r12.newChild(r22);
    }

    public final void c(ViewStructure r12, int r22, int r32, int r42, int r52, int r6, int r7) {
        r12.setDimens(r22, r32, r42, r52, r6, r7);
    }

    public final void d(ViewStructure r12, int r22, String r32, String r42, String r52) {
        r12.setId(r22, r32, r42, r52);
    }
}
