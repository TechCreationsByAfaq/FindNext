package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import c5.p0;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class a extends AbstractC1960a {
    public static final Parcelable.Creator<a> CREATOR = null;

    /* renamed from: e, reason: collision with root package name */
    public static final a f10146e = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10147a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10148b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f10149c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10150d;

    static {
        f10146e = new a(0);
        CREATOR = new m(0);
    }

    public a(int r12, int r22, PendingIntent r32, String r42) {
        this.f10147a = r12;
        this.f10148b = r22;
        this.f10149c = r32;
        this.f10150d = r42;
    }

    public static String d(int r22) {
        if (r22 != 99) goto L5;
        return "UNFINISHED";
    L5:
        if (r22 == 1500) goto L35;
        switch(r22) {
            case -1: goto L34;
            case 0: goto L33;
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            case 4: goto L29;
            case 5: goto L28;
            case 6: goto L27;
            case 7: goto L26;
            case 8: goto L25;
            case 9: goto L24;
            case 10: goto L23;
            case 11: goto L22;
            default: goto L7;
        };
    L7:
        switch(r22) {
            case 13: goto L21;
            case 14: goto L20;
            case 15: goto L19;
            case 16: goto L18;
            case 17: goto L17;
            case 18: goto L16;
            case 19: goto L15;
            case 20: goto L14;
            case 21: goto L13;
            case 22: goto L12;
            case 23: goto L11;
            case 24: goto L10;
            case 25: goto L9;
            default: goto L8;
        };
    L8:
        StringBuilder r12 = new StringBuilder(String.valueOf(r22).length() + 20);
        r12.append("UNKNOWN_ERROR_CODE(");
        r12.append(r22);
        r12.append(")");
        return r12.toString();
    L9:
        return "API_INSTALL_REQUIRED";
    L10:
        return "API_DISABLED_FOR_CONNECTION";
    L11:
        return "API_DISABLED";
    L12:
        return "RESOLUTION_ACTIVITY_NOT_FOUND";
    L13:
        return "API_VERSION_UPDATE_REQUIRED";
    L14:
        return "RESTRICTED_PROFILE";
    L15:
        return "SERVICE_MISSING_PERMISSION";
    L16:
        return "SERVICE_UPDATING";
    L17:
        return "SIGN_IN_FAILED";
    L18:
        return "API_UNAVAILABLE";
    L19:
        return "INTERRUPTED";
    L20:
        return "TIMEOUT";
    L21:
        return "CANCELED";
    L22:
        return "LICENSE_CHECK_FAILED";
    L23:
        return "DEVELOPER_ERROR";
    L24:
        return "SERVICE_INVALID";
    L25:
        return "INTERNAL_ERROR";
    L26:
        return "NETWORK_ERROR";
    L27:
        return "RESOLUTION_REQUIRED";
    L28:
        return "INVALID_ACCOUNT";
    L29:
        return "SIGN_IN_REQUIRED";
    L30:
        return "SERVICE_DISABLED";
    L31:
        return "SERVICE_VERSION_UPDATE_REQUIRED";
    L32:
        return "SERVICE_MISSING";
    L33:
        return "SUCCESS";
    L34:
        return "UNKNOWN";
    L35:
        return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
    }

    public final boolean b() {
        if (this.f10148b != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof a) == true) goto L8;
        return false;
    L8:
        a r53 = (a) r52;
        int r12 = r53.f10148b;
        if (this.f10148b == r12) goto L11;
    L15:
        return false;
    L11:
        if (I.j(this.f10149c, r53.f10149c) == false) goto L15;
        if (I.j(this.f10150d, r53.f10150d) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10148b), this.f10149c, this.f10150d});
    }

    public final String toString() {
        p0 r02 = new p0(this);
        r02.b(d(this.f10148b), "statusCode");
        r02.b(this.f10149c, "resolution");
        r02.b(this.f10150d, "message");
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f10147a);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(this.f10148b);
        AbstractC1812s.l(r6, 3, this.f10149c, r7, false);
        AbstractC1812s.m(r6, 4, this.f10150d, false);
        AbstractC1812s.t(r02, r6);
    }

    public a(int r32) {
        this(1, r32, null, null);
    }

    public a(int r32, PendingIntent r42) {
        this(1, r32, r42, null);
    }
}
