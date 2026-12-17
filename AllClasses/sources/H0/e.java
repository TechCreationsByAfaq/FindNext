package H0;

import E0.Q;
import T3.A;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.Objects;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2761a;

    /* renamed from: b, reason: collision with root package name */
    public final View f2762b;

    public e(ContentCaptureSession r12, View r22) {
        this.f2761a = r12;
        this.f2762b = r22;
    }

    public final AutofillId a(long r32) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        ContentCaptureSession r02 = Q.e(this.f2761a);
        a r12 = A.x(this.f2762b);
        Objects.requireNonNull(r12);
        return c.a(r02, D3.i.h(r12.f2760a), r32);
    L6:
        return null;
    }
}
