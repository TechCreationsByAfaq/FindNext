package E0;

import android.view.ActionMode;
import android.view.View;

/* renamed from: E0.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0189g1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0189g1 f2046a = null;

    static {
        f2046a = new C0189g1();
    }

    public final void a(ActionMode r12) {
        r12.invalidateContentRect();
    }

    public final ActionMode b(View r12, ActionMode.Callback r22, int r32) {
        return r12.startActionMode(r22, r32);
    }
}
