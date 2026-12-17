package o2;

import A.AbstractC0028w;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1495a extends AbstractC1960a {
    public static final Parcelable.Creator<C1495a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f14103a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14104b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14105c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14106d;

    /* renamed from: e, reason: collision with root package name */
    public final int f14107e;

    /* renamed from: f, reason: collision with root package name */
    public final String f14108f;

    static {
        CREATOR = new E(4);
    }

    public C1495a(int r12, long r22, String r42, int r52, int r6, String r7) {
        this.f14103a = r12;
        this.f14104b = r22;
        I.g(r42);
        this.f14105c = r42;
        this.f14106d = r52;
        this.f14107e = r6;
        this.f14108f = r7;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1495a) == true) goto L6;
        return false;
    L6:
        if (r7 != this) goto L8;
        return true;
    L8:
        C1495a r72 = (C1495a) r7;
        int r22 = r72.f14103a;
        if (this.f14103a == r22) goto L11;
    L21:
        return false;
    L11:
        if (this.f14104b != r72.f14104b) goto L21;
        if (I.j(this.f14105c, r72.f14105c) == false) goto L21;
        if (this.f14106d != r72.f14106d) goto L21;
        if (this.f14107e != r72.f14107e) goto L21;
        if (I.j(this.f14108f, r72.f14108f) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        Integer r02 = Integer.valueOf(this.f14103a);
        Long r12 = Long.valueOf(this.f14104b);
        Integer r22 = Integer.valueOf(this.f14106d);
        Integer r32 = Integer.valueOf(this.f14107e);
        String r42 = this.f14108f;
        return Arrays.hashCode(new Object[]{r02, r12, this.f14105c, r22, r32, r42});
    }

    public final String toString() {
        int r12 = this.f14106d;
        if (r12 != 1) goto L5;
        String r02 = "ADDED";
    L15:
        StringBuilder r13 = new StringBuilder("AccountChangeEvent {accountName = ");
        r13.append(this.f14105c);
        r13.append(", changeType = ");
        r13.append(r02);
        r13.append(", changeData = ");
        r13.append(this.f14108f);
        r13.append(", eventIndex = ");
        return AbstractC0028w.p(r13, this.f14107e, "}");
    L5:
        if (r12 != 2) goto L7;
        r02 = "REMOVED";
        goto L15
    L7:
        if (r12 != 3) goto L9;
        r02 = "RENAMED_FROM";
        goto L15
    L9:
        if (r12 == 4) goto L11;
        r02 = "UNKNOWN";
        goto L15
    L11:
        r02 = "RENAMED_TO";
        goto L15
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f14103a);
        AbstractC1812s.r(r52, 2, 8);
        r52.writeLong(this.f14104b);
        AbstractC1812s.m(r52, 3, this.f14105c, false);
        AbstractC1812s.r(r52, 4, 4);
        r52.writeInt(this.f14106d);
        AbstractC1812s.r(r52, 5, 4);
        r52.writeInt(this.f14107e);
        AbstractC1812s.m(r52, 6, this.f14108f, false);
        AbstractC1812s.t(r62, r52);
    }
}
