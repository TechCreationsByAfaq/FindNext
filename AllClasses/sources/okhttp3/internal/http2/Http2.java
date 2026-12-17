package okhttp3.internal.http2;

import K5.m;
import W3.a;
import Y5.j;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class Http2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Http2 f14586a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final j f14587b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f14588c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f14589d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f14590e = null;

    static {
        f14586a = new Http2();
        j r22 = j.f7556d;
        f14587b = a.g("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f14588c = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f14589d = new String[64];
        String[] r32 = new String[256];
        int r42 = 0;
        int r52 = 0;
    L4:
        if (r52 >= 256) goto L6;
        String r7 = Integer.toBinaryString(r52);
        l.f(r7, "toBinaryString(it)");
        String r6 = Util.i("%8s", new Object[]{r7}).replace(' ', '0');
        l.f(r6, "replace(...)");
        r32[r52] = r6;
        r52 = r52 + 1;
        goto L4
    L6:
        f14590e = r32;
        String[] r23 = f14589d;
        r23[0] = "";
        r23[1] = "END_STREAM";
        int[] r33 = {1};
        r23[8] = "PADDED";
        int r53 = r33[0];
        r23[r53 | 8] = l.k("|PADDED", r23[r53]);
        r23[4] = "END_HEADERS";
        r23[32] = "PRIORITY";
        r23[36] = "END_HEADERS|PRIORITY";
        int[] r24 = {4, 32, 36};
        int r54 = 0;
    L8:
        if (r54 >= 3) goto L10;
        int r62 = r24[r54];
        r54 = r54 + 1;
        int r72 = r33[0];
        String[] r9 = f14589d;
        int r10 = r72 | r62;
        r9[r10] = r9[r72] + '|' + r9[r62];
        r9[r10 | 8] = r9[r72] + '|' + r9[r62] + "|PADDED";
        goto L8
    L10:
        int r02 = f14589d.length;
    L11:
        if (r42 >= r02) goto L16;
        int r25 = r42 + 1;
        String[] r34 = f14589d;
        if (r34[r42] != null) goto L15;
        r34[r42] = f14590e[r42];
    L15:
        r42 = r25;
        goto L11
    }

    private Http2() {
    }

    public static String a(boolean r10, int r11, int r12, int r13, int r14) {
        String[] r6 = f14588c;
        if (r13 >= r6.length) goto L5;
        String r62 = r6[r13];
    L6:
        if (r14 != 0) goto L8;
        String r132 = "";
    L35:
        if (r10 == false) goto L37;
        String r102 = "<<";
    L39:
        return Util.i("%s 0x%08x %5d %-13s %s", new Object[]{r102, Integer.valueOf(r11), Integer.valueOf(r12), r62, r132});
    L37:
        r102 = ">>";
        goto L39
    L8:
        String[] r7 = f14590e;
        if (r13 == 2) goto L34;
        if (r13 == 3) goto L34;
        if (r13 != 4) goto L13;
    L31:
        if (r14 != 1) goto L33;
        r132 = "ACK";
        goto L35
    L33:
        r132 = r7[r14];
        goto L35
    L13:
        if (r13 == 6) goto L31;
        if (r13 == 7) goto L34;
        if (r13 == 8) goto L34;
        String[] r8 = f14589d;
        if (r14 >= r8.length) goto L21;
        String r72 = r8[r14];
        l.d(r72);
    L22:
        if (r13 == 5) goto L24;
    L26:
        if (r13 == 0) goto L28;
    L30:
        r132 = r72;
        goto L35
    L28:
        if ((r14 & 32) == 0) goto L30;
        r132 = m.g0(r72, "PRIORITY", "COMPRESSED");
        goto L35
    L24:
        if ((r14 & 4) == 0) goto L26;
        r132 = m.g0(r72, "HEADERS", "PUSH_PROMISE");
        goto L35
    L21:
        r72 = r7[r14];
    L34:
        r132 = r7[r14];
        goto L35
    L5:
        r62 = Util.i("0x%02x", new Object[]{Integer.valueOf(r13)});
        goto L6
    }
}
