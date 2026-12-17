package v;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.BorderModifierNodeElement;
import e0.InterfaceC1006q;
import java.util.List;
import k0.AbstractC1241a;
import v0.C1820a;

/* renamed from: v.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1812s {
    public static final long a(int r6) {
        long r02 = (r6 << 32) | (0 & 4294967295L);
        int r62 = C1820a.f16120n;
        return r02;
    }

    public static final InterfaceC1006q b(InterfaceC1006q r12, float r22, long r32, l0.S r52) {
        return r12.e(new BorderModifierNodeElement(r22, new l0.U(r32), r52));
    }

    public static final int c(int r12, int r22, int r32) {
        if (r32 <= 0) goto L18;
        if (r12 >= r22) goto L38;
        int r02 = r22 % r32;
        if (r02 >= 0) goto L9;
        r02 = r02 + r32;
    L9:
        int r13 = r12 % r32;
        if (r13 >= 0) goto L13;
        r13 = r13 + r32;
    L13:
        int r03 = (r02 - r13) % r32;
        if (r03 >= 0) goto L37;
        r03 = r03 + r32;
    L37:
        return r22 - r03;
    L38:
        return r22;
    L18:
        if (r32 >= 0) goto L36;
        if (r12 <= r22) goto L39;
        int r33 = -r32;
        int r14 = r12 % r33;
        if (r14 >= 0) goto L25;
        r14 = r14 + r33;
    L25:
        int r04 = r22 % r33;
        if (r04 >= 0) goto L29;
        r04 = r04 + r33;
    L29:
        int r15 = (r14 - r04) % r33;
        if (r15 >= 0) goto L34;
        r15 = r15 + r33;
    L34:
        return r22 + r15;
    L39:
        return r22;
    L36:
        throw new IllegalArgumentException("Step is zero.");
    }

    public static final long d(float r22, long r32) {
        return v0.c.a(Math.max(0.0f, AbstractC1241a.b(r32) - r22), Math.max(0.0f, AbstractC1241a.c(r32) - r22));
    }

    public static void e(Parcel r02, int r12, Bundle r22, boolean r32) {
        if (r22 != null) goto L6;
        if (r32 == false) goto L8;
        r(r02, r12, 0);
        return;
    L8:
        return;
    L6:
        int r13 = s(r12, r02);
        r02.writeBundle(r22);
        t(r13, r02);
    }

    public static void f(Parcel r02, int r12, byte[] r22, boolean r32) {
        if (r22 != null) goto L6;
        if (r32 == false) goto L8;
        r(r02, r12, 0);
        return;
    L8:
        return;
    L6:
        int r13 = s(r12, r02);
        r02.writeByteArray(r22);
        t(r13, r02);
    }

    public static void g(Parcel r12, int r22, Double r32) {
        if (r32 != null) goto L4;
        return;
    L4:
        r(r12, r22, 8);
        r12.writeDouble(r32.doubleValue());
    }

    public static void h(Parcel r02, int r12, IBinder r22) {
        if (r22 != null) goto L4;
        return;
    L4:
        int r13 = s(r12, r02);
        r02.writeStrongBinder(r22);
        t(r13, r02);
    }

    public static void i(Parcel r02, int r12, int[] r22, boolean r32) {
        if (r22 != null) goto L6;
        if (r32 == false) goto L8;
        r(r02, r12, 0);
        return;
    L8:
        return;
    L6:
        int r13 = s(r12, r02);
        r02.writeIntArray(r22);
        t(r13, r02);
    }

    public static void j(Parcel r12, int r22, Integer r32) {
        if (r32 != null) goto L4;
        return;
    L4:
        r(r12, r22, 4);
        r12.writeInt(r32.intValue());
    }

    public static void k(Parcel r12, int r22, Long r32) {
        if (r32 != null) goto L4;
        return;
    L4:
        r(r12, r22, 8);
        r12.writeLong(r32.longValue());
    }

    public static void l(Parcel r02, int r12, Parcelable r22, int r32, boolean r42) {
        if (r22 != null) goto L6;
        if (r42 == false) goto L8;
        r(r02, r12, 0);
        return;
    L8:
        return;
    L6:
        int r13 = s(r12, r02);
        r22.writeToParcel(r02, r32);
        t(r13, r02);
    }

    public static void m(Parcel r02, int r12, String r22, boolean r32) {
        if (r22 != null) goto L6;
        if (r32 == false) goto L8;
        r(r02, r12, 0);
        return;
    L8:
        return;
    L6:
        int r13 = s(r12, r02);
        r02.writeString(r22);
        t(r13, r02);
    }

    public static void n(Parcel r02, int r12, String[] r22, boolean r32) {
        if (r22 != null) goto L6;
        if (r32 == false) goto L8;
        r(r02, r12, 0);
        return;
    L8:
        return;
    L6:
        int r13 = s(r12, r02);
        r02.writeStringArray(r22);
        t(r13, r02);
    }

    public static void o(Parcel r02, int r12, List r22) {
        if (r22 != null) goto L4;
        return;
    L4:
        int r13 = s(r12, r02);
        r02.writeStringList(r22);
        t(r13, r02);
    }

    public static void p(Parcel r6, int r7, Parcelable[] r8, int r9) {
        if (r8 != null) goto L4;
        return;
    L4:
        int r72 = s(r7, r6);
        int r02 = r8.length;
        r6.writeInt(r02);
        int r22 = 0;
    L5:
        if (r22 >= r02) goto L11;
        Parcelable r32 = r8[r22];
        if (r32 != null) goto L9;
        r6.writeInt(0);
    L10:
        r22 = r22 + 1;
        goto L5
    L9:
        int r42 = r6.dataPosition();
        r6.writeInt(1);
        int r52 = r6.dataPosition();
        r32.writeToParcel(r6, r9);
        int r33 = r6.dataPosition();
        r6.setDataPosition(r42);
        r6.writeInt(r33 - r52);
        r6.setDataPosition(r33);
        goto L10
    L11:
        t(r72, r6);
    }

    public static void q(Parcel r52, int r6, List r7, boolean r8) {
        if (r7 != null) goto L7;
        if (r8 == false) goto L19;
        r(r52, r6, 0);
        return;
    L19:
        return;
    L7:
        int r62 = s(r6, r52);
        int r82 = r7.size();
        r52.writeInt(r82);
        int r12 = 0;
    L8:
        if (r12 >= r82) goto L14;
        Parcelable r22 = (Parcelable) r7.get(r12);
        if (r22 != null) goto L12;
        r52.writeInt(0);
    L13:
        r12 = r12 + 1;
        goto L8
    L12:
        int r32 = r52.dataPosition();
        r52.writeInt(1);
        int r42 = r52.dataPosition();
        r22.writeToParcel(r52, 0);
        int r23 = r52.dataPosition();
        r52.setDataPosition(r32);
        r52.writeInt(r23 - r42);
        r52.setDataPosition(r23);
        goto L13
    L14:
        t(r62, r52);
    }

    public static void r(Parcel r02, int r12, int r22) {
        r02.writeInt(r12 | (r22 << 16));
    }

    public static int s(int r12, Parcel r22) {
        r22.writeInt(r12 | (-65536));
        r22.writeInt(0);
        return r22.dataPosition();
    }

    public static void t(int r22, Parcel r32) {
        int r02 = r32.dataPosition();
        r32.setDataPosition(r22 - 4);
        r32.writeInt(r02 - r22);
        r32.setDataPosition(r02);
    }
}
