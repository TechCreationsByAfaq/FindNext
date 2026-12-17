package com.google.android.gms.internal.fido;

import L2.b;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;

/* loaded from: classes.dex */
public final class zzk extends AbstractC0877l {
    public zzk(Context r8, Looper r9, C0874i r10, n r11, o r12) {
        super(r8, r9, 149, r10, r11, r12);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final /* synthetic */ IInterface createServiceInterface(IBinder r32) {
        if (r32 != null) goto L4;
        return null;
    L4:
        IInterface r02 = r32.queryLocalInterface("com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedService");
        if ((r02 instanceof zzn) == false) goto L8;
        return (zzn) r02;
    L8:
        return new zzn(r32);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final c[] getApiFeatures() {
        return new c[]{b.f3519b, b.f3520c, b.f3521d};
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle r02 = new Bundle();
        r02.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.privileged.START");
        return r02;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 13000000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.fido.fido2.privileged.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
