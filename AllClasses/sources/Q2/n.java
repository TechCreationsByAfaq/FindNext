package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzeo;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class n extends AbstractC1960a {
    public static final Parcelable.Creator<n> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f5805a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5806b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5807c;

    /* renamed from: d, reason: collision with root package name */
    public final zze f5808d;

    static {
        CREATOR = new P2.i(8);
    }

    public n(long r12, int r32, boolean r42, zze r52) {
        this.f5805a = r12;
        this.f5806b = r32;
        this.f5807c = r42;
        this.f5808d = r52;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof n) == true) goto L5;
        return false;
    L5:
        n r72 = (n) r7;
        long r22 = r72.f5805a;
        if (this.f5805a == r22) goto L8;
    L15:
        return false;
    L8:
        if (this.f5806b != r72.f5806b) goto L15;
        if (this.f5807c != r72.f5807c) goto L15;
        if (com.google.android.gms.common.internal.I.j(this.f5808d, r72.f5808d) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5805a), Integer.valueOf(this.f5806b), Boolean.valueOf(this.f5807c)});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append("LastLocationRequest[");
        long r32 = this.f5805a;
        if (r32 == Long.MAX_VALUE) goto L5;
        r02.append("maxAge=");
        zzeo.zzc(r32, r02);
    L5:
        int r12 = this.f5806b;
        if (r12 == 0) goto L9;
        r02.append(", ");
        r02.append(C.d(r12));
    L9:
        if (this.f5807c == false) goto L11;
        r02.append(", bypass");
    L11:
        zze r13 = this.f5808d;
        if (r13 == null) goto L14;
        r02.append(", impersonation=");
        r02.append(r13);
    L14:
        r02.append(']');
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 8);
        r52.writeLong(this.f5805a);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f5806b);
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(this.f5807c ? 1 : 0);
        AbstractC1812s.l(r52, 5, this.f5808d, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
