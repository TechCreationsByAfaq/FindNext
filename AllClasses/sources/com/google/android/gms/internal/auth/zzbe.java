package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import q2.AbstractC1572c;
import q2.C1573d;

/* loaded from: classes.dex */
public final class zzbe extends AbstractC0877l {
    private final Bundle zze;

    public zzbe(Context r8, Looper r9, C0874i r10, C1573d r11, InterfaceC0848h r12, InterfaceC0858s r13) {
        super(r8, r9, 16, r10, r12, r13);
        if (r11 != null) goto L5;
        Bundle r82 = new Bundle();
    L6:
        this.zze = r82;
        return;
    L5:
        r82 = new Bundle(r11.f14953a);
        goto L6
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final /* synthetic */ IInterface createServiceInterface(IBinder r32) {
        if (r32 != null) goto L4;
        return null;
    L4:
        IInterface r02 = r32.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        if ((r02 instanceof zzbh) == false) goto L8;
        return (zzbh) r02;
    L8:
        return new zzbh(r32);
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
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final boolean requiresSignIn() {
        C0874i r02 = getClientSettings();
        r02.getClass();
        if (TextUtils.isEmpty(null) == true) goto L12;
        i r12 = AbstractC1572c.f14951a;
        if (r02.f10395c.get(r12) != null) goto L11;
        if (r02.f10393a.isEmpty() == true) goto L14;
        return true;
    L14:
        return false;
    L11:
        throw new ClassCastException();
    L12:
        return false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
