package O2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import java.util.Arrays;
import v.AbstractC1812s;

/* renamed from: O2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0360k extends AbstractC0361l {
    public static final Parcelable.Creator<C0360k> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0369u f4552a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4553b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4554c;

    static {
        CREATOR = new U(19);
    }

    public C0360k(int r12, String r22, int r32) {
        this.f4552a = EnumC0369u.a(r12);     // Catch: C0368t -> L6
        this.f4553b = r22;
        this.f4554c = r32;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0360k) == true) goto L5;
        return false;
    L5:
        C0360k r43 = (C0360k) r42;
        EnumC0369u r02 = r43.f4552a;
        if (com.google.android.gms.common.internal.I.j(this.f4552a, r02) == true) goto L8;
    L13:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4553b, r43.f4553b) == false) goto L13;
        if (com.google.android.gms.common.internal.I.j(Integer.valueOf(this.f4554c), Integer.valueOf(r43.f4554c)) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        Integer r02 = Integer.valueOf(this.f4554c);
        return Arrays.hashCode(new Object[]{this.f4552a, this.f4553b, r02});
    }

    public final String toString() {
        zzam r02 = zzan.zza(this);
        r02.zza("errorCode", this.f4552a.f4569a);
        String r12 = this.f4553b;
        if (r12 == null) goto L6;
        r02.zzb("errorMessage", r12);
    L6:
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        int r02 = this.f4552a.f4569a;
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(r02);
        AbstractC1812s.m(r52, 3, this.f4553b, false);
        AbstractC1812s.r(r52, 4, 4);
        r52.writeInt(this.f4554c);
        AbstractC1812s.t(r62, r52);
    }
}
