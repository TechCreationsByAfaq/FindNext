package p2;

import android.accounts.Account;
import android.os.Parcel;
import com.google.android.gms.internal.auth.zzb;
import com.google.android.gms.internal.auth.zzc;

/* renamed from: p2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1524b extends zzb implements InterfaceC1525c {
    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L5;
        Account r13 = (Account) zzc.zza(r22, Account.CREATOR);
        zzc.zzb(r22);
        zzb(r13);
    L10:
        return true;
    L5:
        if (r12 == 2) goto L8;
        return false;
    L8:
        boolean r14 = zzc.zzf(r22);
        zzc.zzb(r22);
        zzc(r14);
        goto L10
    }
}
