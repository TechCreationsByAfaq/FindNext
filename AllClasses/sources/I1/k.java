package I1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.InterfaceC0689e;
import androidx.lifecycle.InterfaceC0703t;

/* loaded from: classes.dex */
public final class k implements InterfaceC0689e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0705v f2953a;

    public k(EmojiCompatInitializer r12, C0705v r22) {
        this.f2953a = r22;
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final void b(InterfaceC0703t r42) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        Handler r43 = b.a(Looper.getMainLooper());
    L6:
        r43.postDelayed(new m(), 500);
        this.f2953a.f(this);
        return;
    L5:
        r43 = new Handler(Looper.getMainLooper());
        goto L6
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void c(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void d(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void f(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void h(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void k(InterfaceC0703t r12) {
    }
}
