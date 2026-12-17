package K2;

import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class l extends zza {
    public final J2.a b(J2.b r22, String r32, int r42) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        r02.writeString(r32);
        r02.writeInt(r42);
        Parcel r23 = zzB(2, r02);
        J2.a r33 = J2.b.b(r23.readStrongBinder());
        r23.recycle();
        return r33;
    }

    public final J2.a c(J2.b r22, String r32, int r42) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        r02.writeString(r32);
        r02.writeInt(r42);
        Parcel r23 = zzB(4, r02);
        J2.a r33 = J2.b.b(r23.readStrongBinder());
        r23.recycle();
        return r33;
    }

    public final J2.a e(J2.b r22, String r32, boolean r42, long r52) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        r02.writeString(r32);
        r02.writeInt(r42 ? 1 : 0);
        r02.writeLong(r52);
        Parcel r23 = zzB(7, r02);
        J2.a r33 = J2.b.b(r23.readStrongBinder());
        r23.recycle();
        return r33;
    }

    public final J2.a g(J2.b r22, String r32, int r42, J2.b r52) {
        Parcel r02 = zza();
        zzc.zze(r02, r22);
        r02.writeString(r32);
        r02.writeInt(r42);
        zzc.zze(r02, r52);
        Parcel r23 = zzB(8, r02);
        J2.a r33 = J2.b.b(r23.readStrongBinder());
        r23.recycle();
        return r33;
    }
}
