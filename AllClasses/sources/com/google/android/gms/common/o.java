package com.google.android.gms.common;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.Z;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class o extends zzb implements Z {

    /* renamed from: a, reason: collision with root package name */
    public final int f10466a;

    public o(byte[] r32) {
        super("com.google.android.gms.common.internal.ICertData");
        if (r32.length != 25) goto L5;
        boolean r02 = true;
    L6:
        I.b(r02);
        this.f10466a = Arrays.hashCode(r32);
        return;
    L5:
        r02 = false;
        goto L6
    }

    public static byte[] c(String r12) {
        return r12.getBytes("ISO-8859-1");
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public abstract byte[] b();

    public final boolean equals(Object r42) {
        if ((r42 instanceof Z) == true) goto L13;
        return false;
    L13:
        Z r43 = (Z) r42;     // Catch: RemoteException -> L10
        if (((o) r43).f10466a == this.f10466a) goto L8;
        return false;
    L8:
        byte[] r44 = (byte[]) J2.b.c(new J2.b(((o) r43).b()));     // Catch: RemoteException -> L10
        return Arrays.equals(b(), r44);
    L10:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        return false;
    }

    public final int hashCode() {
        return this.f10466a;
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L5;
        J2.b r43 = new J2.b(b());
        r32.writeNoException();
        zzc.zze(r32, r43);
    L10:
        return true;
    L5:
        if (r12 == 2) goto L8;
        return false;
    L8:
        r32.writeNoException();
        r32.writeInt(this.f10466a);
        goto L10
    }
}
