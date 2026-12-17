package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class T extends AbstractC1960a {
    public static final Parcelable.Creator<T> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final byte[][] f4509a;

    static {
        CREATOR = new B2.d(25);
    }

    public T(byte[][] r6) {
        if (r6 == null) goto L5;
        boolean r22 = true;
    L6:
        com.google.android.gms.common.internal.I.b(r22);
        if (1 == ((r6.length & 1) ^ 1)) goto L9;
        boolean r23 = false;
    L10:
        com.google.android.gms.common.internal.I.b(r23);
        int r24 = 0;
    L12:
        if (r24 >= r6.length) goto L29;
        if (r24 != 0) goto L15;
    L16:
        boolean r32 = true;
    L18:
        com.google.android.gms.common.internal.I.b(r32);
        int r33 = r24 + 1;
        if (r6[r33] == null) goto L21;
        boolean r42 = true;
    L22:
        com.google.android.gms.common.internal.I.b(r42);
        int r34 = r6[r33].length;
        if (r34 != 32) goto L25;
    L26:
        boolean r35 = true;
    L28:
        com.google.android.gms.common.internal.I.b(r35);
        r24 = r24 + 2;
        goto L12
    L25:
        if (r34 == 64) goto L26;
        r35 = false;
        goto L28
    L21:
        r42 = false;
        goto L22
    L15:
        if (r6[r24] != null) goto L16;
        r32 = false;
        goto L18
    L29:
        this.f4509a = r6;
        return;
    L9:
        r23 = true;
        goto L10
    L5:
        r22 = false;
        goto L6
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof T) == true) goto L7;
        return false;
    L7:
        return Arrays.deepEquals(this.f4509a, ((T) r22).f4509a);
    }

    public final int hashCode() {
        byte[][] r12 = this.f4509a;
        int r22 = r12.length;
        int r42 = 0;
        int r52 = 0;
    L3:
        if (r42 >= r22) goto L5;
        r52 = r52 ^ Arrays.hashCode(new Object[]{r12[r42]});
        r42 = r42 + 1;
        goto L3
    L5:
        return r52;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r72 = AbstractC1812s.s(20293, r6);
        byte[][] r02 = this.f4509a;
        if (r02 == null) goto L9;
        int r12 = AbstractC1812s.s(1, r6);
        int r22 = r02.length;
        r6.writeInt(r22);
        int r32 = 0;
    L6:
        if (r32 >= r22) goto L8;
        r6.writeByteArray(r02[r32]);
        r32 = r32 + 1;
        goto L6
    L8:
        AbstractC1812s.t(r12, r6);
    L9:
        AbstractC1812s.t(r72, r6);
    }
}
