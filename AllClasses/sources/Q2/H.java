package Q2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.location.zzb;
import com.google.android.gms.internal.location.zzc;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* loaded from: classes.dex */
public abstract class H extends zzb implements I {
    public static I zzb(IBinder r32) {
        IInterface r12 = r32.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        if ((r12 instanceof I) == false) goto L7;
        return (I) r12;
    L7:
        return new G(r32, "com.google.android.gms.location.ILocationCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L5;
        LocationResult r13 = (LocationResult) zzc.zza(r22, LocationResult.CREATOR);
        zzc.zzd(r22);
        zzd(r13);
    L13:
        return true;
    L5:
        if (r12 != 2) goto L7;
        LocationAvailability r14 = (LocationAvailability) zzc.zza(r22, LocationAvailability.CREATOR);
        zzc.zzd(r22);
        zze(r14);
        goto L13
    L7:
        if (r12 == 3) goto L10;
        return false;
    L10:
        zzf();
        goto L13
    }
}
