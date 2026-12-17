package c3;

import S0.r;
import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.common.HttpHeaders;
import java.util.Date;
import o5.C1507g;

/* renamed from: c3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0803o implements Comparable, Parcelable {
    public static final Parcelable.Creator<C0803o> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f9858a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9859b;

    static {
        CREATOR = new C0800l();
    }

    public C0803o(int r12, long r22) {
        C0795g.a(r12, r22);
        this.f9858a = r22;
        this.f9859b = r12;
    }

    public final Date a() {
        return new Date((this.f9858a * 1000) + (this.f9859b / 1000000));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r8) {
        C0803o r82 = (C0803o) r8;
        kotlin.jvm.internal.l.g(r82, "other");
        B5.c[] r32 = {C0801m.f9856b, C0802n.f9857b};
        int r42 = 0;
    L3:
        if (r42 >= 2) goto L11;
        B5.c r52 = r32[r42];
        int r53 = K2.h.o((Comparable) r52.invoke(this), (Comparable) r52.invoke(r82));
        if (r53 != 0) goto L8;
        r42 = r42 + 1;
        goto L3
    L8:
        return r53;
    L11:
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r8) {
        if (r8 == this) goto L15;
        if ((r8 instanceof C0803o) == false) goto L18;
        C0803o r82 = (C0803o) r8;
        kotlin.jvm.internal.l.g(r82, "other");
        B5.c[] r32 = {C0801m.f9856b, C0802n.f9857b};
        int r42 = 0;
    L7:
        if (r42 >= 2) goto L12;
        B5.c r52 = r32[r42];
        int r53 = K2.h.o((Comparable) r52.invoke(this), (Comparable) r52.invoke(r82));
        if (r53 != 0) goto L13;
        r42 = r42 + 1;
    L13:
        if (r53 == 0) goto L15;
        return false;
    L12:
        r53 = 0;
        goto L13
    L18:
        return false;
    L15:
        return true;
    }

    public final int hashCode() {
        long r02 = this.f9858a;
        return (((((int) r02) * 1369) + ((int) (r02 >> 32))) * 37) + this.f9859b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Timestamp(seconds=");
        r02.append(this.f9858a);
        r02.append(", nanoseconds=");
        return r.t(r02, this.f9859b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        kotlin.jvm.internal.l.g(r32, "dest");
        r32.writeLong(this.f9858a);
        r32.writeInt(this.f9859b);
    }

    public C0803o(Date r7) {
        kotlin.jvm.internal.l.g(r7, HttpHeaders.DATE);
        long r22 = 1000;
        long r02 = r7.getTime() / r22;
        int r72 = (int) ((r7.getTime() % r22) * 1000000);
        if (r72 >= 0) goto L5;
        C1507g r12 = new C1507g(Long.valueOf(r02 - 1), Integer.valueOf(r72 + 1000000000));
    L6:
        long r23 = ((Number) r12.f14126a).longValue();
        int r73 = ((Number) r12.f14127b).intValue();
        C0795g.a(r73, r23);
        this.f9858a = r23;
        this.f9859b = r73;
        return;
    L5:
        r12 = new C1507g(Long.valueOf(r02), Integer.valueOf(r72));
        goto L6
    }
}
