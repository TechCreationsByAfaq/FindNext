package M1;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: M1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC0340g implements DialogInterface.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0342i f3919a;

    public DialogInterfaceOnDismissListenerC0340g(DialogInterfaceOnCancelListenerC0342i r12) {
        this.f3919a = r12;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface r22) {
        DialogInterfaceOnCancelListenerC0342i r23 = this.f3919a;
        Dialog r02 = r23.f3931d0;
        if (r02 == null) goto L6;
        r23.onDismiss(r02);
        return;
    }
}
