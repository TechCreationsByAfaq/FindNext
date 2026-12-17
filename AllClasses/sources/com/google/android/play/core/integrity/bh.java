package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bh extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f10589a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f10590b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10591c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f10592d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f10593e;

    public bh(bn r12, TaskCompletionSource r22, Bundle r32, Activity r42, TaskCompletionSource r52, int r6) {
        this.f10593e = r12;
        this.f10589a = r32;
        this.f10590b = r42;
        this.f10591c = r52;
        this.f10592d = r6;
        super(r12, r22);
    }

    @Override // V2.A
    public final void b() {
        if (bn.k(this.f10593e) == false) goto L11;
        a(new StandardIntegrityException(-2, null));
        return;
    L11:
        bn r22 = this.f10593e;     // Catch: RemoteException -> L8
        V2.e r32 = r22.f10603a;     // Catch: RemoteException -> L8
        V2.p r42 = (V2.p) r32.f7117n;     // Catch: RemoteException -> L8
        Bundle r52 = this.f10589a;     // Catch: RemoteException -> L8
        as r23 = bn.h(r22).a(this.f10590b, this.f10591c, r32);     // Catch: RemoteException -> L8
        V2.n r43 = (V2.n) r42;     // Catch: RemoteException -> L8
        r43.getClass();     // Catch: RemoteException -> L8
        Parcel r33 = Parcel.obtain();     // Catch: RemoteException -> L8
        r33.writeInterfaceToken(r43.f7099b);     // Catch: RemoteException -> L8
        int r6 = V2.l.f7122a;     // Catch: RemoteException -> L8
        r33.writeInt(1);     // Catch: RemoteException -> L8
        r52.writeToParcel(r33, 0);     // Catch: RemoteException -> L8
        r33.writeStrongBinder(r23);     // Catch: RemoteException -> L8
        r43.b(6, r33);     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        bn r34 = this.f10593e;
        int r44 = this.f10592d;
        bn.i(r34).a(e, "requestAndShowDialog(%s)", new Object[]{Integer.valueOf(r44)});
        this.f10591c.trySetException(new StandardIntegrityException(-100, e));
    }
}
