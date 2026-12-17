package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;

/* loaded from: classes.dex */
public final class O extends G {
    public final IBinder g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0871f f10364h;

    public O(AbstractC0871f r12, int r22, IBinder r32, Bundle r42) {
        this.f10364h = r12;
        super(r12, r22, r42);
        this.g = r32;
    }

    @Override // com.google.android.gms.common.internal.G
    public final boolean a() {
        IBinder r12 = this.g;
        I.g(r12);     // Catch: RemoteException -> L20
        String r32 = r12.getInterfaceDescriptor();     // Catch: RemoteException -> L20
        AbstractC0871f r42 = this.f10364h;
        if (r42.getServiceDescriptor().equals(r32) == true) goto L8;
        String r13 = r42.getServiceDescriptor();
        int r43 = String.valueOf(r13).length();
        StringBuilder r6 = new StringBuilder((r43 + 34) + String.valueOf(r32).length());
        r6.append("service descriptor mismatch: ");
        r6.append(r13);
        r6.append(" vs. ");
        r6.append(r32);
        Log.w("GmsClient", r6.toString());
        return false;
    L8:
        IInterface r02 = r42.createServiceInterface(r12);
        if (r02 != null) goto L11;
    L19:
        return false;
    L11:
        if (r42.zze(2, 4, r02) == false) goto L13;
    L14:
        r42.zzn(null);
        InterfaceC0867b r03 = r42.zzk();
        r42.getConnectionHint();
        if (r03 == null) goto L24;
        ((InterfaceC0848h) ((C0885u) r42.zzk()).f10441a).c();
        return true;
    L24:
        return true;
    L13:
        if (r42.zze(3, 4, r02) == false) goto L19;
    L20:
        Log.w("GmsClient", "service probably died");
        return false;
    }

    @Override // com.google.android.gms.common.internal.G
    public final void b(com.google.android.gms.common.a r32) {
        AbstractC0871f r02 = this.f10364h;
        if (r02.zzl() == null) goto L5;
        ((InterfaceC0858s) ((C0885u) r02.zzl()).f10441a).e(r32);
    L5:
        r02.onConnectionFailed(r32);
    }
}
