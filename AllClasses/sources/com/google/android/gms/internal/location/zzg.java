package com.google.android.gms.internal.location;

import Q2.C;
import android.app.PendingIntent;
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
import com.google.android.gms.common.internal.I;

/* loaded from: classes.dex */
public final class zzg extends AbstractC0877l {
    public zzg(Context r8, Looper r9, C0874i r10, InterfaceC0848h r11, InterfaceC0858s r12) {
        super(r8, r9, 23, r10, r11, r12);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final /* synthetic */ IInterface createServiceInterface(IBinder r32) {
        if (r32 != null) goto L4;
        return null;
    L4:
        IInterface r02 = r32.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if ((r02 instanceof zzv) == false) goto L8;
        return (zzv) r02;
    L8:
        return new zzu(r32);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final c[] getApiFeatures() {
        return C.f5766i;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle r02 = new Bundle();
        r02.putString("client_name", "activity_recognition");
        return r02;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }

    public final void zzp(PendingIntent r22) {
        I.g(r22);
        ((zzv) getService()).zzl(r22);
    }
}
