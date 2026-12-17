package com.google.android.gms.internal.location;

import I2.b;
import Q2.C0455j;
import Q2.InterfaceC0454i;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.common.api.internal.C0860u;
import com.google.android.gms.common.api.internal.C0861v;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.m;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzci extends m {
    public static final /* synthetic */ int zza = 0;

    public zzci(Activity r7) {
        super(r7, r7, zzbi.zzb, e.j, l.f10309c);
    }

    @Override // com.google.android.gms.common.api.m
    public final String getApiFallbackAttributionTag(Context r12) {
        return null;
    }

    public final Task<Void> removeOrientationUpdates(InterfaceC0454i r32) {
        return doUnregisterEventListener(b.x(r32, InterfaceC0454i.class.getSimpleName()), 2440).continueWith(zzcm.zza, zzck.zza);
    }

    public final Task<Void> requestOrientationUpdates(final C0455j r22, Executor r32, InterfaceC0454i r42) {
        final C0857q r33 = b.w(r42, InterfaceC0454i.class.getSimpleName(), r32);
        InterfaceC0862w r43 = new zzcl(r33, r22);
        InterfaceC0862w r23 = new zzcj(r33);
        C0860u r02 = C0861v.a();
        r02.f10300a = r43;
        r02.f10301b = r23;
        r02.f10302c = r33;
        r02.f10304e = 2434;
        return doRegisterEventListener(r02.a());
    }

    public zzci(Context r7) {
        super(r7, null, zzbi.zzb, e.j, l.f10309c);
    }
}
