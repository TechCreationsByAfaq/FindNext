package c;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0703t;
import o5.C1511k;

/* renamed from: c.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0769y implements androidx.lifecycle.r {

    /* renamed from: b, reason: collision with root package name */
    public static final C1511k f9629b = null;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractActivityC0756l f9630a;

    static {
        f9629b = I2.b.L(C0766v.f9624a);
    }

    public C0769y(AbstractActivityC0756l r12) {
        this.f9630a = r12;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r32, EnumC0698n r42) {
        if (r42 == EnumC0698n.ON_DESTROY) goto L5;
        return;
    L5:
        Object r33 = this.f9630a.getSystemService("input_method");
        kotlin.jvm.internal.l.e(r33, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager r34 = (InputMethodManager) r33;
        AbstractC0765u r43 = (AbstractC0765u) f9629b.getValue();
        Object r02 = r43.b(r34);
        if (r02 != null) goto L8;
        return;
    L8:
        monitor-enter(r02);
        View r12 = r43.c(r34);     // Catch: Throwable -> L22
        if (r12 != null) goto L14;
        monitor-exit(r02);
        return;
    L14:
        if (r12.isAttachedToWindow() == false) goto L17;
        monitor-exit(r02);
        return;
    L17:
        boolean r44 = r43.a(r34);     // Catch: Throwable -> L22
        monitor-exit(r02);
        if (r44 == false) goto L27;
        r34.isActive();
        return;
    L27:
        return;
    L22:
        th = move-exception;
        throw th;
    }
}
