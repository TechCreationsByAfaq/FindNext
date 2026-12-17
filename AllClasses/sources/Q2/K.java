package Q2;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.location.zzb;
import com.google.android.gms.internal.location.zzc;

/* loaded from: classes.dex */
public abstract class K extends zzb implements L {
    public static L zzb(IBinder r32) {
        IInterface r12 = r32.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        if ((r12 instanceof L) == false) goto L7;
        return (L) r12;
    L7:
        return new J(r32, "com.google.android.gms.location.ILocationListener");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L5;
        Location r13 = (Location) zzc.zza(r22, Location.CREATOR);
        zzc.zzd(r22);
        zzd(r13);
    L10:
        return true;
    L5:
        if (r12 == 2) goto L8;
        return false;
    L8:
        zze();
        goto L10
    }
}
