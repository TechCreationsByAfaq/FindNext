package f1;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.L;
import androidx.lifecycle.N;
import d4.AbstractC0984a;
import r1.InterfaceC1654l;

/* loaded from: classes.dex */
public abstract class h extends Activity implements InterfaceC0703t, InterfaceC1654l {

    /* renamed from: a, reason: collision with root package name */
    public final C0705v f11906a;

    public h() {
        this.f11906a = new C0705v(this);
    }

    @Override // r1.InterfaceC1654l
    public final boolean c(KeyEvent r22) {
        kotlin.jvm.internal.l.g(r22, "event");
        return super.dispatchKeyEvent(r22);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent r32) {
        kotlin.jvm.internal.l.g(r32, "event");
        View r02 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r02, "window.decorView");
        if (AbstractC0984a.z(r02, r32) == false) goto L6;
        return true;
    L6:
        return AbstractC0984a.A(this, r02, this, r32);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent r32) {
        kotlin.jvm.internal.l.g(r32, "event");
        View r02 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r02, "window.decorView");
        if (AbstractC0984a.z(r02, r32) == false) goto L6;
        return true;
    L6:
        return super.dispatchKeyShortcutEvent(r32);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r12) {
        super.onCreate(r12);
        int r13 = N.f9351b;
        L.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle r32) {
        kotlin.jvm.internal.l.g(r32, "outState");
        EnumC0699o r02 = EnumC0699o.f9403c;
        this.f11906a.g(r02);
        super.onSaveInstanceState(r32);
    }

    public Context zza() {
        return getApplicationContext();
    }
}
