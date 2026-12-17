package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzeo;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0451f extends AbstractC1960a {
    public static final Parcelable.Creator<C0451f> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f5779a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5780b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5781c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5782d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5783e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5784f;

    /* renamed from: l, reason: collision with root package name */
    public final WorkSource f5785l;

    /* renamed from: m, reason: collision with root package name */
    public final zze f5786m;

    static {
        CREATOR = new P2.i(25);
    }

    public C0451f(long r12, int r32, int r42, long r52, boolean r7, int r8, WorkSource r9, zze r10) {
        this.f5779a = r12;
        this.f5780b = r32;
        this.f5781c = r42;
        this.f5782d = r52;
        this.f5783e = r7;
        this.f5784f = r8;
        this.f5785l = r9;
        this.f5786m = r10;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C0451f) == true) goto L5;
        return false;
    L5:
        C0451f r72 = (C0451f) r7;
        long r22 = r72.f5779a;
        if (this.f5779a == r22) goto L8;
    L23:
        return false;
    L8:
        if (this.f5780b != r72.f5780b) goto L23;
        if (this.f5781c != r72.f5781c) goto L23;
        if (this.f5782d != r72.f5782d) goto L23;
        if (this.f5783e != r72.f5783e) goto L23;
        if (this.f5784f != r72.f5784f) goto L23;
        if (com.google.android.gms.common.internal.I.j(this.f5785l, r72.f5785l) == false) goto L23;
        if (com.google.android.gms.common.internal.I.j(this.f5786m, r72.f5786m) == false) goto L23;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5779a), Integer.valueOf(this.f5780b), Integer.valueOf(this.f5781c), Long.valueOf(this.f5782d)});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append("CurrentLocationRequest[");
        r02.append(C.c(this.f5781c));
        long r12 = this.f5779a;
        if (r12 == Long.MAX_VALUE) goto L5;
        r02.append(", maxAge=");
        zzeo.zzc(r12, r02);
    L5:
        long r13 = this.f5782d;
        if (r13 == Long.MAX_VALUE) goto L8;
        r02.append(", duration=");
        r02.append(r13);
        r02.append("ms");
    L8:
        int r22 = this.f5780b;
        if (r22 == 0) goto L12;
        r02.append(", ");
        r02.append(C.d(r22));
    L12:
        if (this.f5783e == false) goto L14;
        r02.append(", bypass");
    L14:
        int r23 = this.f5784f;
        if (r23 == 0) goto L28;
        r02.append(", ");
        if (r23 != 0) goto L19;
        String r14 = "THROTTLE_BACKGROUND";
    L27:
        r02.append(r14);
        goto L28
    L19:
        if (r23 != 1) goto L21;
        r14 = "THROTTLE_ALWAYS";
        goto L27
    L21:
        if (r23 != 2) goto L24;
        r14 = "THROTTLE_NEVER";
        goto L27
    L24:
        throw new IllegalArgumentException();
    L28:
        WorkSource r15 = this.f5785l;
        if (G2.f.a(r15) == true) goto L31;
        r02.append(", workSource=");
        r02.append(r15);
    L31:
        zze r16 = this.f5786m;
        if (r16 == null) goto L34;
        r02.append(", impersonation=");
        r02.append(r16);
    L34:
        r02.append(']');
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 8);
        r6.writeLong(this.f5779a);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(this.f5780b);
        AbstractC1812s.r(r6, 3, 4);
        r6.writeInt(this.f5781c);
        AbstractC1812s.r(r6, 4, 8);
        r6.writeLong(this.f5782d);
        AbstractC1812s.r(r6, 5, 4);
        r6.writeInt(this.f5783e ? 1 : 0);
        AbstractC1812s.l(r6, 6, this.f5785l, r7, false);
        AbstractC1812s.r(r6, 7, 4);
        r6.writeInt(this.f5784f);
        AbstractC1812s.l(r6, 9, this.f5786m, r7, false);
        AbstractC1812s.t(r02, r6);
    }
}
