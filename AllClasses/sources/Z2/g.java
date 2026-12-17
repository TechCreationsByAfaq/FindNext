package Z2;

import j5.C1233a;
import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class g {
    static {
        new f();
    }

    public static byte[] a(ArrayDeque r6, int r7) {
        if (r6.isEmpty() == true) goto L5;
        byte[] r02 = (byte[]) r6.remove();
        if (r02.length != r7) goto L9;
        return r02;
    L9:
        int r22 = r7 - r02.length;
        byte[] r03 = Arrays.copyOf(r02, r7);
    L10:
        if (r22 <= 0) goto L12;
        byte[] r32 = (byte[]) r6.remove();
        int r42 = Math.min(r22, r32.length);
        System.arraycopy(r32, 0, r03, r7 - r22, r42);
        r22 = r22 - r42;
        goto L10
    L12:
        return r03;
    L5:
        return new byte[0];
    }

    public static byte[] b(C1233a r10) {
        ArrayDeque r02 = new ArrayDeque(20);
        int r22 = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int r42 = 0;
    L4:
        if (r42 >= 2147483639) goto L23;
        int r6 = Math.min(r22, 2147483639 - r42);
        byte[] r7 = new byte[r6];
        r02.add(r7);
        int r8 = 0;
    L6:
        if (r8 >= r6) goto L12;
        int r9 = r10.read(r7, r8, r6 - r8);
        if (r9 == (-1)) goto L39;
        r8 = r8 + r9;
        r42 = r42 + r9;
        goto L6
    L39:
        return a(r02, r42);
    L12:
        if (r22 >= 4096) goto L14;
        int r52 = 4;
    L15:
        long r62 = r22 * r52;
        if (r62 > 2147483647L) goto L17;
        if (r62 < (-2147483648L)) goto L20;
        r22 = (int) r62;
        goto L4
    L20:
        r22 = Integer.MIN_VALUE;
        goto L4
    L17:
        r22 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        goto L4
    L14:
        r52 = 2;
        goto L15
    L23:
        if (r10.read() != (-1)) goto L27;
        return a(r02, 2147483639);
    L27:
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }
}
