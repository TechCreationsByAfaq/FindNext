package com.google.android.gms.internal.location;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class zzc {
    public static final /* synthetic */ int zza = 0;
    private static final ClassLoader zzb = null;

    static {
        zzb = zzc.class.getClassLoader();
    }

    private zzc() {
    }

    public static Parcelable zza(Parcel r12, Parcelable.Creator r22) {
        if (r12.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r22.createFromParcel(r12);
    }

    public static void zzb(Parcel r22, Parcelable r32) {
        if (r32 != null) goto L6;
        r22.writeInt(0);
        return;
    L6:
        r22.writeInt(1);
        r32.writeToParcel(r22, 0);
    }

    public static void zzc(Parcel r02, IInterface r12) {
        r02.writeStrongBinder(r12.asBinder());
    }

    public static void zzd(Parcel r32) {
        int r33 = r32.dataAvail();
        if (r33 > 0) goto L5;
        return;
    L5:
        StringBuilder r22 = new StringBuilder(String.valueOf(r33).length() + 45);
        r22.append("Parcel data not fully consumed, unread size: ");
        r22.append(r33);
        throw new BadParcelableException(r22.toString());
    }
}
