package E0;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* renamed from: E0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0187g implements InterfaceC0184f {

    /* renamed from: a, reason: collision with root package name */
    public final AccessibilityManager f2041a;

    public C0187g(Context r22) {
        Object r23 = r22.getSystemService("accessibility");
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f2041a = (AccessibilityManager) r23;
    }
}
