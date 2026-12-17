package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class P extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public TaskCompletionSource f10205e;

    public static P d(Activity r32) {
        InterfaceC0854n r33 = AbstractC0853m.getFragment(r32);
        P r12 = (P) r33.e(P.class, "GmsAvailabilityHelper");
        if (r12 != null) goto L5;
        P r13 = new P(r33, GoogleApiAvailability.getInstance());
        r13.f10205e = new TaskCompletionSource();
        r13.mLifecycleFragment.c("GmsAvailabilityHelper", r13);
        return r13;
    L5:
        if (r12.f10205e.getTask().isComplete() == false) goto L7;
        r12.f10205e = new TaskCompletionSource();
    L7:
        return r12;
    }

    @Override // com.google.android.gms.common.api.internal.l0
    public final void a(com.google.android.gms.common.a r6, int r7) {
        String r72 = r6.f10150d;
        if (r72 != null) goto L5;
        r72 = "Error connecting to Google Play services";
    L5:
        this.f10205e.setException(new com.google.android.gms.common.api.j(new Status(r6.f10148b, r72, r6.f10149c, r6)));
    }

    @Override // com.google.android.gms.common.api.internal.l0
    public final void b() {
        Activity r02 = this.mLifecycleFragment.f();
        if (r02 != null) goto L6;
        this.f10205e.trySetException(new com.google.android.gms.common.api.j(new Status(8, null, null, null)));
        return;
    L6:
        int r03 = this.f10287d.isGooglePlayServicesAvailable(r02);
        if (r03 != 0) goto L11;
        this.f10205e.trySetResult(null);
        return;
    L11:
        if (this.f10205e.getTask().isComplete() == true) goto L14;
        c(new com.google.android.gms.common.a(r03, null), 0);
        return;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0853m
    public final void onDestroy() {
        super.onDestroy();
        this.f10205e.trySetException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }
}
