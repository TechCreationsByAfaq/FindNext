package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import v0.c;

/* loaded from: classes.dex */
final class zze extends zzs {
    public zze() {
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzs
    public final int zza(Context r12, zzr r22, boolean r32) {
        if (r22.zza.getAuthority().lastIndexOf(64) >= 0) goto L5;
        return 3;
    L5:
        if (c.x(r12, "android.permission.INTERACT_ACROSS_USERS") != 0) goto L10;
        return 2;
    L10:
        return 3;
    }
}
