package com.google.android.play.core.integrity;

import V2.A;
import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class ag extends A {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f10531a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f10532b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10533c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f10534d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f10535e;

    public ag(aj r12, TaskCompletionSource r22, Bundle r32, Activity r42, TaskCompletionSource r52, int r6) {
        this.f10535e = r12;
        this.f10531a = r32;
        this.f10532b = r42;
        this.f10533c = r52;
        this.f10534d = r6;
        super(r22);
    }

    @Override // V2.A
    public final void b() {
        aj r22 = this.f10535e;     // Catch: RemoteException -> L5
        V2.u r32 = (V2.u) r22.f10540a.f7117n;     // Catch: RemoteException -> L5
        Bundle r42 = this.f10531a;     // Catch: RemoteException -> L5
        as r23 = aj.e(r22).a(this.f10532b, this.f10533c, r22.f10540a);     // Catch: RemoteException -> L5
        V2.s r33 = (V2.s) r32;     // Catch: RemoteException -> L5
        r33.getClass();     // Catch: RemoteException -> L5
        Parcel r52 = Parcel.obtain();     // Catch: RemoteException -> L5
        r52.writeInterfaceToken(r33.f7099b);     // Catch: RemoteException -> L5
        int r6 = V2.l.f7122a;     // Catch: RemoteException -> L5
        r52.writeInt(1);     // Catch: RemoteException -> L5
        r42.writeToParcel(r52, 0);     // Catch: RemoteException -> L5
        r52.writeStrongBinder(r23);     // Catch: RemoteException -> L5
        r33.b(3, r52);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        aj r34 = this.f10535e;
        int r43 = this.f10534d;
        aj.f(r34).a(e, "requestAndShowDialog(%s)", new Object[]{Integer.valueOf(r43)});
        this.f10533c.trySetException(new IntegrityServiceException(-100, e));
    }
}
