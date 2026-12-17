package M1;

import B3.RunnableC0078c;
import a.AbstractC0552a;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC0709z;
import androidx.lifecycle.C0707x;
import androidx.lifecycle.C0708y;
import androidx.lifecycle.Q;
import com.neartrack.familygps.R;
import q.C1563c;
import q.C1566f;

/* renamed from: M1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0342i extends l implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: U, reason: collision with root package name */
    public final DialogInterfaceOnCancelListenerC0339f f3922U;

    /* renamed from: V, reason: collision with root package name */
    public final DialogInterfaceOnDismissListenerC0340g f3923V;

    /* renamed from: W, reason: collision with root package name */
    public int f3924W;

    /* renamed from: X, reason: collision with root package name */
    public int f3925X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f3926Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f3927Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f3928a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f3929b0;

    /* renamed from: c0, reason: collision with root package name */
    public final x2.i f3930c0;

    /* renamed from: d0, reason: collision with root package name */
    public Dialog f3931d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f3932e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f3933f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f3934g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f3935h0;

    public DialogInterfaceOnCancelListenerC0342i() {
        new RunnableC0078c(this, 2);
        this.f3922U = new DialogInterfaceOnCancelListenerC0339f(this);
        this.f3923V = new DialogInterfaceOnDismissListenerC0340g(this);
        this.f3924W = 0;
        this.f3925X = 0;
        this.f3926Y = true;
        this.f3927Z = true;
        this.f3928a0 = -1;
        this.f3930c0 = new x2.i(this, 5);
        this.f3935h0 = false;
    }

    @Override // M1.l
    public final void A(LayoutInflater r12, ViewGroup r22, Bundle r32) {
        super.A(r12, r22, r32);
        if (this.f3931d0 == null) goto L9;
        if (r32 == null) goto L10;
        Bundle r13 = r32.getBundle("android:savedDialogState");
        if (r13 == null) goto L11;
        this.f3931d0.onRestoreInstanceState(r13);
        return;
    L11:
        return;
    L10:
        return;
    }

    public Dialog G() {
        if (Log.isLoggable("FragmentManager", 3) == false) goto L6;
        Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
    L6:
        return new Dialog(E(), this.f3925X);
    }

    @Override // M1.l
    public final AbstractC0552a i() {
        return new C0341h(this, new C0343j(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface r52) {
        if (this.f3932e0 == false) goto L5;
        return;
    L5:
        if (Log.isLoggable("FragmentManager", 3) == false) goto L8;
        Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
    L8:
        if (this.f3933f0 == true) goto L31;
        this.f3933f0 = true;
        this.f3934g0 = false;
        Dialog r22 = this.f3931d0;
        if (r22 == null) goto L13;
        r22.setOnDismissListener(null);
        this.f3931d0.dismiss();
    L13:
        this.f3932e0 = true;
        if (this.f3928a0 < 0) goto L20;
        z r53 = n();
        int r02 = this.f3928a0;
        if (r02 < 0) goto L19;
        r53.q(new y(r53, r02), false);
        this.f3928a0 = -1;
        return;
    L19:
        throw new IllegalArgumentException(f5.f.q(r02, "Bad id: "));
    L20:
        C0334a r23 = new C0334a(n());
        z r12 = this.f3979w;
        if (r12 != null) goto L23;
    L27:
        r23.b(new F(3, this));
        r23.d(true);
        return;
    L23:
        if (r12 == r23.f3896p) goto L27;
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
    }

    @Override // M1.l
    public final void p(p r52) {
        super.p(r52);
        androidx.lifecycle.A r53 = this.f3959Q;
        x2.i r02 = this.f3930c0;
        r53.getClass();
        androidx.lifecycle.A.a("observeForever");
        C0707x r12 = new C0707x(r53, r02);
        C1566f r54 = r53.f9310b;
        C1563c r22 = r54.a(r02);
        if (r22 == null) goto L5;
        Object r55 = r22.f14928b;
    L10:
        AbstractC0709z r56 = (AbstractC0709z) r55;
        if ((r56 instanceof C0708y) == true) goto L20;
        if (r56 != null) goto L16;
        r12.a(true);
    L16:
        if (this.f3934g0 == true) goto L21;
        this.f3933f0 = false;
        return;
    L21:
        return;
    L20:
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    L5:
        C1563c r23 = new C1563c(r02, r12);
        r54.f14937d++;
        C1563c r03 = r54.f14935b;
        if (r03 != null) goto L8;
        r54.f14934a = r23;
        r54.f14935b = r23;
    L9:
        r55 = null;
        goto L10
    L8:
        r03.f14929c = r23;
        r23.f14930d = r03;
        r54.f14935b = r23;
        goto L9
    }

    @Override // M1.l
    public final void q(Bundle r42) {
        super.q(r42);
        new Handler();
        if (this.f3947B != 0) goto L5;
        boolean r02 = true;
    L6:
        this.f3927Z = r02;
        if (r42 == null) goto L10;
        this.f3924W = r42.getInt("android:style", 0);
        this.f3925X = r42.getInt("android:theme", 0);
        this.f3926Y = r42.getBoolean("android:cancelable", true);
        this.f3927Z = r42.getBoolean("android:showsDialog", this.f3927Z);
        this.f3928a0 = r42.getInt("android:backStackId", -1);
        return;
    L10:
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // M1.l
    public final void s() {
        this.f3953H = true;
        Dialog r12 = this.f3931d0;
        if (r12 == null) goto L9;
        this.f3932e0 = true;
        r12.setOnDismissListener(null);
        this.f3931d0.dismiss();
        if (this.f3933f0 == true) goto L7;
        onDismiss(this.f3931d0);
    L7:
        this.f3931d0 = null;
        this.f3935h0 = false;
        return;
    }

    @Override // M1.l
    public final void t() {
        this.f3953H = true;
        if (this.f3934g0 == false) goto L5;
    L7:
        this.f3959Q.g(this.f3930c0);
        return;
    L5:
        if (this.f3933f0 == true) goto L7;
        this.f3933f0 = true;
        goto L7
    }

    @Override // M1.l
    public final LayoutInflater u(Bundle r9) {
        LayoutInflater r92 = super.u(r9);
        boolean r02 = this.f3927Z;
        if (r02 == false) goto L46;
        if (this.f3929b0 == true) goto L46;
        if (r02 == false) goto L39;
        if (this.f3935h0 == true) goto L39;
        this.f3929b0 = true;     // Catch: Throwable -> L31
        Dialog r42 = G();     // Catch: Throwable -> L31
        this.f3931d0 = r42;     // Catch: Throwable -> L31
        p r6 = null;
        if (this.f3927Z == false) goto L34;
        int r52 = this.f3924W;     // Catch: Throwable -> L31
        if (r52 == 1) goto L23;
        if (r52 == 2) goto L23;
        if (r52 != 3) goto L24;
        Window r53 = r42.getWindow();     // Catch: Throwable -> L31
        if (r53 == null) goto L23;
        r53.addFlags(24);     // Catch: Throwable -> L31
    L24:
        o r43 = this.f3980x;     // Catch: Throwable -> L31
        if (r43 == null) goto L29;
        r6 = r43.f3988x;     // Catch: Throwable -> L31
    L29:
        if ((r6 instanceof Activity) == false) goto L33;
        this.f3931d0.setOwnerActivity(r6);     // Catch: Throwable -> L31
    L33:
        this.f3931d0.setCancelable(this.f3926Y);     // Catch: Throwable -> L31
        this.f3931d0.setOnCancelListener(this.f3922U);     // Catch: Throwable -> L31
        this.f3931d0.setOnDismissListener(this.f3923V);     // Catch: Throwable -> L31
        this.f3935h0 = true;     // Catch: Throwable -> L31
    L35:
        this.f3929b0 = false;
    L23:
        r42.requestWindowFeature(1);     // Catch: Throwable -> L31
        goto L24
    L34:
        this.f3931d0 = null;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        this.f3929b0 = false;
        throw th;
    L39:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L41;
        Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
    L41:
        Dialog r03 = this.f3931d0;
        if (r03 != null) goto L44;
        return r92;
    L44:
        return r92.cloneInContext(r03.getContext());
    L46:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L51;
        String r04 = "getting layout inflater for DialogFragment " + this;
        if (this.f3927Z == true) goto L50;
        Log.d("FragmentManager", "mShowsDialog = false: " + r04);
        goto L51
    L50:
        Log.d("FragmentManager", "mCreatingDialog = true: " + r04);
    L51:
        return r92;
    }

    @Override // M1.l
    public final void w(Bundle r42) {
        Dialog r02 = this.f3931d0;
        if (r02 == null) goto L5;
        Bundle r03 = r02.onSaveInstanceState();
        r03.putBoolean("android:dialogShowing", false);
        r42.putBundle("android:savedDialogState", r03);
    L5:
        int r04 = this.f3924W;
        if (r04 == 0) goto L8;
        r42.putInt("android:style", r04);
    L8:
        int r05 = this.f3925X;
        if (r05 == 0) goto L11;
        r42.putInt("android:theme", r05);
    L11:
        boolean r06 = this.f3926Y;
        if (r06 == true) goto L14;
        r42.putBoolean("android:cancelable", r06);
    L14:
        boolean r07 = this.f3927Z;
        if (r07 == true) goto L17;
        r42.putBoolean("android:showsDialog", r07);
    L17:
        int r08 = this.f3928a0;
        if (r08 == (-1)) goto L21;
        r42.putInt("android:backStackId", r08);
        return;
    }

    @Override // M1.l
    public final void x() {
        this.f3953H = true;
        Dialog r02 = this.f3931d0;
        if (r02 == null) goto L6;
        this.f3932e0 = false;
        r02.show();
        View r03 = this.f3931d0.getWindow().getDecorView();
        Q.g(r03, this);
        r03.setTag(R.id.view_tree_view_model_store_owner, this);
        r03.setTag(R.id.view_tree_saved_state_registry_owner, this);
        return;
    }

    @Override // M1.l
    public final void y() {
        this.f3953H = true;
        Dialog r02 = this.f3931d0;
        if (r02 == null) goto L6;
        r02.hide();
        return;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface r12) {
    }
}
