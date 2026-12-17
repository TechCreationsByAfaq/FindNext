package P2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class g extends AbstractC1960a {
    public static final Parcelable.Creator<g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5582a;

    /* renamed from: b, reason: collision with root package name */
    public final f f5583b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f5584c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5585d;

    static {
        CREATOR = new i(4);
    }

    public g(int r12, String r22, byte[] r32, String r42) {
        this.f5582a = r12;
        this.f5583b = f.a(r22);     // Catch: e -> L6
        this.f5584c = r32;
        this.f5585d = r42;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof g) == true) goto L8;
        return false;
    L8:
        g r53 = (g) r52;
        byte[] r12 = r53.f5584c;
        if (Arrays.equals(this.f5584c, r12) == true) goto L12;
        return false;
    L12:
        if (this.f5583b == r53.f5583b) goto L14;
        return false;
    L14:
        String r54 = r53.f5585d;
        String r13 = this.f5585d;
        if (r13 != null) goto L19;
        if (r54 == null) goto L21;
        return false;
    L21:
        return true;
    L19:
        if (r13.equals(r54) == true) goto L21;
        return false;
    }

    public final int hashCode() {
        int r02 = Arrays.hashCode(this.f5584c) + 31;
        int r03 = r02 * 31;
        int r04 = r03 + this.f5583b.hashCode();
        String r12 = this.f5585d;
        if (r12 != null) goto L5;
        int r13 = 0;
    L7:
        return (r04 * 31) + r13;
    L5:
        r13 = r12.hashCode();
        goto L7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f5582a);
        AbstractC1812s.m(r52, 2, this.f5583b.f5581a, false);
        AbstractC1812s.f(r52, 3, this.f5584c, false);
        AbstractC1812s.m(r52, 4, this.f5585d, false);
        AbstractC1812s.t(r62, r52);
    }
}
