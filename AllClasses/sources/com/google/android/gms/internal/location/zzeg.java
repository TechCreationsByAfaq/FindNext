package com.google.android.gms.internal.location;

import G2.f;
import Q2.q;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.C0872g;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import v.AbstractC1812s;
import y2.AbstractC1960a;

@Deprecated
/* loaded from: classes.dex */
public final class zzeg extends AbstractC1960a {
    public static final Parcelable.Creator<zzeg> CREATOR = null;
    LocationRequest zza;

    static {
        CREATOR = new zzeh();
    }

    public zzeg(LocationRequest r15, List r16, boolean r17, boolean r18, boolean r19, boolean r20, String r21, long r22) {
        q r6 = new q(r15.f10501a, r15.f10502b);
        long r7 = r15.f10503c;
        if (r7 != (-1)) goto L5;
    L6:
        boolean r9 = true;
    L8:
        I.a("minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL", r9);
        r6.f5811c = r7;
        long r72 = r15.f10504d;
        if (r72 < 0) goto L11;
        boolean r92 = true;
    L12:
        I.a("maxUpdateDelayMillis must be greater than or equal to 0", r92);
        r6.f5812d = r72;
        long r73 = r15.f10505e;
        if (r73 <= 0) goto L15;
        boolean r93 = true;
    L16:
        I.a("durationMillis must be greater than 0", r93);
        r6.f5813e = r73;
        int r74 = r15.f10506f;
        if (r74 <= 0) goto L19;
        boolean r8 = true;
    L20:
        I.a("maxUpdates must be greater than 0", r8);
        r6.f5814f = r74;
        float r75 = r15.f10507l;
        if (r75 < 0.0f) goto L23;
        boolean r82 = true;
    L24:
        I.a("minUpdateDistanceMeters must be greater than or equal to 0", r82);
        r6.g = r75;
        r6.f5815h = r15.f10508m;
        r6.c(r15.f10509n);
        r6.b(r15.f10510o);
        int r76 = r15.f10511p;
        if (r76 == 0) goto L31;
        if (r76 == 1) goto L31;
        if (r76 != 2) goto L29;
        int r83 = 2;
        boolean r94 = true;
    L32:
        I.c(r94, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", new Object[]{Integer.valueOf(r83)});
        r6.f5817k = r76;
        r6.f5818l = r15.f10512q;
        r6.f5819m = r15.f10513r;
        zze r02 = r15.f10514s;
        if (r02 != null) goto L35;
    L36:
        boolean r03 = true;
    L38:
        I.b(r03);
        if (r16 != null) goto L41;
    L63:
        if (r17 == false) goto L65;
        r6.b(1);
    L65:
        if (r18 == false) goto L67;
        r6.f5817k = 2;
    L67:
        if (r19 == false) goto L69;
        r6.f5818l = true;
    L69:
        if (r20 == false) goto L72;
        r6.f5815h = true;
    L72:
        if (r22 == Long.MAX_VALUE) goto L74;
        r6.c(r22);
    L74:
        this.zza = r6.a();
        return;
    L41:
        if (r16.isEmpty() == false) goto L43;
        WorkSource r04 = null;
    L62:
        r6.f5819m = r04;
        goto L63
    L43:
        WorkSource r77 = new WorkSource();
        Iterator r84 = r16.iterator();
    L45:
        if (r84.hasNext() == false) goto L61;
        C0872g r05 = (C0872g) r84.next();
        int r95 = r05.f10388a;
        Method r10 = f.f2719b;
        if (r10 != null) goto L48;
        Method r06 = f.f2718a;
        if (r06 == null) goto L45;
        r06.invoke(r77, new Object[]{Integer.valueOf(r95)});     // Catch: Exception -> L59
    L59:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        goto L45
    L48:
        String r07 = r05.f10389b;
        if (r07 != null) goto L78;
        r07 = "";
    L78:
        r10.invoke(r77, new Object[]{Integer.valueOf(r95), r07});     // Catch: Exception -> L53
    L53:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        goto L45
    L61:
        r04 = r77;
        goto L62
    L35:
        if (r02.zza() == false) goto L36;
        r03 = false;
        goto L38
    L29:
        r94 = false;
    L30:
        r83 = r76;
    L31:
        r94 = true;
        goto L30
    L23:
        r82 = false;
        goto L24
    L19:
        r8 = false;
        goto L20
    L15:
        r93 = false;
        goto L16
    L11:
        r92 = false;
        goto L12
    L5:
        if (r7 >= 0) goto L6;
        r9 = false;
        goto L8
    }

    @Deprecated
    public static zzeg zza(String r10, LocationRequest r11) {
        return new zzeg(r11, null, false, false, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof zzeg) == true) goto L5;
        return false;
    L5:
        return I.j(this.zza, ((zzeg) r22).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.zza, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
