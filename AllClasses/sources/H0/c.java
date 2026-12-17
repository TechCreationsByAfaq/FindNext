package H0;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* loaded from: classes.dex */
public abstract class c {
    public static AutofillId a(ContentCaptureSession r02, AutofillId r12, long r22) {
        return r02.newAutofillId(r12, r22);
    }

    public static ViewStructure b(ContentCaptureSession r02, View r12) {
        return r02.newViewStructure(r12);
    }

    public static ViewStructure c(ContentCaptureSession r02, AutofillId r12, long r22) {
        return r02.newVirtualViewStructure(r12, r22);
    }

    public static void d(ContentCaptureSession r02, ViewStructure r12) {
        r02.notifyViewAppeared(r12);
    }

    public static void e(ContentCaptureSession r02, AutofillId r12, CharSequence r22) {
        r02.notifyViewTextChanged(r12, r22);
    }

    public static void f(ContentCaptureSession r02, AutofillId r12, long[] r22) {
        r02.notifyViewsDisappeared(r12, r22);
    }
}
