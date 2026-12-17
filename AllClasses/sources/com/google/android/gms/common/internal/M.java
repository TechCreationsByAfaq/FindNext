package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class M extends zzb {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0871f f10360a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10361b;

    public M(AbstractC0871f r22, int r32) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.f10360a = r22;
        this.f10361b = r32;
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int r7, Parcel r8, Parcel r9, int r10) {
        int r02 = this.f10361b;
        if (r7 != 1) goto L5;
        int r72 = r8.readInt();
        IBinder r32 = r8.readStrongBinder();
        Bundle r42 = (Bundle) zzc.zzb(r8, Bundle.CREATOR);
        zzc.zzf(r8);
        I.h(this.f10360a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f10360a.onPostInitHandler(r72, r32, r42, r02);
        this.f10360a = null;
    L13:
        r9.writeNoException();
        return true;
    L5:
        if (r7 != 2) goto L7;
        r8.readInt();
        Bundle r73 = (Bundle) zzc.zzb(r8, Bundle.CREATOR);
        zzc.zzf(r8);
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        goto L13
    L7:
        if (r7 == 3) goto L10;
        return false;
    L10:
        int r74 = r8.readInt();
        IBinder r33 = r8.readStrongBinder();
        Q r43 = (Q) zzc.zzb(r8, Q.CREATOR);
        zzc.zzf(r8);
        AbstractC0871f r82 = this.f10360a;
        I.h(r82, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        I.g(r43);
        r82.zzc(r43);
        Bundle r83 = r43.f10365a;
        I.h(this.f10360a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f10360a.onPostInitHandler(r74, r33, r83, r02);
        this.f10360a = null;
        goto L13
    }
}
