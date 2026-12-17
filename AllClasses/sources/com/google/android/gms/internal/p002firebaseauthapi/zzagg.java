package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* loaded from: classes.dex */
final class zzagg extends BroadcastReceiver {
    private final String zza;
    private final /* synthetic */ zzagc zzb;

    public zzagg(zzagc r12, String r22) {
        Objects.requireNonNull(r12);
        this.zzb = r12;
        this.zza = r22;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r32, Intent r42) {
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(r42.getAction()) == false) goto L18;
        Bundle r43 = r42.getExtras();
        if (((Status) r43.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).f10163a != 0) goto L16;
        String r44 = (String) r43.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
        zzagj r02 = (zzagj) zzagc.zza(this.zzb).get(this.zza);
        if (r02 != null) goto L10;
        zzagc.zza().c("Verification code received with no active retrieval session.", new Object[0]);
        goto L16
    L10:
        String r45 = zzagc.zza(r44);
        r02.zze = r45;
        if (r45 != null) goto L14;
        zzagc.zza().c("Unable to extract verification code.", new Object[0]);
        goto L16
    L14:
        if (zzac.zzc(r02.zzd) == true) goto L16;
        zzagc.zzb(this.zzb, this.zza);
    L16:
        r32.getApplicationContext().unregisterReceiver(this);
        return;
    }
}
