package com.google.android.gms.internal.p001authapiphone;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import f5.f;

/* loaded from: classes.dex */
public final class zzc {
    private static final ClassLoader zza = null;

    static {
        zza = zzc.class.getClassLoader();
    }

    private zzc() {
    }

    public static Parcelable zza(Parcel r12, Parcelable.Creator r22) {
        if (r12.readInt() != 0) goto L7;
        return null;
    L7:
        return (Parcelable) r22.createFromParcel(r12);
    }

    public static void zzb(Parcel r22) {
        int r23 = r22.dataAvail();
        if (r23 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException(f.q(r23, "Parcel data not fully consumed, unread size: "));
    }

    public static void zzc(Parcel r02, IInterface r12) {
        r02.writeStrongBinder(r12.asBinder());
    }
}
