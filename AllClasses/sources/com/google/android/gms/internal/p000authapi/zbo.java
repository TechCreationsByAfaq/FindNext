package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import c5.p0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import q2.C1570a;

/* loaded from: classes.dex */
public final class zbo extends AbstractC0877l {
    private final C1570a zba;

    public zbo(Context r8, Looper r9, C0874i r10, C1570a r11, n r12, o r13) {
        super(r8, r9, 68, r10, r12, r13);
        if (r11 != null) goto L5;
        r11 = C1570a.f14946c;
    L5:
        p0 r82 = new p0(20, false);
        r82.f10032b = Boolean.FALSE;
        C1570a r92 = C1570a.f14946c;
        r11.getClass();
        r82.f10032b = Boolean.valueOf(r11.f14947a);
        r82.f10033c = r11.f14948b;
        r82.f10033c = zbbj.zba();
        this.zba = new C1570a(r82);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final /* synthetic */ IInterface createServiceInterface(IBinder r32) {
        if (r32 != null) goto L4;
        return null;
    L4:
        IInterface r02 = r32.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if ((r02 instanceof zbt) == false) goto L8;
        return (zbt) r02;
    L8:
        return new zbt(r32);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Bundle getGetServiceRequestExtraArgs() {
        C1570a r02 = this.zba;
        r02.getClass();
        Bundle r12 = new Bundle();
        r12.putString("consumer_package", null);
        r12.putBoolean("force_save_dialog", r02.f14947a);
        r12.putString("log_session_id", r02.f14948b);
        return r12;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    public final C1570a zba() {
        return this.zba;
    }
}
