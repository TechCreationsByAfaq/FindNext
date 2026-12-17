package P2;

import A.AbstractC0028w;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class c extends AbstractC1960a {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final a f5572a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5573b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5574c;

    static {
        CREATOR = new i(1);
        new c("unavailable");
        new c("unused");
    }

    public c(String r12) {
        this.f5573b = r12;
        this.f5572a = a.f5569b;
        this.f5574c = null;
    }

    public static a b(int r52) {
        a[] r02 = a.values();
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L9;
        a r32 = r02[r22];
        if (r52 == r32.f5571a) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L9:
        throw new b(AbstractC0028w.o("ChannelIdValueType ", r52, " not supported"));
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof c) == true) goto L8;
        return false;
    L8:
        c r53 = (c) r52;
        a r12 = r53.f5572a;
        a r32 = this.f5572a;
        if (r32.equals(r12) == true) goto L11;
        return false;
    L11:
        int r13 = r32.ordinal();
        if (r13 == 0) goto L21;
        if (r13 == 1) goto L20;
        if (r13 == 2) goto L18;
        return false;
    L18:
        return this.f5574c.equals(r53.f5574c);
    L20:
        return this.f5573b.equals(r53.f5573b);
    L21:
        return true;
    }

    public final int hashCode() {
        a r02 = this.f5572a;
        int r12 = r02.hashCode() + 31;
        int r03 = r02.ordinal();
        if (r03 != 1) goto L5;
        int r13 = r12 * 31;
        int r04 = this.f5573b.hashCode();
    L9:
        return r04 + r13;
    L5:
        if (r03 == 2) goto L7;
        return r12;
    L7:
        r13 = r12 * 31;
        r04 = this.f5574c.hashCode();
        goto L9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        int r02 = this.f5572a.f5571a;
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(r02);
        AbstractC1812s.m(r52, 3, this.f5573b, false);
        AbstractC1812s.m(r52, 4, this.f5574c, false);
        AbstractC1812s.t(r62, r52);
    }

    public c(String r12, int r22, String r32) {
        this.f5572a = b(r22);     // Catch: b -> L6
        this.f5573b = r12;
        this.f5574c = r32;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
