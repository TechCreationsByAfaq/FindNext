package com.google.android.gms.location;

import P2.i;
import Q2.C;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.location.zze;
import com.google.android.gms.internal.location.zzeo;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class LocationRequest extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public int f10501a;

    /* renamed from: b, reason: collision with root package name */
    public long f10502b;

    /* renamed from: c, reason: collision with root package name */
    public long f10503c;

    /* renamed from: d, reason: collision with root package name */
    public long f10504d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10505e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10506f;

    /* renamed from: l, reason: collision with root package name */
    public float f10507l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f10508m;

    /* renamed from: n, reason: collision with root package name */
    public long f10509n;

    /* renamed from: o, reason: collision with root package name */
    public final int f10510o;

    /* renamed from: p, reason: collision with root package name */
    public final int f10511p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f10512q;

    /* renamed from: r, reason: collision with root package name */
    public final WorkSource f10513r;

    /* renamed from: s, reason: collision with root package name */
    public final zze f10514s;

    static {
        CREATOR = new i(11);
    }

    public LocationRequest(int r8, long r9, long r11, long r13, long r15, long r17, int r19, float r20, boolean r21, long r22, int r24, int r25, boolean r26, WorkSource r27, zze r28) {
        this.f10501a = r8;
        if (r8 != 105) goto L6;
        this.f10502b = Long.MAX_VALUE;
        long r12 = r9;
    L7:
        this.f10503c = r11;
        this.f10504d = r13;
        if (r15 != Long.MAX_VALUE) goto L10;
        long r32 = r17;
    L11:
        this.f10505e = r32;
        this.f10506f = r19;
        this.f10507l = r20;
        this.f10508m = r21;
        if (r22 == (-1)) goto L14;
        r12 = r22;
    L14:
        this.f10509n = r12;
        this.f10510o = r24;
        this.f10511p = r25;
        this.f10512q = r26;
        this.f10513r = r27;
        this.f10514s = r28;
        return;
    L10:
        r32 = Math.min(Math.max(1, r15 - SystemClock.elapsedRealtime()), r17);
        goto L11
    L6:
        r12 = r9;
        this.f10502b = r12;
        goto L7
    }

    public static LocationRequest b() {
        return new LocationRequest(102, 3600000, 600000, 0, Long.MAX_VALUE, Long.MAX_VALUE, f.API_PRIORITY_OTHER, 0.0f, true, 3600000, 0, 0, false, new WorkSource(), null);
    }

    public final boolean d() {
        long r02 = this.f10504d;
        if (r02 > 0) goto L5;
        return false;
    L5:
        if ((r02 >> 1) < this.f10502b) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof LocationRequest) == false) goto L39;
        LocationRequest r72 = (LocationRequest) r7;
        int r02 = this.f10501a;
        if (r02 != r72.f10501a) goto L39;
        if (r02 == 105) goto L12;
        if (this.f10502b != r72.f10502b) goto L39;
    L12:
        if (this.f10503c != r72.f10503c) goto L39;
        if (d() != r72.d()) goto L39;
        if (d() == false) goto L20;
        if (this.f10504d != r72.f10504d) goto L39;
    L20:
        if (this.f10505e != r72.f10505e) goto L39;
        if (this.f10506f != r72.f10506f) goto L39;
        if (this.f10507l != r72.f10507l) goto L39;
        if (this.f10508m != r72.f10508m) goto L39;
        if (this.f10510o != r72.f10510o) goto L39;
        if (this.f10511p != r72.f10511p) goto L39;
        if (this.f10512q != r72.f10512q) goto L39;
        if (this.f10513r.equals(r72.f10513r) == false) goto L39;
        if (I.j(this.f10514s, r72.f10514s) == false) goto L39;
        return true;
    L39:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10501a), Long.valueOf(this.f10502b), Long.valueOf(this.f10503c), this.f10513r});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append("Request[");
        int r12 = this.f10501a;
        boolean r22 = false;
        if (r12 != 105) goto L5;
        boolean r52 = true;
    L7:
        if (r52 == false) goto L11;
        r02.append(C.c(r12));
        if (this.f10504d <= 0) goto L16;
        r02.append("/");
        zzeo.zzc(this.f10504d, r02);
    L16:
        String r53 = "∞";
        if (this.f10501a != 105) goto L20;
    L21:
        r02.append(", minUpdateInterval=");
        long r8 = this.f10503c;
        if (r8 != Long.MAX_VALUE) goto L24;
        String r13 = "∞";
    L25:
        r02.append(r13);
    L27:
        if (this.f10507l <= 0.0d) goto L30;
        r02.append(", minUpdateDistance=");
        r02.append(this.f10507l);
    L30:
        if (this.f10501a != 105) goto L32;
        r22 = true;
    L32:
        if (r22 == false) goto L37;
        if (this.f10509n != Long.MAX_VALUE) goto L38;
    L43:
        long r14 = this.f10505e;
        if (r14 == Long.MAX_VALUE) goto L46;
        r02.append(", duration=");
        zzeo.zzc(r14, r02);
    L46:
        int r15 = this.f10506f;
        if (r15 == Integer.MAX_VALUE) goto L49;
        r02.append(", maxUpdates=");
        r02.append(r15);
    L49:
        int r16 = this.f10511p;
        if (r16 == 0) goto L62;
        r02.append(", ");
        if (r16 == 0) goto L60;
        if (r16 != 1) goto L55;
        String r17 = "THROTTLE_ALWAYS";
    L61:
        r02.append(r17);
        goto L62
    L55:
        if (r16 != 2) goto L58;
        r17 = "THROTTLE_NEVER";
        goto L61
    L58:
        throw new IllegalArgumentException();
    L60:
        r17 = "THROTTLE_BACKGROUND";
    L62:
        int r18 = this.f10510o;
        if (r18 == 0) goto L66;
        r02.append(", ");
        r02.append(C.d(r18));
    L66:
        if (this.f10508m == false) goto L69;
        r02.append(", waitForAccurateLocation");
    L69:
        if (this.f10512q == false) goto L71;
        r02.append(", bypass");
    L71:
        WorkSource r19 = this.f10513r;
        if (G2.f.a(r19) == true) goto L74;
        r02.append(", ");
        r02.append(r19);
    L74:
        zze r110 = this.f10514s;
        if (r110 == null) goto L77;
        r02.append(", impersonation=");
        r02.append(r110);
    L77:
        r02.append(']');
        return r02.toString();
    L38:
        r02.append(", maxUpdateAge=");
        long r111 = this.f10509n;
        if (r111 == Long.MAX_VALUE) goto L42;
        r53 = zzeo.zzb(r111);
    L42:
        r02.append(r53);
        goto L43
    L37:
        if (this.f10509n == this.f10502b) goto L43;
    L24:
        r13 = zzeo.zzb(r8);
        goto L25
    L20:
        if (this.f10503c == this.f10502b) goto L27;
    L11:
        r02.append("@");
        if (d() == false) goto L14;
        zzeo.zzc(this.f10502b, r02);
        r02.append("/");
        zzeo.zzc(this.f10504d, r02);
    L15:
        r02.append(" ");
        r02.append(C.c(this.f10501a));
        goto L16
    L14:
        zzeo.zzc(this.f10502b, r02);
        goto L15
    L5:
        r52 = false;
        goto L7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r02 = AbstractC1812s.s(20293, r7);
        int r12 = this.f10501a;
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(r12);
        long r13 = this.f10502b;
        AbstractC1812s.r(r7, 2, 8);
        r7.writeLong(r13);
        long r14 = this.f10503c;
        AbstractC1812s.r(r7, 3, 8);
        r7.writeLong(r14);
        AbstractC1812s.r(r7, 6, 4);
        r7.writeInt(this.f10506f);
        float r15 = this.f10507l;
        AbstractC1812s.r(r7, 7, 4);
        r7.writeFloat(r15);
        long r16 = this.f10504d;
        AbstractC1812s.r(r7, 8, 8);
        r7.writeLong(r16);
        AbstractC1812s.r(r7, 9, 4);
        r7.writeInt(this.f10508m ? 1 : 0);
        AbstractC1812s.r(r7, 10, 8);
        r7.writeLong(this.f10505e);
        long r17 = this.f10509n;
        AbstractC1812s.r(r7, 11, 8);
        r7.writeLong(r17);
        AbstractC1812s.r(r7, 12, 4);
        r7.writeInt(this.f10510o);
        AbstractC1812s.r(r7, 13, 4);
        r7.writeInt(this.f10511p);
        AbstractC1812s.r(r7, 15, 4);
        r7.writeInt(this.f10512q ? 1 : 0);
        AbstractC1812s.l(r7, 16, this.f10513r, r8, false);
        AbstractC1812s.l(r7, 17, this.f10514s, r8, false);
        AbstractC1812s.t(r02, r7);
    }
}
