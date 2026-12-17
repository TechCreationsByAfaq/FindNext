package com.google.android.gms.internal.base;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import f5.f;

/* loaded from: classes.dex */
public final class zac {
    private static final ClassLoader zaa = null;

    static {
        zaa = zac.class.getClassLoader();
    }

    private zac() {
    }

    public static Parcelable zaa(Parcel r12, Parcelable.Creator r22) {
        if (r12.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r22.createFromParcel(r12);
    }

    public static void zab(Parcel r22) {
        int r23 = r22.dataAvail();
        if (r23 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException(f.q(r23, "Parcel data not fully consumed, unread size: "));
    }

    public static void zac(Parcel r22, Parcelable r32) {
        if (r32 != null) goto L6;
        r22.writeInt(0);
        return;
    L6:
        r22.writeInt(1);
        r32.writeToParcel(r22, 0);
    }

    public static void zad(Parcel r02, IInterface r12) {
        if (r12 != null) goto L5;
        r02.writeStrongBinder(null);
        return;
    L5:
        r02.writeStrongBinder(r12.asBinder());
    }
}
