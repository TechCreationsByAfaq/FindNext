package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import t2.r;

/* loaded from: classes.dex */
public final class zbx extends AbstractC0877l {
    private final Bundle zba;

    public zbx(Context r8, Looper r9, r r10, C0874i r11, InterfaceC0848h r12, InterfaceC0858s r13) {
        super(r8, r9, 223, r11, r12, r13);
        this.zba = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final /* synthetic */ IInterface createServiceInterface(IBinder r32) {
        if (r32 != null) goto L4;
        return null;
    L4:
        IInterface r02 = r32.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
        if ((r02 instanceof zbad) == false) goto L8;
        return (zbad) r02;
    L8:
        return new zbad(r32);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final c[] getApiFeatures() {
        return zbbi.zbi;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.zba;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.identity.service.credentialsaving.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
