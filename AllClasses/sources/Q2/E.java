package Q2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.location.zzb;
import com.google.android.gms.internal.location.zzc;

/* loaded from: classes.dex */
public abstract class E extends zzb implements F {
    public static F zzb(IBinder r32) {
        IInterface r12 = r32.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
        if ((r12 instanceof F) == false) goto L7;
        return (F) r12;
    L7:
        return new D(r32, "com.google.android.gms.location.IDeviceOrientationListener");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L6;
        C0453h r13 = (C0453h) zzc.zza(r22, C0453h.CREATOR);
        zzc.zzd(r22);
        zzd(r13);
        return true;
    L6:
        return false;
    }
}
