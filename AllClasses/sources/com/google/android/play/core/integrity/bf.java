package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bf extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f10581a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10582b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f10583c;

    public bf(bn r12, TaskCompletionSource r22, int r32, long r42, TaskCompletionSource r6) {
        this.f10583c = r12;
        this.f10581a = r42;
        this.f10582b = r6;
        super(r12, r22);
    }

    @Override // V2.A
    public final void b() {
        if (bn.k(this.f10583c) == false) goto L11;
        a(new StandardIntegrityException(-2, null));
        return;
    L11:
        bn r22 = this.f10583c;     // Catch: RemoteException -> L6
        V2.p r32 = (V2.p) r22.f10603a.f7117n;     // Catch: RemoteException -> L6
        Bundle r23 = bn.b(r22, this.f10581a, 0);     // Catch: RemoteException -> L6
        bl r42 = new bl(this.f10583c, this.f10582b);     // Catch: RemoteException -> L6
        V2.n r33 = (V2.n) r32;     // Catch: RemoteException -> L6
        r33.getClass();     // Catch: RemoteException -> L6
        Parcel r52 = Parcel.obtain();     // Catch: RemoteException -> L6
        r52.writeInterfaceToken(r33.f7099b);     // Catch: RemoteException -> L6
        int r6 = V2.l.f7122a;     // Catch: RemoteException -> L6
        r52.writeInt(1);     // Catch: RemoteException -> L6
        r23.writeToParcel(r52, 0);     // Catch: RemoteException -> L6
        r52.writeStrongBinder(r42);     // Catch: RemoteException -> L6
        r33.b(2, r52);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        bn r34 = this.f10583c;
        long r43 = this.f10581a;
        bn.i(r34).a(e, "warmUpIntegrityToken(%s)", new Object[]{Long.valueOf(r43)});
        this.f10582b.trySetException(new StandardIntegrityException(-100, e));
    }
}
