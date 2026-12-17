package M1;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: M1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0339f implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0342i f3918a;

    public DialogInterfaceOnCancelListenerC0339f(DialogInterfaceOnCancelListenerC0342i r12) {
        this.f3918a = r12;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r22) {
        DialogInterfaceOnCancelListenerC0342i r23 = this.f3918a;
        Dialog r02 = r23.f3931d0;
        if (r02 == null) goto L6;
        r23.onCancel(r02);
        return;
    }
}
