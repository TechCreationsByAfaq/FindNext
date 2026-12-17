package com.google.android.gms.internal.fido;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import f5.f;
import java.util.ArrayList;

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

    public static ArrayList zzb(Parcel r12) {
        return r12.readArrayList(zzb);
    }

    public static void zzc(Parcel r22) {
        int r23 = r22.dataAvail();
        if (r23 > 0) goto L6;
        return;
    L6:
        throw new BadParcelableException(f.q(r23, "Parcel data not fully consumed, unread size: "));
    }

    public static void zzd(Parcel r22, Parcelable r32) {
        if (r32 != null) goto L6;
        r22.writeInt(0);
        return;
    L6:
        r22.writeInt(1);
        r32.writeToParcel(r22, 0);
    }
}
