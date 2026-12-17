package com.google.android.gms.location;

import P2.i;
import Q2.x;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.location.zzeo;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import m1.AbstractC1354b;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class LocationResult extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationResult> CREATOR = null;

    /* renamed from: b, reason: collision with root package name */
    public static final List f10515b = null;

    /* renamed from: a, reason: collision with root package name */
    public final List f10516a;

    static {
        f10515b = Collections.emptyList();
        CREATOR = new i(12);
    }

    public LocationResult(List r12) {
        this.f10516a = r12;
    }

    public final boolean equals(Object r9) {
        if ((r9 instanceof LocationResult) == false) goto L31;
        LocationResult r92 = (LocationResult) r9;
        int r02 = Build.VERSION.SDK_INT;
        List r32 = this.f10516a;
        if (r02 < 31) goto L9;
        return r32.equals(r92.f10516a);
    L9:
        if (r32.size() == r92.f10516a.size()) goto L11;
        return false;
    L11:
        Iterator r03 = r32.iterator();
        Iterator r93 = r92.f10516a.iterator();
    L13:
        if (r03.hasNext() == false) goto L29;
        Location r22 = (Location) r03.next();
        Location r33 = (Location) r93.next();
        if (Double.compare(r22.getLatitude(), r33.getLatitude()) != 0) goto L16;
        if (Double.compare(r22.getLongitude(), r33.getLongitude()) != 0) goto L19;
        if (r22.getTime() != r33.getTime()) goto L22;
        if (r22.getElapsedRealtimeNanos() != r33.getElapsedRealtimeNanos()) goto L25;
        if (I.j(r22.getProvider(), r33.getProvider()) == true) goto L13;
        return false;
    L25:
        return false;
    L22:
        return false;
    L19:
        return false;
    L16:
        return false;
    L29:
        return true;
    L31:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10516a});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("LocationResult");
        DecimalFormat r12 = x.f5836a;
        List r22 = this.f10516a;
        int r42 = 100;
        r02.ensureCapacity(r22.size() * 100);
        r02.append("[");
        Iterator r23 = r22.iterator();
        boolean r52 = false;
    L4:
        if (r23.hasNext() == false) goto L90;
        Location r53 = (Location) r23.next();
        r02.ensureCapacity(r42);
        String r8 = null;
        if (r53 != null) goto L8;
        r02.append(null);
    L89:
        r02.append(", ");
        r42 = 100;
        r52 = true;
        goto L4
    L8:
        r02.append("{");
        r02.append(r53.getProvider());
        r02.append(", ");
        if (r53.isFromMockProvider() == false) goto L11;
        r02.append("mock, ");
    L11:
        DecimalFormat r9 = x.f5836a;
        r02.append(r9.format(r53.getLatitude()));
        r02.append(",");
        r02.append(r9.format(r53.getLongitude()));
        boolean r92 = r53.hasAccuracy();
        DecimalFormat r10 = x.f5837b;
        if (r92 == false) goto L14;
        r02.append("±");
        r02.append(r10.format(r53.getAccuracy()));
        r02.append("m");
    L14:
        float r13 = 0.0f;
        if (r53.hasAltitude() == false) goto L36;
        r02.append(", alt=");
        r02.append(r10.format(r53.getAltitude()));
        int r32 = Build.VERSION.SDK_INT;
        if (r32 < 26) goto L19;
        boolean r6 = AbstractC1354b.f(r53);
    L25:
        if (r6 == false) goto L34;
        r02.append("±");
        if (r32 < 26) goto L29;
        float r33 = AbstractC1354b.c(r53);
    L33:
        r02.append(r10.format(r33));
        goto L34
    L29:
        Bundle r34 = r53.getExtras();
        if (r34 != null) goto L32;
        r33 = 0.0f;
        goto L33
    L32:
        r33 = r34.getFloat(FusedLocationProviderClient.KEY_VERTICAL_ACCURACY, 0.0f);
    L34:
        r02.append("m");
        goto L36
    L19:
        Bundle r62 = r53.getExtras();
        if (r62 != null) goto L22;
    L24:
        r6 = false;
        goto L25
    L22:
        if (r62.containsKey(FusedLocationProviderClient.KEY_VERTICAL_ACCURACY) == false) goto L24;
        r6 = true;
    L36:
        if (r53.hasSpeed() == false) goto L57;
        r02.append(", spd=");
        r02.append(r10.format(r53.getSpeed()));
        int r35 = Build.VERSION.SDK_INT;
        if (r35 < 26) goto L40;
        boolean r63 = AbstractC1354b.e(r53);
    L46:
        if (r63 == false) goto L55;
        r02.append("±");
        if (r35 < 26) goto L50;
        float r36 = AbstractC1354b.b(r53);
    L54:
        r02.append(r10.format(r36));
        goto L55
    L50:
        Bundle r37 = r53.getExtras();
        if (r37 != null) goto L53;
        r36 = 0.0f;
        goto L54
    L53:
        r36 = r37.getFloat("speedAccuracy", 0.0f);
    L55:
        r02.append("m/s");
        goto L57
    L40:
        Bundle r64 = r53.getExtras();
        if (r64 != null) goto L43;
    L45:
        r63 = false;
        goto L46
    L43:
        if (r64.containsKey("speedAccuracy") == false) goto L45;
        r63 = true;
    L57:
        if (r53.hasBearing() == false) goto L77;
        r02.append(", brg=");
        r02.append(r10.format(r53.getBearing()));
        int r38 = Build.VERSION.SDK_INT;
        if (r38 < 26) goto L61;
        boolean r65 = AbstractC1354b.d(r53);
    L67:
        if (r65 == false) goto L76;
        r02.append("±");
        if (r38 < 26) goto L71;
        r13 = AbstractC1354b.a(r53);
    L75:
        r02.append(r10.format(r13));
        goto L76
    L71:
        Bundle r39 = r53.getExtras();
        if (r39 == null) goto L75;
        r13 = r39.getFloat("bearingAccuracy", 0.0f);
    L76:
        r02.append("°");
        goto L77
    L61:
        Bundle r66 = r53.getExtras();
        if (r66 != null) goto L64;
    L66:
        r65 = false;
        goto L67
    L64:
        if (r66.containsKey("bearingAccuracy") == false) goto L66;
        r65 = true;
    L77:
        Bundle r310 = r53.getExtras();
        if (r310 == null) goto L80;
        String r311 = r310.getString("floorLabel");
    L81:
        if (r311 == null) goto L83;
        r02.append(", fl=");
        r02.append(r311);
    L83:
        Bundle r312 = r53.getExtras();
        if (r312 == null) goto L86;
        r8 = r312.getString("levelId");
    L86:
        if (r8 == null) goto L88;
        r02.append(", lv=");
        r02.append(r8);
    L88:
        long r313 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        r02.append(", ert=");
        r02.append(zzeo.zza(TimeUnit.NANOSECONDS.toMillis(r53.getElapsedRealtimeNanos()) + r313));
        r02.append('}');
        goto L89
    L80:
        r311 = null;
        goto L81
    L90:
        if (r52 == false) goto L92;
        r02.setLength(r02.length() - 2);
    L92:
        r02.append("]");
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f10516a, false);
        AbstractC1812s.t(r53, r42);
    }
}
