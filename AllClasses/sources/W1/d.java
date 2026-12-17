package w1;

import B3.C0091p;
import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import u.q0;

/* loaded from: classes.dex */
public final class d extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0091p f16339a;

    public d(InputConnection r12, C0091p r22) {
        this.f16339a = r22;
        super(r12, false);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo r42, int r52, Bundle r6) {
        q0 r02 = null;
        if (r42 == null) goto L10;
        if (Build.VERSION.SDK_INT < 25) goto L10;
        r02 = new q0(new f(r42));
    L10:
        if (this.f16339a.h(r02, r52, r6) == false) goto L14;
        return true;
    L14:
        return super.commitContent(r42, r52, r6);
    }
}
