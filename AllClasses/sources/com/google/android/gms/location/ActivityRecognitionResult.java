package com.google.android.gms.location;

import P2.i;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import v.AbstractC1812s;
import v.AbstractC1816w;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public class ActivityRecognitionResult extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f10491a;

    /* renamed from: b, reason: collision with root package name */
    public long f10492b;

    /* renamed from: c, reason: collision with root package name */
    public long f10493c;

    /* renamed from: d, reason: collision with root package name */
    public int f10494d;

    /* renamed from: e, reason: collision with root package name */
    public Bundle f10495e;

    static {
        CREATOR = new i(20);
    }

    public static ArrayList b(Intent r52) {
        ArrayList r22 = null;
        if (r52.hasExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST") == false) goto L10;
        Parcelable.Creator<ActivityRecognitionResult> r12 = CREATOR;
        ArrayList r53 = (ArrayList) r52.getSerializableExtra("com.google.android.location.internal.EXTRA_ACTIVITY_RESULT_LIST");
        if (r53 == null) goto L10;
        r22 = new ArrayList(r53.size());
        int r02 = r53.size();
        int r32 = 0;
    L8:
        if (r32 >= r02) goto L10;
        r22.add(AbstractC1816w.d((byte[]) r53.get(r32), r12));
        r32 = r32 + 1;
    L10:
        return r22;
    }

    public static boolean d(Bundle r9, Bundle r10) {
        if (r9 != null) goto L7;
        if (r10 != null) goto L6;
        return true;
    L6:
        return false;
    L7:
        if (r10 != null) goto L10;
        return false;
    L10:
        if (r9.size() == r10.size()) goto L12;
        return false;
    L12:
        Iterator<String> r22 = r9.keySet().iterator();
    L14:
        if (r22.hasNext() == false) goto L45;
        String r32 = r22.next();
        if (r10.containsKey(r32) == false) goto L17;
        Object r42 = r9.get(r32);
        Object r52 = r10.get(r32);
        if (r42 == null) goto L20;
        if ((r42 instanceof Bundle) == true) goto L25;
        if (r42.getClass().isArray() == true) goto L29;
        if (r42.equals(r52) == true) goto L14;
        return false;
    L29:
        if (r52 == null) goto L41;
        if (r52.getClass().isArray() == false) goto L41;
        int r33 = Array.getLength(r42);
        if (r33 != Array.getLength(r52)) goto L41;
        int r6 = 0;
    L36:
        if (r6 >= r33) goto L14;
        if (I.j(Array.get(r42, r6), Array.get(r52, r6)) == false) goto L41;
        r6 = r6 + 1;
    L41:
        return false;
    L25:
        if (d(r9.getBundle(r32), r10.getBundle(r32)) == true) goto L14;
        return false;
    L20:
        if (r52 == null) goto L14;
        return false;
    L17:
        return false;
    L45:
        return true;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L21:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L21;
        ActivityRecognitionResult r72 = (ActivityRecognitionResult) r7;
        if (this.f10492b != r72.f10492b) goto L21;
        if (this.f10493c != r72.f10493c) goto L21;
        if (this.f10494d != r72.f10494d) goto L21;
        if (I.j(this.f10491a, r72.f10491a) == false) goto L21;
        if (d(this.f10495e, r72.f10495e) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f10492b), Long.valueOf(this.f10493c), Integer.valueOf(this.f10494d), this.f10491a, this.f10495e});
    }

    public final String toString() {
        String r02 = String.valueOf(this.f10491a);
        int r12 = r02.length();
        long r22 = this.f10492b;
        int r42 = String.valueOf(r22).length();
        long r52 = this.f10493c;
        int r13 = ((r12 + 59) + r42) + 24;
        StringBuilder r43 = new StringBuilder((r13 + String.valueOf(r52).length()) + 1);
        r43.append("ActivityRecognitionResult [probableActivities=");
        r43.append(r02);
        r43.append(", timeMillis=");
        r43.append(r22);
        r43.append(", elapsedRealtimeMillis=");
        r43.append(r52);
        r43.append("]");
        return r43.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r72 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.q(r6, 1, this.f10491a, false);
        AbstractC1812s.r(r6, 2, 8);
        r6.writeLong(this.f10492b);
        AbstractC1812s.r(r6, 3, 8);
        r6.writeLong(this.f10493c);
        AbstractC1812s.r(r6, 4, 4);
        r6.writeInt(this.f10494d);
        AbstractC1812s.e(r6, 5, this.f10495e, false);
        AbstractC1812s.t(r72, r6);
    }
}
