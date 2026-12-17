package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.c;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import o2.AbstractC1498d;
import p2.AbstractBinderC1527e;
import p2.C1526d;
import p2.InterfaceC1528f;

/* loaded from: classes.dex */
public final class zzam extends AbstractC0877l {
    public zzam(Context r8, Looper r9, C0874i r10, n r11, o r12) {
        super(r8, r9, 120, r10, r11, r12);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final IInterface createServiceInterface(IBinder r42) {
        int r02 = AbstractBinderC1527e.f14872a;
        if (r42 != null) goto L5;
        return null;
    L5:
        IInterface r12 = r42.queryLocalInterface("com.google.android.gms.auth.account.IWorkAccountService");
        if ((r12 instanceof InterfaceC1528f) == false) goto L9;
        return (InterfaceC1528f) r12;
    L9:
        return new C1526d(r42, "com.google.android.gms.auth.account.IWorkAccountService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final c[] getApiFeatures() {
        return new c[]{AbstractC1498d.f14118d};
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.account.IWorkAccountService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.account.workaccount.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
