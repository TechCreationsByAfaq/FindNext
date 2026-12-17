package w1;

import B3.C0091p;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import u.q0;

/* loaded from: classes.dex */
public final class e extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0091p f16340a;

    public e(InputConnection r12, C0091p r22) {
        this.f16340a = r22;
        super(r12, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String r12, Bundle r13) {
        C0091p r02 = this.f16340a;
        boolean r22 = false;
        r22 = false;
        r22 = false;
        r22 = false;
        if (r13 != null) goto L6;
    L48:
        if (r22 == false) goto L51;
        return true;
    L51:
        return super.performPrivateCommand(r12, r13);
    L6:
        if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", r12) == false) goto L9;
        Object[] r32 = false;
    L12:
        if (r32 == false) goto L16;
        String r52 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    L54:
        ResultReceiver r53 = (ResultReceiver) r13.getParcelable(r52);     // Catch: Throwable -> L14
        if (r32 == false) goto L22;
        String r6 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    L52:
        Uri r62 = (Uri) r13.getParcelable(r6);     // Catch: Throwable -> L20
        if (r32 == false) goto L26;
        String r7 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    L27:
        ClipDescription r72 = (ClipDescription) r13.getParcelable(r7);     // Catch: Throwable -> L20
        if (r32 == false) goto L30;
        String r8 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    L31:
        Uri r82 = (Uri) r13.getParcelable(r8);     // Catch: Throwable -> L20
        if (r32 == false) goto L34;
        String r9 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    L35:
        int r92 = r13.getInt(r9);     // Catch: Throwable -> L20
        if (r32 == false) goto L38;
        String r33 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    L39:
        Bundle r34 = (Bundle) r13.getParcelable(r33);     // Catch: Throwable -> L20
        if (r62 == null) goto L43;
        if (r72 == null) goto L43;
        r22 = r02.h(new q0(r62, r72, r82), r92, r34);     // Catch: Throwable -> L20
    L43:
        if (r53 == null) goto L48;
        r53.send(r22 ? 1 : 0, null);
        goto L48
    L38:
        r33 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
        goto L39
    L34:
        r9 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
        goto L35
    L30:
        r8 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
        goto L31
    L26:
        r7 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    L20:
        th = th;
    L45:
        if (r53 == null) goto L47;
        r53.send(0, null);
    L47:
        throw th;
    L22:
        r6 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    L14:
        th = th;
        r53 = null;
        goto L45
    L16:
        r52 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
        goto L54
    L9:
        if (TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", r12) == false) goto L48;
        r32 = true;
        goto L12
    }
}
