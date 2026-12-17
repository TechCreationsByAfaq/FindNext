package com.google.android.recaptcha.internal;

import D3.i;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* loaded from: classes.dex */
public final class zzib implements zzih {
    private final Context zza;

    public zzib(Context r12) {
        this.zza = r12;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] r12) {
        return zzie.zza(this, r12);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final Object zza(Object... r13) {
        IntentFilter r12 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        if (Build.VERSION.SDK_INT < 33) goto L5;
        Intent r14 = i.g(this.zza, r12);
    L6:
        if (r14 == null) goto L13;
        int r22 = r14.getIntExtra("health", -1);
        int r42 = r14.getIntExtra("level", -1);
        int r52 = r14.getIntExtra("plugged", -1);
        boolean r6 = r14.getBooleanExtra("present", false);
        int r7 = r14.getIntExtra("scale", -1);
        int r8 = r14.getIntExtra("status", -1);
        String r9 = r14.getStringExtra("technology");
        if (r9 != null) goto L10;
        r9 = "";
    L10:
        int r10 = r14.getIntExtra("temperature", -1);
        int r15 = r14.getIntExtra("voltage", -1);
        return new Object[]{Integer.valueOf(r22), Integer.valueOf(r42), Integer.valueOf(r52), Boolean.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r8), r9, Integer.valueOf(r10), Integer.valueOf(r15)};
    L13:
        throw new zzce(7, 19, null);
    L5:
        r14 = this.zza.registerReceiver(null, r12);
        goto L6
    }
}
