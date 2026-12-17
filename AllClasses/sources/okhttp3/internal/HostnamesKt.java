package okhttp3.internal;

import K5.f;
import K5.m;
import Y5.g;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class HostnamesKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static final InetAddress a(int r17, int r18, String r19) {
        int r22 = 16;
        byte[] r32 = new byte[16];
        boolean r42 = false;
        int r6 = r17;
        int r7 = 0;
        int r8 = -1;
        int r9 = -1;
    L4:
        if (r6 >= r18) goto L68;
        if (r7 == r22) goto L6;
        int r11 = r6 + 2;
        if (r11 <= r18) goto L10;
    L17:
        if (r7 != 0) goto L19;
    L21:
        r9 = r6;
    L55:
        r6 = r9;
        int r23 = 0;
    L56:
        if (r6 >= r18) goto L61;
        int r43 = Util.r(r19.charAt(r6));
        if (r43 == (-1)) goto L61;
        r23 = (r23 << 4) + r43;
        r6 = r6 + 1;
    L61:
        int r44 = r6 - r9;
        if (r44 == 0) goto L67;
        if (r44 > 4) goto L67;
        int r45 = r7 + 1;
        r32[r7] = (byte) ((r23 >>> 8) & 255);
        r7 = r7 + 2;
        r32[r45] = (byte) (r23 & 255);
        r22 = 16;
        r42 = false;
    L67:
        return null;
    L19:
        if (m.h0(r19, ":", r6, r42) == false) goto L23;
        r6 = r6 + 1;
        goto L21
    L23:
        if (m.h0(r19, ".", r6, r42) == false) goto L54;
        int r62 = r7 - 2;
        int r112 = r62;
    L25:
        if (r9 >= r18) goto L52;
        if (r112 == r22) goto L54;
        if (r112 != r62) goto L30;
    L33:
        ?? r14 = r42;
        int r13 = r9;
    L34:
        if (r13 >= r18) goto L48;
        char r15 = r19.charAt(r13);
        if (l.h(r15, 48) < 0) goto L48;
        if (l.h(r15, 57) > 0) goto L48;
        if (r14 != 0) goto L43;
        if (r9 != r13) goto L54;
    L43:
        int r142 = ((r14 * 10) + r15) - 48;
        if (r142 > 255) goto L54;
        r13 = r13 + 1;
        r14 = r142;
    L48:
        if ((r13 - r9) == 0) goto L54;
        r32[r112] = (byte) r14;
        r112 = r112 + 1;
        r9 = r13;
        r22 = 16;
        r42 = false;
        goto L25
    L30:
        if (r19.charAt(r9) != '.') goto L54;
        r9 = r9 + 1;
        goto L33
    L52:
        if (r112 != (r7 + 2)) goto L54;
        r7 = r7 + 2;
        int r02 = 16;
    L69:
        if (r7 == r02) goto L74;
        if (r8 != (-1)) goto L72;
        return null;
    L72:
        int r12 = r7 - r8;
        System.arraycopy(r32, r8, r32, 16 - r12, r12);
        Arrays.fill(r32, r8, (16 - r7) + r8, (byte) 0);
    L74:
        return InetAddress.getByAddress(r32);
    L54:
        return null;
    L10:
        if (m.h0(r19, "::", r6, r42) == false) goto L17;
        if (r8 != (-1)) goto L12;
        r7 = r7 + 2;
        if (r11 == r18) goto L15;
        r8 = r7;
        r9 = r11;
        goto L55
    L15:
        r02 = r22;
        r8 = r7;
        goto L69
    L12:
        return null;
    L6:
        return null;
    L68:
        r02 = r22;
        goto L69
    }

    public static final String b(String r9) {
        l.g(r9, "<this>");
        int r22 = 0;
        int r42 = -1;
        if (f.l0(r9, ":", false) == true) goto L5;
        String r92 = IDN.toASCII(r9);     // Catch: IllegalArgumentException -> L64
        l.f(r92, "toASCII(host)");     // Catch: IllegalArgumentException -> L64
        Locale r12 = Locale.US;     // Catch: IllegalArgumentException -> L64
        l.f(r12, "US");     // Catch: IllegalArgumentException -> L64
        String r93 = r92.toLowerCase(r12);     // Catch: IllegalArgumentException -> L64
        l.f(r93, "this as java.lang.String).toLowerCase(locale)");     // Catch: IllegalArgumentException -> L64
        if (r93.length() != 0) goto L51;
        return null;
    L51:
        int r13 = r93.length();     // Catch: IllegalArgumentException -> L64
        int r52 = 0;
    L52:
        if (r52 >= r13) goto L63;
        int r6 = r52 + 1;     // Catch: IllegalArgumentException -> L64
        char r53 = r93.charAt(r52);     // Catch: IllegalArgumentException -> L64
        if (l.h(r53, 31) <= 0) goto L88;
        if (l.h(r53, 127) >= 0) goto L86;
        if (f.r0(" #%/:?@[\\]", r53, 0, 6) != (-1)) goto L89;
        r52 = r6;
        goto L52
    L89:
        return null;
    L86:
        return null;
    L88:
        return null;
    L63:
        return r93;
    L87:
        return null;
    L5:
        if (m.i0(r9, "[", false) == true) goto L7;
    L9:
        InetAddress r14 = a(0, r9.length(), r9);
    L10:
        if (r14 != null) goto L12;
        return null;
    L12:
        byte[] r32 = r14.getAddress();
        if (r32.length != 16) goto L43;
        int r94 = 0;
        int r15 = 0;
    L16:
        if (r94 >= r32.length) goto L29;
        int r54 = r94;
    L18:
        if (r54 >= 16) goto L24;
        if (r32[r54] != 0) goto L24;
        if (r32[r54 + 1] != 0) goto L24;
        r54 = r54 + 2;
    L24:
        int r8 = r54 - r94;
        if (r8 <= r15) goto L28;
        if (r8 < 4) goto L28;
        r42 = r94;
        r15 = r8;
    L28:
        r94 = r54 + 2;
        goto L16
    L29:
        g r95 = new g();
    L31:
        if (r22 >= r32.length) goto L41;
        if (r22 == r42) goto L34;
        if (r22 <= 0) goto L39;
        r95.H(58);
    L39:
        byte r55 = r32[r22];
        byte[] r62 = Util.f14379a;
        r95.I(((r55 & 255) << 8) | (r32[r22 + 1] & 255));
        r22 = r22 + 2;
        goto L31
    L34:
        r95.H(58);
        r22 = r22 + r15;
        if (r22 != 16) goto L31;
        r95.H(58);
        goto L31
    L41:
        return r95.z();
    L43:
        if (r32.length != 4) goto L47;
        return r14.getHostAddress();
    L47:
        throw new AssertionError("Invalid IPv6 address: '" + r9 + '\'');
    L7:
        if (r9.endsWith("]") == false) goto L9;
        r14 = a(1, r9.length() - 1, r9);
        goto L10
    }
}
