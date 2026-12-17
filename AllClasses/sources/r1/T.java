package r1;

import android.view.ViewParent;

/* loaded from: classes.dex */
public final /* synthetic */ class T extends kotlin.jvm.internal.j implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public static final T f15280a = null;

    static {
        f15280a = new T(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    @Override // B5.c
    public final Object invoke(Object r12) {
        return ((ViewParent) r12).getParent();
    }
}
