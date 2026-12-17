package com.google.android.gms.internal.location;

import Q2.InterfaceC0456k;
import android.os.Parcel;
import android.os.Parcelable;
import f5.f;
import java.util.Locale;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzek extends AbstractC1960a implements InterfaceC0456k {
    public static final Parcelable.Creator<zzek> CREATOR = null;
    private final String zza;
    private final long zzb;
    private final short zzc;
    private final double zzd;
    private final double zze;
    private final float zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;

    static {
        CREATOR = new zzel();
    }

    public zzek(String r32, int r42, short r52, double r6, double r8, float r10, long r11, int r13, int r14) {
        if (r32 == null) goto L29;
        if (r32.length() > 100) goto L29;
        if (r10 > 0.0f) goto L9;
        StringBuilder r53 = new StringBuilder(String.valueOf(r10).length() + 16);
        r53.append("invalid radius: ");
        r53.append(r10);
        throw new IllegalArgumentException(r53.toString());
    L9:
        if (r6 <= 90.0d) goto L11;
    L24:
        StringBuilder r54 = new StringBuilder(String.valueOf(r6).length() + 18);
        r54.append("invalid latitude: ");
        r54.append(r6);
        throw new IllegalArgumentException(r54.toString());
    L11:
        if (r6 < (-90.0d)) goto L24;
        if (r8 <= 180.0d) goto L15;
    L22:
        StringBuilder r55 = new StringBuilder(String.valueOf(r8).length() + 19);
        r55.append("invalid longitude: ");
        r55.append(r8);
        throw new IllegalArgumentException(r55.toString());
    L15:
        if (r8 < (-180.0d)) goto L22;
        int r02 = r42 & 7;
        if (r02 == 0) goto L20;
        this.zzc = r52;
        this.zza = r32;
        this.zzd = r6;
        this.zze = r8;
        this.zzf = r10;
        this.zzb = r11;
        this.zzg = r02;
        this.zzh = r13;
        this.zzi = r14;
        return;
    L20:
        StringBuilder r62 = new StringBuilder(String.valueOf(r42).length() + 35);
        r62.append("No supported transition specified: ");
        r62.append(r42);
        throw new IllegalArgumentException(r62.toString());
    L29:
        throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(r32)));
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzek) == false) goto L18;
        zzek r82 = (zzek) r8;
        if (this.zzf != r82.zzf) goto L18;
        if (this.zzd != r82.zzd) goto L18;
        if (this.zze != r82.zze) goto L18;
        if (this.zzc != r82.zzc) goto L18;
        if (this.zzg != r82.zzg) goto L18;
        return true;
    L18:
        return false;
    }

    public final long getExpirationTime() {
        return this.zzb;
    }

    public final double getLatitude() {
        return this.zzd;
    }

    public final int getLoiteringDelay() {
        return this.zzi;
    }

    public final double getLongitude() {
        return this.zze;
    }

    public final int getNotificationResponsiveness() {
        return this.zzh;
    }

    public final float getRadius() {
        return this.zzf;
    }

    @Override // Q2.InterfaceC0456k
    public final String getRequestId() {
        return this.zza;
    }

    public final int getTransitionTypes() {
        return this.zzg;
    }

    public final int hashCode() {
        long r02 = Double.doubleToLongBits(this.zzd);
        long r03 = r02 ^ (r02 >>> 32);
        long r32 = Double.doubleToLongBits(this.zze);
        return ((f.o(this.zzf, (((((int) r03) + 31) * 31) + ((int) (r32 ^ (r32 >>> 32)))) * 31, 31) + this.zzc) * 31) + this.zzg;
    }

    public final String toString() {
        short r12 = this.zzc;
        Locale r22 = Locale.US;
        if (r12 == (-1)) goto L7;
        if (r12 == 1) goto L6;
        String r13 = "UNKNOWN";
    L9:
        return String.format(r22, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", new Object[]{r13, this.zza.replaceAll("\\p{C}", "?"), Integer.valueOf(this.zzg), Double.valueOf(this.zzd), Double.valueOf(this.zze), Float.valueOf(this.zzf), Integer.valueOf(this.zzh / 1000), Integer.valueOf(this.zzi), Long.valueOf(this.zzb)});
    L6:
        r13 = "CIRCLE";
        goto L9
    L7:
        r13 = "INVALID";
        goto L9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        String r82 = this.zza;
        int r02 = AbstractC1812s.s(20293, r7);
        AbstractC1812s.m(r7, 1, r82, false);
        long r12 = this.zzb;
        AbstractC1812s.r(r7, 2, 8);
        r7.writeLong(r12);
        short r83 = this.zzc;
        AbstractC1812s.r(r7, 3, 4);
        r7.writeInt(r83);
        double r42 = this.zzd;
        AbstractC1812s.r(r7, 4, 8);
        r7.writeDouble(r42);
        double r43 = this.zze;
        AbstractC1812s.r(r7, 5, 8);
        r7.writeDouble(r43);
        float r84 = this.zzf;
        AbstractC1812s.r(r7, 6, 4);
        r7.writeFloat(r84);
        int r85 = this.zzg;
        AbstractC1812s.r(r7, 7, 4);
        r7.writeInt(r85);
        int r86 = this.zzh;
        AbstractC1812s.r(r7, 8, 4);
        r7.writeInt(r86);
        int r87 = this.zzi;
        AbstractC1812s.r(r7, 9, 4);
        r7.writeInt(r87);
        AbstractC1812s.t(r02, r7);
    }
}
