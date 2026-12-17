package P2;

import S0.r;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class d extends AbstractC1960a {
    public static final Parcelable.Creator<d> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5575a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f5576b;

    /* renamed from: c, reason: collision with root package name */
    public final f f5577c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f5578d;

    static {
        CREATOR = new i(2);
    }

    public d(int r12, byte[] r22, String r32, ArrayList r42) {
        this.f5575a = r12;
        this.f5576b = r22;
        this.f5577c = f.a(r32);     // Catch: e -> L6
        this.f5578d = r42;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof d) == true) goto L8;
        return false;
    L8:
        d r53 = (d) r52;
        byte[] r12 = r53.f5576b;
        if (Arrays.equals(this.f5576b, r12) == true) goto L12;
        return false;
    L12:
        if (this.f5577c.equals(r53.f5577c) == true) goto L14;
        return false;
    L14:
        ArrayList r13 = this.f5578d;
        ArrayList r54 = r53.f5578d;
        if (r13 != null) goto L19;
        if (r54 != null) goto L19;
        return true;
    L19:
        if (r13 == null) goto L27;
        if (r54 == null) goto L27;
        if (r13.containsAll(r54) == false) goto L27;
        if (r54.containsAll(r13) == false) goto L27;
        return true;
    L27:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5576b)), this.f5577c, this.f5578d});
    }

    public final String toString() {
        ArrayList r02 = this.f5578d;
        if (r02 != null) goto L5;
        String r03 = "null";
    L6:
        byte[] r12 = this.f5576b;
        if (r12 != null) goto L9;
        String r13 = null;
    L10:
        StringBuilder r14 = r.v("{keyHandle: ", r13, ", version: ");
        r14.append(this.f5577c);
        r14.append(", transports: ");
        r14.append(r03);
        r14.append("}");
        return r14.toString();
    L9:
        r13 = Base64.encodeToString(r12, 0);
        goto L10
    L5:
        r03 = r02.toString();
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f5575a);
        AbstractC1812s.f(r52, 2, this.f5576b, false);
        AbstractC1812s.m(r52, 3, this.f5577c.f5581a, false);
        AbstractC1812s.q(r52, 4, this.f5578d, false);
        AbstractC1812s.t(r62, r52);
    }
}
