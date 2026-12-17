package o;

import B3.C0093s;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import i.C1154c;
import i.DialogInterfaceC1157f;

/* renamed from: o.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC1416J implements InterfaceC1422P, DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public DialogInterfaceC1157f f13702a;

    /* renamed from: b, reason: collision with root package name */
    public C1417K f13703b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f13704c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1423Q f13705d;

    public DialogInterfaceOnClickListenerC1416J(C1423Q r12) {
        this.f13705d = r12;
    }

    @Override // o.InterfaceC1422P
    public final int b() {
        return 0;
    }

    @Override // o.InterfaceC1422P
    public final boolean c() {
        DialogInterfaceC1157f r02 = this.f13702a;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.isShowing();
    }

    @Override // o.InterfaceC1422P
    public final Drawable d() {
        return null;
    }

    @Override // o.InterfaceC1422P
    public final void dismiss() {
        DialogInterfaceC1157f r02 = this.f13702a;
        if (r02 == null) goto L6;
        r02.dismiss();
        this.f13702a = null;
        return;
    }

    @Override // o.InterfaceC1422P
    public final void f(CharSequence r12) {
        this.f13704c = r12;
    }

    @Override // o.InterfaceC1422P
    public final void h(Drawable r22) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // o.InterfaceC1422P
    public final void i(int r22) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // o.InterfaceC1422P
    public final void j(int r22) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // o.InterfaceC1422P
    public final void k(int r22) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // o.InterfaceC1422P
    public final void l(int r52, int r6) {
        if (this.f13703b != null) goto L5;
        return;
    L5:
        C1423Q r12 = this.f13705d;
        C0093s r02 = new C0093s(r12.getPopupContext());
        CharSequence r22 = this.f13704c;
        C1154c r32 = (C1154c) r02.f658c;
        if (r22 == null) goto L8;
        r32.f12330d = r22;
    L8:
        C1417K r23 = this.f13703b;
        int r13 = r12.getSelectedItemPosition();
        r32.f12338n = r23;
        r32.f12339o = this;
        r32.f12341q = r13;
        r32.f12340p = true;
        DialogInterfaceC1157f r03 = r02.c();
        this.f13702a = r03;
        AlertController$RecycleListView r04 = r03.f12372f.f12351f;
        AbstractC1414H.d(r04, r52);
        AbstractC1414H.c(r04, r6);
        this.f13702a.show();
    }

    @Override // o.InterfaceC1422P
    public final int m() {
        return 0;
    }

    @Override // o.InterfaceC1422P
    public final CharSequence n() {
        return this.f13704c;
    }

    @Override // o.InterfaceC1422P
    public final void o(ListAdapter r12) {
        this.f13703b = (C1417K) r12;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r42, int r52) {
        C1423Q r43 = this.f13705d;
        r43.setSelection(r52);
        if (r43.getOnItemClickListener() == null) goto L5;
        r43.performItemClick(null, r52, this.f13703b.getItemId(r52));
    L5:
        dismiss();
    }
}
