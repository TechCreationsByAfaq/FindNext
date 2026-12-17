package O2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import com.google.android.gms.internal.fido.zzch;
import java.util.Arrays;
import v.AbstractC1812s;

/* renamed from: O2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0359j extends AbstractC0361l {
    public static final Parcelable.Creator<C0359j> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4548a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f4549b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4550c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f4551d;

    static {
        CREATOR = new U(18);
    }

    public C0359j(byte[] r12, byte[] r22, byte[] r32, String[] r42) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4548a = r12;
        com.google.android.gms.common.internal.I.g(r22);
        this.f4549b = r22;
        com.google.android.gms.common.internal.I.g(r32);
        this.f4550c = r32;
        com.google.android.gms.common.internal.I.g(r42);
        this.f4551d = r42;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0359j) == true) goto L5;
        return false;
    L5:
        C0359j r43 = (C0359j) r42;
        byte[] r02 = r43.f4548a;
        if (Arrays.equals(this.f4548a, r02) == true) goto L8;
    L13:
        return false;
    L8:
        if (Arrays.equals(this.f4549b, r43.f4549b) == false) goto L13;
        if (Arrays.equals(this.f4550c, r43.f4550c) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f4548a)), Integer.valueOf(Arrays.hashCode(this.f4549b)), Integer.valueOf(Arrays.hashCode(this.f4550c))});
    }

    public final String toString() {
        zzam r02 = zzan.zza(this);
        zzch r12 = zzch.zzf();
        byte[] r22 = this.f4548a;
        r02.zzb("keyHandle", r12.zzg(r22, 0, r22.length));
        zzch r13 = zzch.zzf();
        byte[] r23 = this.f4549b;
        r02.zzb("clientDataJSON", r13.zzg(r23, 0, r23.length));
        zzch r14 = zzch.zzf();
        byte[] r24 = this.f4550c;
        r02.zzb("attestationObject", r14.zzg(r24, 0, r24.length));
        r02.zzb("transports", Arrays.toString(this.f4551d));
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.f(r42, 2, this.f4548a, false);
        AbstractC1812s.f(r42, 3, this.f4549b, false);
        AbstractC1812s.f(r42, 4, this.f4550c, false);
        AbstractC1812s.n(r42, 5, this.f4551d, false);
        AbstractC1812s.t(r53, r42);
    }
}
