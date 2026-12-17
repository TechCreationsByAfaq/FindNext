package O2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import com.google.android.gms.internal.fido.zzch;
import java.util.Arrays;
import v.AbstractC1812s;

/* renamed from: O2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0358i extends AbstractC0361l {
    public static final Parcelable.Creator<C0358i> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4543a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f4544b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4545c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f4546d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f4547e;

    static {
        CREATOR = new U(17);
    }

    public C0358i(byte[] r12, byte[] r22, byte[] r32, byte[] r42, byte[] r52) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4543a = r12;
        com.google.android.gms.common.internal.I.g(r22);
        this.f4544b = r22;
        com.google.android.gms.common.internal.I.g(r32);
        this.f4545c = r32;
        com.google.android.gms.common.internal.I.g(r42);
        this.f4546d = r42;
        this.f4547e = r52;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0358i) == true) goto L5;
        return false;
    L5:
        C0358i r43 = (C0358i) r42;
        byte[] r02 = r43.f4543a;
        if (Arrays.equals(this.f4543a, r02) == true) goto L8;
    L17:
        return false;
    L8:
        if (Arrays.equals(this.f4544b, r43.f4544b) == false) goto L17;
        if (Arrays.equals(this.f4545c, r43.f4545c) == false) goto L17;
        if (Arrays.equals(this.f4546d, r43.f4546d) == false) goto L17;
        if (Arrays.equals(this.f4547e, r43.f4547e) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f4543a)), Integer.valueOf(Arrays.hashCode(this.f4544b)), Integer.valueOf(Arrays.hashCode(this.f4545c)), Integer.valueOf(Arrays.hashCode(this.f4546d)), Integer.valueOf(Arrays.hashCode(this.f4547e))});
    }

    public final String toString() {
        zzam r02 = zzan.zza(this);
        zzch r12 = zzch.zzf();
        byte[] r22 = this.f4543a;
        r02.zzb("keyHandle", r12.zzg(r22, 0, r22.length));
        zzch r13 = zzch.zzf();
        byte[] r23 = this.f4544b;
        r02.zzb("clientDataJSON", r13.zzg(r23, 0, r23.length));
        zzch r14 = zzch.zzf();
        byte[] r24 = this.f4545c;
        r02.zzb("authenticatorData", r14.zzg(r24, 0, r24.length));
        zzch r15 = zzch.zzf();
        byte[] r25 = this.f4546d;
        r02.zzb("signature", r15.zzg(r25, 0, r25.length));
        byte[] r16 = this.f4547e;
        if (r16 == null) goto L6;
        int r26 = r16.length;
        r02.zzb("userHandle", zzch.zzf().zzg(r16, 0, r26));
    L6:
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.f(r42, 2, this.f4543a, false);
        AbstractC1812s.f(r42, 3, this.f4544b, false);
        AbstractC1812s.f(r42, 4, this.f4545c, false);
        AbstractC1812s.f(r42, 5, this.f4546d, false);
        AbstractC1812s.f(r42, 6, this.f4547e, false);
        AbstractC1812s.t(r53, r42);
    }
}
