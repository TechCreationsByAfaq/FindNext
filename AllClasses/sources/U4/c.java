package u4;

import I0.f;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleException;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import w3.d;

/* loaded from: classes.dex */
public abstract class c {
    public static int A(Parcel r6) {
        int r02 = r6.readInt();
        int r12 = y(r02, r6);
        char r22 = (char) r02;
        int r32 = r6.dataPosition();
        if (r22 != 20293) goto L12;
        int r13 = r12 + r32;
        if (r13 >= r32) goto L7;
    L9:
        int r23 = String.valueOf(r32).length();
        StringBuilder r52 = new StringBuilder((r23 + 32) + String.valueOf(r13).length());
        r52.append("Size read is invalid start=");
        r52.append(r32);
        r52.append(" end=");
        r52.append(r13);
        throw new f(r52.toString(), r6);
    L7:
        if (r13 > r6.dataSize()) goto L9;
        return r13;
    L12:
        throw new f("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(r02))), r6);
    }

    public static void B(Parcel r52, int r6, int r7) {
        int r62 = y(r6, r52);
        if (r62 != r7) goto L5;
        return;
    L5:
        String r12 = Integer.toHexString(r62);
        int r22 = String.valueOf(r7).length();
        int r32 = String.valueOf(r62).length();
        int r23 = ((r22 + 19) + r32) + 4;
        StringBuilder r24 = new StringBuilder((String.valueOf(r12).length() + r23) + 1);
        r24.append("Expected size ");
        r24.append(r7);
        r24.append(" got ");
        r24.append(r62);
        r24.append(" (0x");
        r24.append(r12);
        r24.append(")");
        throw new f(r24.toString(), r52);
    }

    public static void C(Parcel r52, int r6, int r7) {
        if (r6 != r7) goto L4;
        return;
    L4:
        String r12 = Integer.toHexString(r6);
        int r22 = String.valueOf(r7).length();
        int r32 = String.valueOf(r6).length();
        int r23 = ((r22 + 19) + r32) + 4;
        StringBuilder r24 = new StringBuilder((String.valueOf(r12).length() + r23) + 1);
        r24.append("Expected size ");
        r24.append(r7);
        r24.append(" got ");
        r24.append(r6);
        r24.append(" (0x");
        r24.append(r12);
        r24.append(")");
        throw new f(r24.toString(), r52);
    }

    public static final void a(MapboxMap r12, AbstractC1780b r22, LayerPosition r32) {
        l.g(r12, "<this>");
        l.g(r22, "layer");
        r22.f15877b = r12;
        String r13 = r12.addPersistentStyleLayer(r22.a(), r32).getError();
        if (r13 != null) goto L6;
        return;
    L6:
        throw new MapboxStyleException("Add persistent layer failed: ".concat(r13));
    }

    public static final void b(Closeable r02, Throwable r12) {
        if (r02 == null) goto L12;
        if (r12 != null) goto L10;
        r02.close();
        return;
    L10:
        r02.close();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        D5.b.i(r12, th);
        return;
    }

    public static BigDecimal c(int r32, Parcel r42) {
        int r33 = y(r32, r42);
        int r02 = r42.dataPosition();
        if (r33 != 0) goto L6;
        return null;
    L6:
        byte[] r12 = r42.createByteArray();
        int r22 = r42.readInt();
        r42.setDataPosition(r02 + r33);
        return new BigDecimal(new BigInteger(r12), r22);
    }

    public static Bundle d(int r22, Parcel r32) {
        int r23 = y(r22, r32);
        int r02 = r32.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        Bundle r12 = r32.readBundle();
        r32.setDataPosition(r02 + r23);
        return r12;
    }

    public static byte[] e(int r22, Parcel r32) {
        int r23 = y(r22, r32);
        int r02 = r32.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        byte[] r12 = r32.createByteArray();
        r32.setDataPosition(r02 + r23);
        return r12;
    }

    public static int[] f(int r22, Parcel r32) {
        int r23 = y(r22, r32);
        int r02 = r32.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        int[] r12 = r32.createIntArray();
        r32.setDataPosition(r02 + r23);
        return r12;
    }

    public static Parcelable g(Parcel r12, int r22, Parcelable.Creator r32) {
        int r23 = y(r22, r12);
        int r02 = r12.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        Parcelable r33 = (Parcelable) r32.createFromParcel(r12);
        r12.setDataPosition(r02 + r23);
        return r33;
    }

    public static String h(int r22, Parcel r32) {
        int r23 = y(r22, r32);
        int r02 = r32.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        String r12 = r32.readString();
        r32.setDataPosition(r02 + r23);
        return r12;
    }

    public static String[] i(int r22, Parcel r32) {
        int r23 = y(r22, r32);
        int r02 = r32.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        String[] r12 = r32.createStringArray();
        r32.setDataPosition(r02 + r23);
        return r12;
    }

    public static ArrayList j(int r22, Parcel r32) {
        int r23 = y(r22, r32);
        int r02 = r32.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        ArrayList<String> r12 = r32.createStringArrayList();
        r32.setDataPosition(r02 + r23);
        return r12;
    }

    public static Object[] k(Parcel r12, int r22, Parcelable.Creator r32) {
        int r23 = y(r22, r12);
        int r02 = r12.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        Object[] r33 = r12.createTypedArray(r32);
        r12.setDataPosition(r02 + r23);
        return r33;
    }

    public static ArrayList l(Parcel r12, int r22, Parcelable.Creator r32) {
        int r23 = y(r22, r12);
        int r02 = r12.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        ArrayList r33 = r12.createTypedArrayList(r32);
        r12.setDataPosition(r02 + r23);
        return r33;
    }

    public static int m(int r52, int r6, RoundingMode r7) {
        if (r6 == 0) goto L33;
        int r02 = r52 / r6;
        int r12 = r52 - (r6 * r02);
        if (r12 != 0) goto L6;
        return r02;
    L6:
        boolean r22 = true;
        int r53 = ((r52 ^ r6) >> 31) | 1;
        switch(d.f16363a[r7.ordinal()]) {
            case 1: goto L34;
            case 2: goto L34;
            case 3: goto L31;
            case 4: goto L29;
            case 5: goto L27;
            case 6: goto L10;
            case 7: goto L10;
            case 8: goto L10;
            default: goto L9;
        };
    L10:
        int r13 = Math.abs(r12);
        int r14 = r13 - (Math.abs(r6) - r13);
        if (r14 == 0) goto L13;
        if (r14 > 0) goto L31;
        return r02;
    L13:
        if (r7 == RoundingMode.HALF_UP) goto L31;
        if (r7 != RoundingMode.HALF_EVEN) goto L17;
        boolean r62 = true;
    L19:
        if ((r02 & 1) != 0) goto L23;
        r22 = false;
    L23:
        if ((r62 & r22) == true) goto L31;
        return r02;
    L17:
        r62 = false;
        goto L19
    L27:
        if (r53 < 0) goto L31;
        return r02;
    L29:
        if (r53 > 0) goto L31;
        return r02;
    L34:
        return r02;
    L9:
        throw new AssertionError();
    L31:
        return r02 + r53;
    L33:
        throw new ArithmeticException("/ by zero");
    }

    public static void n(int r32, Parcel r42) {
        if (r42.dataPosition() != r32) goto L5;
        return;
    L5:
        StringBuilder r22 = new StringBuilder(String.valueOf(r32).length() + 26);
        r22.append("Overread allowed size end=");
        r22.append(r32);
        throw new f(r22.toString(), r42);
    }

    public static final boolean o(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static boolean p(int r12, Parcel r22) {
        B(r22, r12, 4);
        if (r22.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static double q(int r12, Parcel r22) {
        B(r22, r12, 8);
        return r22.readDouble();
    }

    public static Double r(int r12, Parcel r22) {
        int r13 = y(r12, r22);
        if (r13 != 0) goto L6;
        return null;
    L6:
        C(r22, r13, 8);
        return Double.valueOf(r22.readDouble());
    }

    public static float s(int r12, Parcel r22) {
        B(r22, r12, 4);
        return r22.readFloat();
    }

    public static IBinder t(int r22, Parcel r32) {
        int r23 = y(r22, r32);
        int r02 = r32.dataPosition();
        if (r23 != 0) goto L6;
        return null;
    L6:
        IBinder r12 = r32.readStrongBinder();
        r32.setDataPosition(r02 + r23);
        return r12;
    }

    public static int u(int r12, Parcel r22) {
        B(r22, r12, 4);
        return r22.readInt();
    }

    public static Integer v(int r12, Parcel r22) {
        int r13 = y(r12, r22);
        if (r13 != 0) goto L6;
        return null;
    L6:
        C(r22, r13, 4);
        return Integer.valueOf(r22.readInt());
    }

    public static long w(int r12, Parcel r22) {
        B(r22, r12, 8);
        return r22.readLong();
    }

    public static Long x(int r12, Parcel r22) {
        int r13 = y(r12, r22);
        if (r13 != 0) goto L6;
        return null;
    L6:
        C(r22, r13, 8);
        return Long.valueOf(r22.readLong());
    }

    public static int y(int r22, Parcel r32) {
        if ((r22 & (-65536)) == (-65536)) goto L7;
        return (char) (r22 >> 16);
    L7:
        return r32.readInt();
    }

    public static void z(int r12, Parcel r22) {
        int r13 = y(r12, r22);
        r22.setDataPosition(r22.dataPosition() + r13);
    }
}
