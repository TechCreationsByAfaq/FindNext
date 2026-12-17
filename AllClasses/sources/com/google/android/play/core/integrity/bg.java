package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class bg extends bm {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f10584a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f10585b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f10586c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10587d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f10588e;

    public bg(bn r12, TaskCompletionSource r22, int r32, String r42, long r52, long r7, TaskCompletionSource r9) {
        this.f10588e = r12;
        this.f10584a = r42;
        this.f10585b = r52;
        this.f10586c = r7;
        this.f10587d = r9;
        super(r12, r22);
    }

    @Override // V2.A
    public final void b() {
        if (bn.k(this.f10588e) == false) goto L11;
        a(new StandardIntegrityException(-2, null));
        return;
    L11:
        bn r32 = this.f10588e;     // Catch: RemoteException -> L6
        V2.p r22 = (V2.p) r32.f10603a.f7117n;     // Catch: RemoteException -> L6
        Bundle r33 = bn.a(r32, this.f10584a, this.f10585b, this.f10586c, 0);     // Catch: RemoteException -> L6
        bk r42 = new bk(this.f10588e, this.f10587d, this.f10585b);     // Catch: RemoteException -> L6
        V2.n r23 = (V2.n) r22;     // Catch: RemoteException -> L6
        r23.getClass();     // Catch: RemoteException -> L6
        Parcel r52 = Parcel.obtain();     // Catch: RemoteException -> L6
        r52.writeInterfaceToken(r23.f7099b);     // Catch: RemoteException -> L6
        int r6 = V2.l.f7122a;     // Catch: RemoteException -> L6
        r52.writeInt(1);     // Catch: RemoteException -> L6
        r33.writeToParcel(r52, 0);     // Catch: RemoteException -> L6
        r52.writeStrongBinder(r42);     // Catch: RemoteException -> L6
        r23.b(3, r52);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        bn r34 = this.f10588e;
        String r43 = this.f10584a;
        bn.i(r34).a(e, "requestExpressIntegrityToken(%s, %s)", new Object[]{r43, Long.valueOf(this.f10585b)});
        this.f10587d.trySetException(new StandardIntegrityException(-100, e));
    }
}
