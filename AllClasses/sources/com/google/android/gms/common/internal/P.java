package com.google.android.gms.common.internal;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class P extends G {
    public final /* synthetic */ AbstractC0871f g;

    public P(AbstractC0871f r12, int r22, Bundle r32) {
        this.g = r12;
        super(r12, r22, r32);
    }

    @Override // com.google.android.gms.common.internal.G
    public final boolean a() {
        this.g.zzc.a(com.google.android.gms.common.a.f10146e);
        return true;
    }

    @Override // com.google.android.gms.common.internal.G
    public final void b(com.google.android.gms.common.a r32) {
        AbstractC0871f r02 = this.g;
        if (r02.enableLocalFallback() == true) goto L5;
    L8:
        r02.zzc.a(r32);
        r02.onConnectionFailed(r32);
        return;
    L5:
        if (r02.zzg() == false) goto L8;
        r02.zzf(16);
    }
}
