package c;

import B3.RunnableC0079d;
import K.K;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.Q;
import com.neartrack.familygps.R;

/* renamed from: c.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractDialogC0757m extends Dialog implements InterfaceC0703t, InterfaceC0742H, V1.e {

    /* renamed from: a, reason: collision with root package name */
    public C0705v f9615a;

    /* renamed from: b, reason: collision with root package name */
    public final K f9616b;

    /* renamed from: c, reason: collision with root package name */
    public final C0741G f9617c;

    public AbstractDialogC0757m(ContextThemeWrapper r22, int r32) {
        super(r22, r32);
        this.f9616b = new K(this);
        this.f9617c = new C0741G(new RunnableC0079d(this, 17));
    }

    public static void c(AbstractDialogC0757m r02) {
        super.onBackPressed();
    }

    @Override // c.InterfaceC0742H
    public final C0741G a() {
        return this.f9617c;
    }

    @Override // android.app.Dialog
    public void addContentView(View r22, ViewGroup.LayoutParams r32) {
        kotlin.jvm.internal.l.g(r22, "view");
        e();
        super.addContentView(r22, r32);
    }

    @Override // V1.e
    public final V1.d b() {
        return (V1.d) this.f9616b.f3188d;
    }

    public final C0705v d() {
        C0705v r02 = this.f9615a;
        if (r02 != null) goto L6;
        C0705v r03 = new C0705v(this);
        this.f9615a = r03;
        return r03;
    L6:
        return r02;
    }

    public final void e() {
        Window r02 = getWindow();
        kotlin.jvm.internal.l.d(r02);
        View r03 = r02.getDecorView();
        kotlin.jvm.internal.l.f(r03, "window!!.decorView");
        Q.g(r03, this);
        Window r04 = getWindow();
        kotlin.jvm.internal.l.d(r04);
        View r05 = r04.getDecorView();
        kotlin.jvm.internal.l.f(r05, "window!!.decorView");
        r05.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window r06 = getWindow();
        kotlin.jvm.internal.l.d(r06);
        View r07 = r06.getDecorView();
        kotlin.jvm.internal.l.f(r07, "window!!.decorView");
        r07.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // androidx.lifecycle.InterfaceC0703t
    public final C0705v h() {
        return d();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f9617c.c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle r32) {
        super.onCreate(r32);
        if (Build.VERSION.SDK_INT < 33) goto L5;
        OnBackInvokedDispatcher r02 = I.i.q(this);
        kotlin.jvm.internal.l.f(r02, "onBackInvokedDispatcher");
        C0741G r12 = this.f9617c;
        r12.f9566e = r02;
        r12.d(r12.g);
    L5:
        this.f9616b.l(r32);
        d().d(EnumC0698n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle r02 = super.onSaveInstanceState();
        kotlin.jvm.internal.l.f(r02, "super.onSaveInstanceState()");
        this.f9616b.m(r02);
        return r02;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().d(EnumC0698n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        d().d(EnumC0698n.ON_DESTROY);
        this.f9615a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int r12) {
        e();
        super.setContentView(r12);
    }

    @Override // android.app.Dialog
    public void setContentView(View r22) {
        kotlin.jvm.internal.l.g(r22, "view");
        e();
        super.setContentView(r22);
    }

    @Override // android.app.Dialog
    public void setContentView(View r22, ViewGroup.LayoutParams r32) {
        kotlin.jvm.internal.l.g(r22, "view");
        e();
        super.setContentView(r22, r32);
    }
}
