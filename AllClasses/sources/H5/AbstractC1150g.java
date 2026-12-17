package h5;

import S0.r;
import java.util.Locale;

/* renamed from: h5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1150g {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f12283a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f12284b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f12285c = null;

    static {
        f12283a = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f12284b = new String[64];
        f12285c = new String[256];
        int r22 = 0;
        int r32 = 0;
    L3:
        String[] r42 = f12285c;
        if (r32 >= r42.length) goto L6;
        r42[r32] = String.format("%8s", new Object[]{Integer.toBinaryString(r32)}).replace(' ', '0');
        r32 = r32 + 1;
        goto L3
    L6:
        String[] r33 = f12284b;
        r33[0] = "";
        r33[1] = "END_STREAM";
        int[] r43 = {1};
        r33[8] = "PADDED";
        int r52 = r43[0];
        r33[r52 | 8] = r.u(new StringBuilder(), r33[r52], "|PADDED");
        r33[4] = "END_HEADERS";
        r33[32] = "PRIORITY";
        r33[36] = "END_HEADERS|PRIORITY";
        int[] r34 = {4, 32, 36};
        int r53 = 0;
    L8:
        if (r53 >= 3) goto L10;
        int r6 = r34[r53];
        int r7 = r43[0];
        String[] r8 = f12284b;
        int r10 = r7 | r6;
        r8[r10] = r8[r7] + '|' + r8[r6];
        StringBuilder r11 = new StringBuilder();
        r11.append(r8[r7]);
        r11.append('|');
        r8[r10 | 8] = r.u(r11, r8[r6], "|PADDED");
        r53 = r53 + 1;
    L10:
        String[] r02 = f12284b;
        if (r22 >= r02.length) goto L16;
        if (r02[r22] != null) goto L15;
        r02[r22] = f12285c[r22];
    L15:
        r22 = r22 + 1;
        goto L10
    }

    public static String a(boolean r9, int r10, int r11, byte r12, byte r13) {
        if (r12 >= 10) goto L5;
        String r6 = f12283a[r12];
    L6:
        if (r13 != 0) goto L8;
        String r122 = "";
    L35:
        Locale r132 = Locale.US;
        if (r9 == false) goto L38;
        String r92 = "<<";
    L40:
        return String.format(r132, "%s 0x%08x %5d %-13s %s", new Object[]{r92, Integer.valueOf(r10), Integer.valueOf(r11), r6, r122});
    L38:
        r92 = ">>";
        goto L40
    L8:
        String[] r7 = f12285c;
        if (r12 == 2) goto L34;
        if (r12 == 3) goto L34;
        if (r12 != 4) goto L13;
    L31:
        if (r13 != 1) goto L33;
        r122 = "ACK";
        goto L35
    L33:
        r122 = r7[r13];
        goto L35
    L13:
        if (r12 == 6) goto L31;
        if (r12 == 7) goto L34;
        if (r12 == 8) goto L34;
        if (r13 >= 64) goto L21;
        String r72 = f12284b[r13];
    L22:
        if (r12 == 5) goto L24;
    L26:
        if (r12 == 0) goto L28;
    L30:
        r122 = r72;
        goto L35
    L28:
        if ((r13 & 32) == 0) goto L30;
        r122 = r72.replace("PRIORITY", "COMPRESSED");
        goto L35
    L24:
        if ((r13 & 4) == 0) goto L26;
        r122 = r72.replace("HEADERS", "PUSH_PROMISE");
        goto L35
    L21:
        r72 = r7[r13];
    L34:
        r122 = r7[r13];
        goto L35
    L5:
        r6 = String.format("0x%02x", new Object[]{Byte.valueOf(r12)});
        goto L6
    }
}
