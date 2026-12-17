package com.google.android.gms.common;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public class b extends DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    public Dialog f10314a;

    /* renamed from: b, reason: collision with root package name */
    public DialogInterface.OnCancelListener f10315b;

    /* renamed from: c, reason: collision with root package name */
    public AlertDialog f10316c;

    public b() {
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r22) {
        DialogInterface.OnCancelListener r02 = this.f10315b;
        if (r02 == null) goto L6;
        r02.onCancel(r22);
        return;
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle r22) {
        Dialog r23 = this.f10314a;
        if (r23 != null) goto L9;
        setShowsDialog(false);
        if (this.f10316c != null) goto L8;
        Activity r02 = getActivity();
        I.g(r02);
        this.f10316c = new AlertDialog.Builder(r02).create();
    L8:
        return this.f10316c;
    L9:
        return r23;
    }
}
