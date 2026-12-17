package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import r2.c;

/* loaded from: classes.dex */
public final class zzap extends AbstractC0877l {
    private final Bundle zze;

    public zzap(Context r8, Looper r9, C0874i r10, c r11, n r12, o r13) {
        super(r8, r9, 128, r10, r12, r13);
        this.zze = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final /* synthetic */ IInterface createServiceInterface(IBinder r32) {
        if (r32 != null) goto L4;
        return null;
    L4:
        IInterface r02 = r32.queryLocalInterface("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferService");
        if ((r02 instanceof zzau) == false) goto L8;
        return (zzau) r02;
    L8:
        return new zzau(r32);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.accounttransfer.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
