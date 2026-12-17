package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;

/* renamed from: com.google.android.gms.common.api.internal.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0850j extends zab implements InterfaceC0851k {
    public AbstractBinderC0850j() {
        super("com.google.android.gms.common.api.internal.IStatusCallback");
    }

    public static InterfaceC0851k asInterface(IBinder r32) {
        if (r32 != null) goto L5;
        return null;
    L5:
        IInterface r12 = r32.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
        if ((r12 instanceof InterfaceC0851k) == false) goto L10;
        return (InterfaceC0851k) r12;
    L10:
        return new N(r32, "com.google.android.gms.common.api.internal.IStatusCallback");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        Status r13 = (Status) zac.zaa(r22, Status.CREATOR);
        zac.zab(r22);
        onResult(r13);
        return true;
    L6:
        return false;
    }
}
