package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzer;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0453h extends AbstractC1960a {
    public static final Parcelable.Creator<C0453h> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final float[] f5789a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5790b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5791c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5792d;

    /* renamed from: e, reason: collision with root package name */
    public final byte f5793e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5794f;

    /* renamed from: l, reason: collision with root package name */
    public final float f5795l;

    static {
        CREATOR = new P2.i(27);
    }

    public C0453h(float[] r7, float r8, float r9, long r10, byte r12, float r13, float r14) {
        boolean r15 = true;
        if (r7 != null) goto L5;
    L7:
        boolean r32 = false;
    L8:
        zzer.zzb(r32, "Input attitude array should be of length 4.");
        if (Float.isNaN(r7[0]) == false) goto L11;
    L17:
        boolean r33 = false;
    L18:
        zzer.zzb(r33, "Input attitude cannot contain NaNs.");
        if (r8 >= 0.0f) goto L21;
    L23:
        boolean r42 = false;
    L24:
        zzer.zza(r42);
        if (r9 >= 0.0f) goto L27;
    L29:
        boolean r43 = false;
    L30:
        zzer.zza(r43);
        if (r14 >= 0.0f) goto L33;
    L35:
        boolean r34 = false;
    L36:
        zzer.zza(r34);
        if (r10 >= 0) goto L40;
        r15 = false;
    L40:
        zzer.zza(r15);
        this.f5789a = r7;
        this.f5790b = r8;
        this.f5791c = r9;
        this.f5794f = r13;
        this.f5795l = r14;
        this.f5792d = r10;
        this.f5793e = (byte) (((byte) (((byte) (r12 | 16)) | 4)) | 8);
        return;
    L33:
        if (r14 > 180.0f) goto L35;
        r34 = true;
        goto L36
    L27:
        if (r9 > 180.0f) goto L29;
        r43 = true;
        goto L30
    L21:
        if (r8 >= 360.0f) goto L23;
        r42 = true;
        goto L24
    L11:
        if (Float.isNaN(r7[1]) == true) goto L17;
        if (Float.isNaN(r7[2]) == true) goto L17;
        if (Float.isNaN(r7[3]) == true) goto L17;
        r33 = true;
        goto L18
    L5:
        if (r7.length != 4) goto L7;
        r32 = true;
        goto L8
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0453h) == true) goto L8;
        return false;
    L8:
        C0453h r82 = (C0453h) r8;
        byte r12 = this.f5793e;
        if ((r12 & 32) == 0) goto L11;
        boolean r32 = true;
    L13:
        if ((r82.f5793e & 32) == 0) goto L15;
        boolean r42 = true;
    L16:
        if (r32 == r42) goto L18;
    L22:
        boolean r33 = false;
    L24:
        if ((r12 & 64) == 0) goto L26;
        boolean r43 = true;
    L28:
        if ((r82.f5793e & 64) == 0) goto L30;
        boolean r52 = true;
    L31:
        if (r43 == r52) goto L33;
    L37:
        boolean r13 = false;
    L39:
        if (Float.compare(this.f5790b, r82.f5790b) == 0) goto L41;
    L49:
        return false;
    L41:
        if (Float.compare(this.f5791c, r82.f5791c) != 0) goto L49;
        if (r33 == false) goto L49;
        if (r13 == false) goto L49;
        if (this.f5792d != r82.f5792d) goto L49;
        if (Arrays.equals(this.f5789a, r82.f5789a) == false) goto L49;
        return true;
    L33:
        if ((r12 & 64) != 0) goto L35;
    L36:
        r13 = true;
        goto L39
    L35:
        if (Float.compare(this.f5795l, r82.f5795l) != 0) goto L37;
    L30:
        r52 = false;
        goto L31
    L26:
        r43 = false;
        goto L28
    L18:
        if ((r12 & 32) != 0) goto L20;
    L21:
        r33 = true;
        goto L24
    L20:
        if (Float.compare(this.f5794f, r82.f5794f) != 0) goto L22;
    L15:
        r42 = false;
        goto L16
    L11:
        r32 = false;
        goto L13
    }

    public final int hashCode() {
        Float r02 = Float.valueOf(this.f5790b);
        Float r12 = Float.valueOf(this.f5791c);
        Float r22 = Float.valueOf(this.f5795l);
        Long r32 = Long.valueOf(this.f5792d);
        Byte r42 = Byte.valueOf(this.f5793e);
        return Arrays.hashCode(new Object[]{r02, r12, r22, r32, this.f5789a, r42});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("DeviceOrientation[attitude=");
        r02.append(Arrays.toString(this.f5789a));
        r02.append(", headingDegrees=");
        r02.append(this.f5790b);
        r02.append(", headingErrorDegrees=");
        r02.append(this.f5791c);
        if ((this.f5793e & 64) == 0) goto L5;
        r02.append(", conservativeHeadingErrorDegrees=");
        r02.append(this.f5795l);
    L5:
        r02.append(", elapsedRealtimeNs=");
        r02.append(this.f5792d);
        r02.append(']');
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r72 = AbstractC1812s.s(20293, r6);
        float[] r02 = (float[]) this.f5789a.clone();
        int r12 = AbstractC1812s.s(1, r6);
        r6.writeFloatArray(r02);
        AbstractC1812s.t(r12, r6);
        AbstractC1812s.r(r6, 4, 4);
        r6.writeFloat(this.f5790b);
        AbstractC1812s.r(r6, 5, 4);
        r6.writeFloat(this.f5791c);
        AbstractC1812s.r(r6, 6, 8);
        r6.writeLong(this.f5792d);
        AbstractC1812s.r(r6, 7, 4);
        r6.writeInt(this.f5793e);
        AbstractC1812s.r(r6, 8, 4);
        r6.writeFloat(this.f5794f);
        AbstractC1812s.r(r6, 9, 4);
        r6.writeFloat(this.f5795l);
        AbstractC1812s.t(r72, r6);
    }
}
