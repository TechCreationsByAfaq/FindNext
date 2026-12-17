package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.AbstractC0840c;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.common.api.internal.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0845e extends BasePendingResult implements InterfaceC0846f {
    private final com.google.android.gms.common.api.i api;
    private final AbstractC0840c clientKey;

    public AbstractC0845e(com.google.android.gms.common.api.i r22, com.google.android.gms.common.api.p r32) {
        com.google.android.gms.common.internal.I.h(r32, "GoogleApiClient must not be null");
        super(r32);
        com.google.android.gms.common.internal.I.h(r22, "Api must not be null");
        this.clientKey = r22.f10168b;
        this.api = r22;
    }

    public abstract void doExecute(InterfaceC0839b r12);

    public final com.google.android.gms.common.api.i getApi() {
        return this.api;
    }

    public final AbstractC0840c getClientKey() {
        return this.clientKey;
    }

    public void onSetFailedResult(com.google.android.gms.common.api.v r12) {
    }

    public final void run(InterfaceC0839b r52) {
        doExecute(r52);     // Catch: RemoteException -> L5 DeadObjectException -> L8
        return;
    L8:
        e = move-exception;
        setFailedResult(new Status(8, e.getLocalizedMessage(), null, null));
        throw e;
    L5:
        e = move-exception;
        setFailedResult(new Status(8, e.getLocalizedMessage(), null, null));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0846f
    public final void setFailedResult(Status r32) {
        com.google.android.gms.common.internal.I.a("Failed result must not be success", !r32.b());
        com.google.android.gms.common.api.v r33 = createFailedResult(r32);
        setResult(r33);
        onSetFailedResult(r33);
    }
}
