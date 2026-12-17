package f0;

import E0.B;
import android.view.autofill.AutofillManager;

/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final B f11886a;

    /* renamed from: b, reason: collision with root package name */
    public final f f11887b;

    /* renamed from: c, reason: collision with root package name */
    public final AutofillManager f11888c;

    public a(B r22, f r32) {
        this.f11886a = r22;
        this.f11887b = r32;
        AutofillManager r33 = com.mapbox.common.location.e.h(r22.getContext().getSystemService(com.mapbox.common.location.e.k()));
        if (r33 == null) goto L7;
        this.f11888c = r33;
        com.mapbox.common.location.e.l(r22);
        return;
    L7:
        throw new IllegalStateException("Autofill service could not be located.");
    }
}
