package com.google.android.gms.common;

import M1.DialogInterfaceOnCancelListenerC0342i;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public class i extends DialogInterfaceOnCancelListenerC0342i {

    /* renamed from: i0, reason: collision with root package name */
    public Dialog f10327i0;

    /* renamed from: j0, reason: collision with root package name */
    public DialogInterface.OnCancelListener f10328j0;

    /* renamed from: k0, reason: collision with root package name */
    public AlertDialog f10329k0;

    public i() {
    }

    @Override // M1.DialogInterfaceOnCancelListenerC0342i
    public final Dialog G() {
        Dialog r02 = this.f10327i0;
        if (r02 != null) goto L13;
        this.f3927Z = false;
        if (this.f10329k0 != null) goto L12;
        M1.o r12 = this.f3980x;
        if (r12 != null) goto L9;
        M1.p r13 = null;
    L10:
        I.g(r13);
        this.f10329k0 = new AlertDialog.Builder(r13).create();
        goto L12
    L9:
        r13 = r12.f3988x;
    L12:
        return this.f10329k0;
    L13:
        return r02;
    }

    @Override // M1.DialogInterfaceOnCancelListenerC0342i, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r22) {
        DialogInterface.OnCancelListener r02 = this.f10328j0;
        if (r02 == null) goto L6;
        r02.onCancel(r22);
        return;
    }
}
