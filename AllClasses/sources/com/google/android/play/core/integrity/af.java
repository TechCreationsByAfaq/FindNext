package com.google.android.play.core.integrity;

import V2.A;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
final class af extends A {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ byte[] f10526a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Long f10527b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f10528c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ IntegrityTokenRequest f10529d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f10530e;

    public af(aj r12, TaskCompletionSource r22, byte[] r32, Long r42, Parcelable r52, TaskCompletionSource r6, IntegrityTokenRequest r7) {
        this.f10530e = r12;
        this.f10526a = r32;
        this.f10527b = r42;
        this.f10528c = r6;
        this.f10529d = r7;
        super(r22);
    }

    @Override // V2.A
    public final void a(Exception r32) {
        if ((r32 instanceof V2.f) == false) goto L6;
        super.a(new IntegrityServiceException(-9, r32));
        return;
    L6:
        super.a(r32);
    }

    @Override // V2.A
    public final void b() {
        aj r22 = this.f10530e;     // Catch: RemoteException -> L5
        V2.u r32 = (V2.u) r22.f10540a.f7117n;     // Catch: RemoteException -> L5
        Bundle r23 = aj.a(r22, this.f10526a, this.f10527b, null);     // Catch: RemoteException -> L5
        ai r42 = new ai(this.f10530e, this.f10528c);     // Catch: RemoteException -> L5
        V2.s r33 = (V2.s) r32;     // Catch: RemoteException -> L5
        r33.getClass();     // Catch: RemoteException -> L5
        Parcel r52 = Parcel.obtain();     // Catch: RemoteException -> L5
        r52.writeInterfaceToken(r33.f7099b);     // Catch: RemoteException -> L5
        int r6 = V2.l.f7122a;     // Catch: RemoteException -> L5
        r52.writeInt(1);     // Catch: RemoteException -> L5
        r23.writeToParcel(r52, 0);     // Catch: RemoteException -> L5
        r52.writeStrongBinder(r42);     // Catch: RemoteException -> L5
        r33.b(2, r52);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        aj r34 = this.f10530e;
        IntegrityTokenRequest r43 = this.f10529d;
        aj.f(r34).a(e, "requestIntegrityToken(%s)", new Object[]{r43});
        this.f10528c.trySetException(new IntegrityServiceException(-100, e));
    }
}
