package U1;

import S0.r;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final W3.a f7009a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f7010b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f7011c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f7012d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f7013e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f7014f = null;
    public static final byte[] g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f7015h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f7016i = null;
    public static final byte[] j = null;

    static {
        f7009a = new W3.a();
        f7010b = new byte[]{112, 114, 111, 0};
        f7011c = new byte[]{112, 114, 109, 0};
        f7012d = new byte[]{48, 49, 53, 0};
        f7013e = new byte[]{48, 49, 48, 0};
        f7014f = new byte[]{48, 48, 57, 0};
        g = new byte[]{48, 48, 53, 0};
        f7015h = new byte[]{48, 48, 49, 0};
        f7016i = new byte[]{48, 48, 49, 0};
        j = new byte[]{48, 48, 50, 0};
    }

    public static byte[] a(byte[] r32) {
        Deflater r02 = new Deflater(1);
        ByteArrayOutputStream r12 = new ByteArrayOutputStream();
        DeflaterOutputStream r22 = new DeflaterOutputStream(r12, r02);     // Catch: Throwable -> L8
        r22.write(r32);     // Catch: Throwable -> L10
        r22.close();     // Catch: Throwable -> L8
        r02.end();
        return r12.toByteArray();
    L10:
        th = move-exception;
        r22.close();     // Catch: Throwable -> L13
    L15:
        throw th;     // Catch: Throwable -> L8
    L13:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r02.end();
        throw th;
    }

    public static byte[] b(b[] r8, byte[] r9) {
        int r02 = r8.length;
        int r12 = 0;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r02) goto L5;
        b r42 = r8[r22];
        r32 = r32 + (((((r42.g * 2) + 7) & (-8)) / 8) + (((r42.f7005e * 2) + (d(r42.f7001a, r42.f7002b, r9).getBytes(StandardCharsets.UTF_8).length + 16)) + r42.f7006f));
        r22 = r22 + 1;
        goto L3
    L5:
        ByteArrayOutputStream r03 = new ByteArrayOutputStream(r32);
        if (Arrays.equals(r9, f7014f) == false) goto L10;
        int r23 = r8.length;
    L8:
        if (r12 >= r23) goto L17;
        b r43 = r8[r12];
        q(r03, r43, d(r43.f7001a, r43.f7002b, r9));
        p(r03, r43);
        r12 = r12 + 1;
    L17:
        if (r03.size() != r32) goto L21;
        return r03.toByteArray();
    L21:
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + r03.size() + " expected=" + r32);
    L10:
        int r24 = r8.length;
        int r44 = 0;
    L11:
        if (r44 >= r24) goto L13;
        b r52 = r8[r44];
        q(r03, r52, d(r52.f7001a, r52.f7002b, r9));
        r44 = r44 + 1;
        goto L11
    L13:
        int r92 = r8.length;
    L14:
        if (r12 >= r92) goto L17;
        p(r03, r8[r12]);
        r12 = r12 + 1;
        goto L14
    }

    public static boolean c(File r6) {
        if (r6.isDirectory() == false) goto L16;
        File[] r62 = r6.listFiles();
        if (r62 != null) goto L7;
        return false;
    L7:
        int r22 = r62.length;
        int r32 = 0;
        boolean r42 = true;
    L8:
        if (r32 >= r22) goto L15;
        if (c(r62[r32]) == false) goto L13;
        if (r42 == false) goto L13;
        r42 = true;
    L14:
        r32 = r32 + 1;
    L13:
        r42 = false;
        goto L14
    L15:
        return r42;
    L16:
        r6.delete();
        return true;
    }

    public static String d(String r6, String r7, byte[] r8) {
        byte[] r02 = f7015h;
        boolean r12 = Arrays.equals(r8, r02);
        byte[] r22 = g;
        String r32 = "!";
        if (r12 == false) goto L6;
    L4:
        Object r13 = ":";
    L10:
        if (r6.length() > 0) goto L19;
        if ("!".equals(r13) == false) goto L15;
        return r7.replace(":", "!");
    L15:
        if (":".equals(r13) == true) goto L17;
        return r7;
    L17:
        return r7.replace("!", ":");
    L19:
        if (r7.equals("classes.dex") == false) goto L22;
        return r6;
    L22:
        if (r7.contains("!") == true) goto L38;
        if (r7.contains(":") == true) goto L38;
        if (r7.endsWith(".apk") == false) goto L29;
        return r7;
    L29:
        StringBuilder r14 = new StringBuilder();
        r14.append(r6);
        if (Arrays.equals(r8, r02) == false) goto L33;
    L31:
        r32 = ":";
    L36:
        return r.u(r14, r32, r7);
    L33:
        if (Arrays.equals(r8, r22) == false) goto L36;
    L38:
        if ("!".equals(r13) == false) goto L41;
        return r7.replace(":", "!");
    L41:
        if (":".equals(r13) == true) goto L43;
        return r7;
    L43:
        return r7.replace("!", ":");
    L6:
        if (Arrays.equals(r8, r22) == true) goto L4;
        r13 = "!";
        goto L10
    }

    public static void e(PackageInfo r22, File r32) {
        DataOutputStream r33 = new DataOutputStream(new FileOutputStream(new File(r32, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));     // Catch: IOException -> L14
        r33.writeLong(r22.lastUpdateTime);     // Catch: Throwable -> L7
        r33.close();     // Catch: IOException -> L14
        return;
    L7:
        th = move-exception;
        r33.close();     // Catch: Throwable -> L10
    L12:
        throw th;     // Catch: IOException -> L14
    L10:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L14
    }

    public static byte[] f(InputStream r32, int r42) {
        byte[] r02 = new byte[r42];
        int r12 = 0;
    L3:
        if (r12 >= r42) goto L9;
        int r22 = r32.read(r02, r12, r42 - r12);
        if (r22 < 0) goto L8;
        r12 = r12 + r22;
        goto L3
    L8:
        throw new IllegalStateException(f5.f.q(r42, "Not enough bytes to read: "));
    L9:
        return r02;
    }

    public static int[] g(ByteArrayInputStream r52, int r6) {
        int[] r02 = new int[r6];
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r6) goto L5;
        r22 = r22 + ((int) m(r52, 2));
        r02[r12] = r22;
        r12 = r12 + 1;
        goto L3
    L5:
        return r02;
    }

    public static byte[] h(FileInputStream r8, int r9, int r10) {
        Inflater r02 = new Inflater();
        byte[] r12 = new byte[r10];     // Catch: Throwable -> L15
        byte[] r22 = new byte[2048];     // Catch: Throwable -> L15
        int r42 = 0;
        int r52 = 0;
    L5:
        if (r02.finished() == true) goto L22;
        if (r02.needsDictionary() == true) goto L22;
        if (r42 >= r9) goto L22;
        int r6 = r8.read(r22);     // Catch: Throwable -> L15
        if (r6 < 0) goto L21;
        r02.setInput(r22, 0, r6);     // Catch: Throwable -> L15
        r52 = r52 + r02.inflate(r12, r52, r10 - r52);
        r42 = r42 + r6;
        goto L5
    L17:
        e = move-exception;
        throw new IllegalStateException(e.getMessage());     // Catch: Throwable -> L15
    L21:
        throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + r9 + " bytes");     // Catch: Throwable -> L15
    L22:
        if (r42 != r9) goto L30;
        if (r02.finished() == false) goto L28;
        r02.end();
        return r12;
    L28:
        throw new IllegalStateException("Inflater did not finish");     // Catch: Throwable -> L15
    L30:
        throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + r9 + " actual=" + r42);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r02.end();
        throw th;
    }

    public static b[] i(FileInputStream r6, byte[] r7, byte[] r8, b[] r9) {
        byte[] r02 = f7016i;
        if (Arrays.equals(r7, r02) == false) goto L27;
        if (Arrays.equals(f7012d, r8) == true) goto L25;
        if (Arrays.equals(r7, r02) == false) goto L23;
        int r72 = (int) m(r6, 1);
        long r03 = m(r6, 4);
        byte[] r82 = h(r6, (int) m(r6, 4), (int) r03);
        if (r6.read() > 0) goto L21;
        ByteArrayInputStream r62 = new ByteArrayInputStream(r82);
        b[] r73 = j(r62, r72, r9);     // Catch: Throwable -> L14
        r62.close();
        return r73;
    L14:
        th = move-exception;
        r62.close();     // Catch: Throwable -> L17
    L19:
        throw th;
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    L21:
        throw new IllegalStateException("Content found after the end of file");
    L23:
        throw new IllegalStateException("Unsupported meta version");
    L25:
        throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
    L27:
        if (Arrays.equals(r7, j) == false) goto L43;
        int r74 = (int) m(r6, 2);
        long r04 = m(r6, 4);
        byte[] r05 = h(r6, (int) m(r6, 4), (int) r04);
        if (r6.read() > 0) goto L41;
        ByteArrayInputStream r63 = new ByteArrayInputStream(r05);
        b[] r75 = k(r63, r8, r74, r9);     // Catch: Throwable -> L34
        r63.close();
        return r75;
    L34:
        th = move-exception;
        r63.close();     // Catch: Throwable -> L37
    L39:
        throw th;
    L37:
        th = move-exception;
        th.addSuppressed(th);
        goto L39
    L41:
        throw new IllegalStateException("Content found after the end of file");
    L43:
        throw new IllegalStateException("Unsupported meta version");
    }

    public static b[] j(ByteArrayInputStream r8, int r9, b[] r10) {
        int r12 = 0;
        if (r8.available() != 0) goto L7;
        return new b[0];
    L7:
        if (r9 != r10.length) goto L19;
        String[] r02 = new String[r9];
        int[] r22 = new int[r9];
        int r32 = 0;
    L9:
        if (r32 >= r9) goto L11;
        int r52 = (int) m(r8, 2);
        r22[r32] = (int) m(r8, 2);
        r02[r32] = new String(f(r8, r52), StandardCharsets.UTF_8);
        r32 = r32 + 1;
    L11:
        if (r12 >= r9) goto L17;
        b r33 = r10[r12];
        if (r33.f7002b.equals(r02[r12]) == false) goto L16;
        int r42 = r22[r12];
        r33.f7005e = r42;
        r33.f7007h = g(r8, r42);
        r12 = r12 + 1;
        goto L11
    L16:
        throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
    L17:
        return r10;
    L19:
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static b[] k(ByteArrayInputStream r10, byte[] r11, int r12, b[] r13) {
        if (r10.available() != 0) goto L7;
        return new b[0];
    L7:
        if (r12 != r13.length) goto L35;
        int r02 = 0;
    L9:
        if (r02 >= r12) goto L33;
        m(r10, 2);
        String r42 = new String(f(r10, (int) m(r10, 2)), StandardCharsets.UTF_8);
        long r52 = m(r10, 4);
        int r22 = (int) m(r10, 2);
        b r7 = null;
        if (r13.length <= 0) goto L26;
        int r32 = r42.indexOf("!");
        if (r32 >= 0) goto L16;
        r32 = r42.indexOf(":");
    L16:
        if (r32 <= 0) goto L18;
        String r33 = r42.substring(r32 + 1);
    L19:
        int r8 = 0;
    L21:
        if (r8 >= r13.length) goto L26;
        if (r13[r8].f7002b.equals(r33) == true) goto L24;
        r8 = r8 + 1;
        goto L21
    L24:
        r7 = r13[r8];
        goto L26
    L18:
        r33 = r42;
    L26:
        if (r7 == null) goto L32;
        r7.f7004d = r52;
        int[] r34 = g(r10, r22);
        if (Arrays.equals(r11, f7015h) == false) goto L30;
        r7.f7005e = r22;
        r7.f7007h = r34;
    L30:
        r02 = r02 + 1;
        goto L9
    L32:
        throw new IllegalStateException("Missing profile key: ".concat(r42));
    L33:
        return r13;
    L35:
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static b[] l(FileInputStream r52, byte[] r6, String r7) {
        if (Arrays.equals(r6, f7013e) == false) goto L19;
        int r62 = (int) m(r52, 1);
        long r12 = m(r52, 4);
        byte[] r02 = h(r52, (int) m(r52, 4), (int) r12);
        if (r52.read() > 0) goto L17;
        ByteArrayInputStream r53 = new ByteArrayInputStream(r02);
        b[] r63 = n(r53, r7, r62);     // Catch: Throwable -> L10
        r53.close();
        return r63;
    L10:
        th = move-exception;
        r53.close();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    L17:
        throw new IllegalStateException("Content found after the end of file");
    L19:
        throw new IllegalStateException("Unsupported version");
    }

    public static long m(InputStream r6, int r7) {
        byte[] r62 = f(r6, r7);
        long r02 = 0;
        int r22 = 0;
    L3:
        if (r22 >= r7) goto L5;
        r02 = r02 + ((r62[r22] & 255) << (r22 * 8));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }

    public static b[] n(ByteArrayInputStream r19, String r20, int r21) {
        if (r19.available() == 0) goto L5;
        b[] r22 = new b[r21];
        int r42 = 0;
    L8:
        if (r42 >= r21) goto L10;
        int r6 = (int) m(r19, 2);
        int r14 = (int) m(r19, 2);
        long r7 = m(r19, 4);
        r22[r42] = new b(r20, new String(f(r19, r6), StandardCharsets.UTF_8), m(r19, 4), r14, (int) r7, (int) m(r19, 4), new int[r14], new TreeMap());
        r42 = r42 + 1;
        goto L8
    L10:
        int r43 = 0;
    L11:
        if (r43 >= r21) goto L48;
        b r62 = r22[r43];
        int r72 = r19.available() - r62.f7006f;
        int r8 = 0;
    L13:
        int r9 = r19.available();
        TreeMap r10 = r62.f7008i;
        if (r9 <= r72) goto L29;
        r8 = r8 + ((int) m(r19, 2));
        r10.put(Integer.valueOf(r8), 1);
        int r92 = (int) m(r19, 2);
    L16:
        if (r92 <= 0) goto L13;
        m(r19, 2);
        int r102 = (int) m(r19, 1);
        if (r102 == 6) goto L27;
        if (r102 == 7) goto L27;
    L22:
        if (r102 <= 0) goto L27;
        m(r19, 1);
        int r13 = (int) m(r19, 1);
    L24:
        if (r13 <= 0) goto L26;
        m(r19, 2);
        r13 = r13 - 1;
        goto L24
    L26:
        r102 = r102 - 1;
    L27:
        r92 = r92 - 1;
        goto L16
    L29:
        if (r19.available() != r72) goto L47;
        r62.f7007h = g(r19, r62.f7005e);
        int r63 = r62.g;
        BitSet r73 = BitSet.valueOf(f(r19, (((r63 * 2) + 7) & (-8)) / 8));
        int r82 = 0;
    L31:
        if (r82 >= r63) goto L45;
        if (r73.get(r82) == false) goto L35;
        int r93 = 2;
    L37:
        if (r73.get(r82 + r63) == false) goto L39;
        r93 = r93 | 4;
    L39:
        if (r93 == 0) goto L44;
        Integer r11 = (Integer) r10.get(Integer.valueOf(r82));
        if (r11 != null) goto L43;
        r11 = 0;
    L43:
        r10.put(Integer.valueOf(r82), Integer.valueOf(r93 | r11.intValue()));
    L44:
        r82 = r82 + 1;
        goto L31
    L35:
        r93 = 0;
        goto L37
    L45:
        r43 = r43 + 1;
        goto L11
    L47:
        throw new IllegalStateException("Read too much data during profile line parse");
    L48:
        return r22;
    L5:
        return new b[0];
    }

    public static boolean o(ByteArrayOutputStream r18, byte[] r19, b[] r20) {
        byte[] r32 = f7012d;
        int r6 = 0;
        if (Arrays.equals(r19, r32) == false) goto L117;
        ArrayList r12 = new ArrayList(3);
        ArrayList r8 = new ArrayList(3);
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();
        v(r9, r20.length);     // Catch: Throwable -> L10
        int r10 = 2;
        int r11 = 0;
        int r122 = 2;
    L7:
        if (r11 >= r20.length) goto L12;
        b r13 = r20[r11];     // Catch: Throwable -> L10
        u(r9, r13.f7003c, 4);     // Catch: Throwable -> L10
        u(r9, r13.f7004d, 4);     // Catch: Throwable -> L10
        u(r9, r13.g, 4);     // Catch: Throwable -> L10
        String r132 = d(r13.f7001a, r13.f7002b, r32);     // Catch: Throwable -> L10
        Charset r14 = StandardCharsets.UTF_8;     // Catch: Throwable -> L10
        int r15 = r132.getBytes(r14).length;     // Catch: Throwable -> L10
        v(r9, r15);     // Catch: Throwable -> L10
        r122 = (r122 + 14) + r15;     // Catch: Throwable -> L10
        r9.write(r132.getBytes(r14));     // Catch: Throwable -> L10
        r11 = r11 + 1;     // Catch: Throwable -> L10
        goto L7
    L12:
        byte[] r33 = r9.toByteArray();     // Catch: Throwable -> L10
        if (r122 != r33.length) goto L111;
        k r112 = new k(1, r33, false);     // Catch: Throwable -> L10
        r9.close();
        r12.add(r112);
        ByteArrayOutputStream r34 = new ByteArrayOutputStream();
        int r92 = 0;
        int r113 = 0;
    L165:
    L24:
        th = move-exception;
        r34.close();     // Catch: Throwable -> L107
        throw th;
    L107:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L18:
        if (r92 >= r20.length) goto L26;
        b r123 = r20[r92];     // Catch: Throwable -> L24
        v(r34, r92);     // Catch: Throwable -> L24
        v(r34, r123.f7005e);     // Catch: Throwable -> L24
        r113 = (r113 + 4) + (r123.f7005e * 2);     // Catch: Throwable -> L24
        int[] r124 = r123.f7007h;     // Catch: Throwable -> L24
        int r152 = r124.length;     // Catch: Throwable -> L24
        int r16 = r6;
    L20:
        if (r6 >= r152) goto L22;
        int r17 = r124[r6];     // Catch: Throwable -> L24
        v(r34, r17 - r16);     // Catch: Throwable -> L24
        r6 = r6 + 1;     // Catch: Throwable -> L24
        r16 = r17;
        goto L20
    L22:
        r92 = r92 + 1;     // Catch: Throwable -> L24
        r6 = 0;
        goto L165
    L26:
        byte[] r52 = r34.toByteArray();     // Catch: Throwable -> L24
        if (r113 != r52.length) goto L104;
        k r62 = new k(3, r52, true);     // Catch: Throwable -> L24
        r34.close();
        r12.add(r62);
        ByteArrayOutputStream r35 = new ByteArrayOutputStream();
        int r42 = 0;
        int r53 = 0;
    L170:
    L42:
        th = move-exception;
        r35.close();     // Catch: Throwable -> L100
        throw th;
    L100:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L31:
        if (r42 >= r20.length) goto L60;
        b r63 = r20[r42];     // Catch: Throwable -> L42
        Iterator r93 = r63.f7008i.entrySet().iterator();     // Catch: Throwable -> L42
        int r114 = 0;
    L34:
        if (r93.hasNext() == false) goto L36;
        r114 = r114 | ((Integer) ((Map.Entry) r93.next()).getValue()).intValue();     // Catch: Throwable -> L42
        goto L34
    L36:
        ByteArrayOutputStream r94 = new ByteArrayOutputStream();     // Catch: Throwable -> L42
        r(r94, r114, r63);     // Catch: Throwable -> L52
        byte[] r125 = r94.toByteArray();     // Catch: Throwable -> L52
        r94.close();     // Catch: Throwable -> L42
        ByteArrayOutputStream r95 = new ByteArrayOutputStream();     // Catch: Throwable -> L42
        s(r95, r63);     // Catch: Throwable -> L44
        byte[] r64 = r95.toByteArray();     // Catch: Throwable -> L44
        r95.close();     // Catch: Throwable -> L42
        v(r35, r42);     // Catch: Throwable -> L42
        int r96 = (r125.length + r10) + r64.length;     // Catch: Throwable -> L42
        int r54 = r53 + 6;     // Catch: Throwable -> L42
        ArrayList r192 = r8;
        u(r35, r96, 4);     // Catch: Throwable -> L42
        v(r35, r114);     // Catch: Throwable -> L42
        r35.write(r125);     // Catch: Throwable -> L42
        r35.write(r64);     // Catch: Throwable -> L42
        r53 = r54 + r96;
        r42 = r42 + 1;
        r8 = r192;
        r10 = 2;
        goto L170
    L44:
        th = move-exception;
        r95.close();     // Catch: Throwable -> L48
    L186:
        throw th;     // Catch: Throwable -> L42
    L48:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L42
        throw th;     // Catch: Throwable -> L42
    L52:
        th = move-exception;
        r94.close();     // Catch: Throwable -> L56
    L187:
        throw th;     // Catch: Throwable -> L42
    L56:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L42
        throw th;     // Catch: Throwable -> L42
    L60:
        ArrayList r193 = r8;
        byte[] r22 = r35.toByteArray();     // Catch: Throwable -> L42
        if (r53 != r22.length) goto L97;
        k r43 = new k(4, r22, true);     // Catch: Throwable -> L42
        r35.close();
        r12.add(r43);
        long r23 = 4;
        long r24 = ((r23 + r23) + 4) + (r12.size() * 16);
        u(r18, r12.size(), 4);
        int r44 = 0;
    L65:
        if (r44 >= r12.size()) goto L90;
        k r55 = (k) r12.get(r44);
        int r65 = r55.f7028a;
        if (r65 != 1) goto L69;
        long r66 = 0;
    L84:
        u(r18, r66, 4);
        u(r18, r24, 4);
        byte[] r67 = r55.f7029b;
        if (r55.f7030c == false) goto L88;
        long r7 = r67.length;
        byte[] r56 = a(r67);
        ArrayList r97 = r193;
        r97.add(r56);
        u(r18, r56.length, 4);
        u(r18, r7, 4);
        int r57 = r56.length;
    L87:
        r24 = r24 + r57;
        r44 = r44 + 1;
        r193 = r97;
        goto L65
    L88:
        r97 = r193;
        r97.add(r67);
        u(r18, r67.length, 4);
        u(r18, 0, 4);
        r57 = r67.length;
        goto L87
    L69:
        if (r65 != 2) goto L71;
        r66 = 1;
        goto L84
    L71:
        if (r65 != 3) goto L73;
        r66 = 2;
        goto L84
    L73:
        if (r65 != 4) goto L75;
        r66 = 3;
        goto L84
    L75:
        if (r65 != 5) goto L79;
        r66 = 4;
        goto L84
    L79:
        throw null;
    L90:
        ArrayList r98 = r193;
        int r68 = 0;
    L92:
        if (r68 >= r98.size()) goto L94;
        r18.write((byte[]) r98.get(r68));
        r68 = r68 + 1;
        goto L92
    L94:
        return true;
    L97:
        throw new IllegalStateException("Expected size " + r53 + ", does not match actual size " + r22.length);     // Catch: Throwable -> L42
    L104:
        throw new IllegalStateException("Expected size " + r113 + ", does not match actual size " + r52.length);     // Catch: Throwable -> L24
    L111:
        throw new IllegalStateException("Expected size " + r122 + ", does not match actual size " + r33.length);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L114
        throw th;
    L114:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L117:
        byte[] r36 = f7013e;
        if (Arrays.equals(r19, r36) == false) goto L121;
        byte[] r110 = b(r20, r36);
        u(r18, r20.length, 1);
        u(r18, r110.length, 4);
        byte[] r111 = a(r110);
        u(r18, r111.length, 4);
        r18.write(r111);
        return true;
    L121:
        byte[] r45 = g;
        if (Arrays.equals(r19, r45) == false) goto L135;
        u(r18, r20.length, 1);
        int r115 = r20.length;
        int r37 = 0;
    L124:
        if (r37 >= r115) goto L133;
        b r58 = r20[r37];
        int r69 = r58.f7008i.size() * 4;
        String r72 = d(r58.f7001a, r58.f7002b, r45);
        Charset r82 = StandardCharsets.UTF_8;
        v(r18, r72.getBytes(r82).length);
        v(r18, r58.f7007h.length);
        u(r18, r69, 4);
        u(r18, r58.f7003c, 4);
        r18.write(r72.getBytes(r82));
        Iterator r610 = r58.f7008i.keySet().iterator();
    L127:
        if (r610.hasNext() == false) goto L129;
        v(r18, ((Integer) r610.next()).intValue());
        v(r18, 0);
        goto L127
    L129:
        int[] r59 = r58.f7007h;
        int r611 = r59.length;
        int r73 = 0;
    L130:
        if (r73 >= r611) goto L132;
        v(r18, r59[r73]);
        r73 = r73 + 1;
        goto L130
    L132:
        r37 = r37 + 1;
        goto L124
    L133:
        return true;
    L135:
        byte[] r46 = f7014f;
        if (Arrays.equals(r19, r46) == false) goto L139;
        byte[] r116 = b(r20, r46);
        u(r18, r20.length, 1);
        u(r18, r116.length, 4);
        byte[] r117 = a(r116);
        u(r18, r117.length, 4);
        r18.write(r117);
        return true;
    L139:
        byte[] r38 = f7015h;
        if (Arrays.equals(r19, r38) == false) goto L153;
        v(r18, r20.length);
        int r118 = r20.length;
        int r74 = 0;
    L142:
        if (r74 >= r118) goto L151;
        b r47 = r20[r74];
        String r510 = d(r47.f7001a, r47.f7002b, r38);
        Charset r612 = StandardCharsets.UTF_8;
        v(r18, r510.getBytes(r612).length);
        TreeMap r83 = r47.f7008i;
        v(r18, r83.size());
        v(r18, r47.f7007h.length);
        u(r18, r47.f7003c, 4);
        r18.write(r510.getBytes(r612));
        Iterator r511 = r83.keySet().iterator();
    L145:
        if (r511.hasNext() == false) goto L147;
        v(r18, ((Integer) r511.next()).intValue());
        goto L145
    L147:
        int[] r48 = r47.f7007h;
        int r512 = r48.length;
        int r613 = 0;
    L148:
        if (r613 >= r512) goto L150;
        v(r18, r48[r613]);
        r613 = r613 + 1;
        goto L148
    L150:
        r74 = r74 + 1;
        goto L142
    L151:
        return true;
    L153:
        return false;
    }

    public static void p(ByteArrayOutputStream r8, b r9) {
        s(r8, r9);
        int[] r02 = r9.f7007h;
        int r12 = r02.length;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r12) goto L5;
        int r42 = r02[r22];
        v(r8, r42 - r32);
        r22 = r22 + 1;
        r32 = r42;
        goto L3
    L5:
        int r03 = r9.g;
        byte[] r13 = new byte[(((r03 * 2) + 7) & (-8)) / 8];
        Iterator r92 = r9.f7008i.entrySet().iterator();
    L7:
        if (r92.hasNext() == false) goto L14;
        Map.Entry r23 = (Map.Entry) r92.next();
        int r33 = ((Integer) r23.getKey()).intValue();
        int r24 = ((Integer) r23.getValue()).intValue();
        if ((r24 & 2) == 0) goto L12;
        int r43 = r33 / 8;
        r13[r43] = (byte) (r13[r43] | (1 << (r33 % 8)));
    L12:
        if ((r24 & 4) == 0) goto L7;
        int r34 = r33 + r03;
        int r25 = r34 / 8;
        r13[r25] = (byte) ((1 << (r34 % 8)) | r13[r25]);
        goto L7
    L14:
        r8.write(r13);
    }

    public static void q(ByteArrayOutputStream r42, b r52, String r6) {
        Charset r02 = StandardCharsets.UTF_8;
        v(r42, r6.getBytes(r02).length);
        v(r42, r52.f7005e);
        u(r42, r52.f7006f, 4);
        u(r42, r52.f7003c, 4);
        u(r42, r52.g, 4);
        r42.write(r6.getBytes(r02));
    }

    public static void r(ByteArrayOutputStream r10, int r11, b r12) {
        int r02 = Integer.bitCount(r11 & (-2));
        int r13 = r12.g;
        byte[] r03 = new byte[(((r02 * r13) + 7) & (-8)) / 8];
        Iterator r122 = r12.f7008i.entrySet().iterator();
    L4:
        if (r122.hasNext() == false) goto L17;
        Map.Entry r22 = (Map.Entry) r122.next();
        int r32 = ((Integer) r22.getKey()).intValue();
        int r23 = ((Integer) r22.getValue()).intValue();
        int r52 = 0;
        int r6 = 1;
    L7:
        if (r6 > 4) goto L4;
        if (r6 == 1) goto L9;
        if ((r6 & r11) == 0) goto L9;
        if ((r6 & r23) != r6) goto L16;
        int r7 = (r52 * r13) + r32;
        int r8 = r7 / 8;
        r03[r8] = (byte) ((1 << (r7 % 8)) | r03[r8]);
    L16:
        r52 = r52 + 1;
    L9:
        r6 = r6 << 1;
        goto L7
    L17:
        r10.write(r03);
    }

    public static void s(ByteArrayOutputStream r42, b r52) {
        Iterator r53 = r52.f7008i.entrySet().iterator();
        int r12 = 0;
    L4:
        if (r53.hasNext() == false) goto L9;
        Map.Entry r22 = (Map.Entry) r53.next();
        int r32 = ((Integer) r22.getKey()).intValue();
        if ((((Integer) r22.getValue()).intValue() & 1) == 0) goto L4;
        v(r42, r32 - r12);
        v(r42, 0);
        r12 = r32;
        goto L4
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [U1.d] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public static void t(Context r18, Executor r19, d r20, boolean r21) {
        ?? r8 = r20;
        Context r02 = r18.getApplicationContext();
        String r22 = r02.getPackageName();
        ApplicationInfo r32 = r02.getApplicationInfo();
        AssetManager r9 = r02.getAssets();
        String r6 = new File(r32.sourceDir).getName();
        PackageInfo r12 = r18.getPackageManager().getPackageInfo(r22, 0);     // Catch: PackageManager.NameNotFoundException -> L266
        File r13 = r18.getFilesDir();
        if (r21 == true) goto L29;
        File r03 = new File(r13, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (r03.exists() == true) goto L289;
    L8:
        boolean r04 = false;
    L26:
        if (r04 == false) goto L29;
        Log.d("ProfileInstaller", "Skipping profile installation for " + r18.getPackageName());
        j.c(r18, false);
        return;
    L289:
        DataInputStream r42 = new DataInputStream(new FileInputStream(r03));     // Catch: IOException -> L269
        long r16 = r42.readLong();     // Catch: Throwable -> L18
        r42.close();     // Catch: IOException -> L269
        if (r16 != r12.lastUpdateTime) goto L15;
        r04 = true;
    L16:
        if (r04 == false) goto L26;
        r8.c(2, null);
        goto L26
    L15:
        r04 = false;
        goto L16
    L18:
        th = move-exception;
        r42.close();     // Catch: Throwable -> L22
        goto L8
    L322:
        throw th;     // Catch: IOException -> L269
    L22:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L269
        throw th;     // Catch: IOException -> L269
    L29:
        Log.d("ProfileInstaller", "Installing profile for " + r18.getPackageName());
        File r05 = new File(new File("/data/misc/profiles/cur/0", r22), "primary.prof");
        a r7 = new a(r9, r19, r20, r6, r05);
        byte[] r23 = r7.f6996c;
        if (r23 != null) goto L34;
        r7.b(3, Integer.valueOf(Build.VERSION.SDK_INT));
    L32:
        boolean r82 = true;
    L259:
        boolean r06 = false;
    L260:
        if (r06 == false) goto L263;
        if (r21 == false) goto L263;
        boolean r11 = r82;
    L264:
        j.c(r18, r11);
        return;
    L263:
        r11 = false;
        goto L264
    L34:
        if (r05.exists() == true) goto L36;
    L42:
        r82 = true;
        r7.b(4, null);
        goto L259
    L39:
        if (r05.createNewFile() == true) goto L43;
        r7.b(4, null);     // Catch: IOException -> L42
    L43:
        r7.f6999f = true;
        byte[] r33 = f7010b;
        FileInputStream r62 = r7.a(r9, "dexopt/baseline.prof");     // Catch: IOException -> L46 FileNotFoundException -> L48
    L279:
        if (r62 != null) goto L314;
    L90:
        b[] r07 = r7.g;
        if (r07 == null) goto L134;
        int r52 = Build.VERSION.SDK_INT;
        if (r52 < 24) goto L134;
        if (r52 >= 31) goto L320;
        if (r52 == 24) goto L320;
        if (r52 != 25) goto L134;
    L320:
        FileInputStream r53 = r7.a(r9, "dexopt/baseline.profm");     // Catch: IllegalStateException -> L109 IOException -> L111 FileNotFoundException -> L113
        if (r53 != null) goto L274;
        if (r53 == null) goto L131;
        r53.close();     // Catch: IllegalStateException -> L109 IOException -> L111 FileNotFoundException -> L113
    L131:
        a r72 = null;
    L132:
        if (r72 == null) goto L134;
    L135:
        d r24 = r72.f6995b;
        b[] r08 = r72.g;
        if (r08 == null) goto L168;
        byte[] r54 = r72.f6996c;
        if (r54 == null) goto L168;
        if (r72.f6999f == false) goto L167;
        ByteArrayOutputStream r63 = new ByteArrayOutputStream();     // Catch: IllegalStateException -> L148 IOException -> L150
        r63.write(r33);     // Catch: Throwable -> L152
        r63.write(r54);     // Catch: Throwable -> L152
        if (o(r63, r54, r08) == true) goto L154;
        r24.c(5, null);     // Catch: Throwable -> L152
        r72.g = null;     // Catch: Throwable -> L152
        r63.close();     // Catch: IllegalStateException -> L148 IOException -> L150
        goto L168
    L154:
        r72.f7000h = r63.toByteArray();     // Catch: Throwable -> L152
        r63.close();     // Catch: IllegalStateException -> L148 IOException -> L150
    L165:
        r72.g = null;
    L152:
        th = move-exception;
        r63.close();     // Catch: Throwable -> L159
        throw th;     // Catch: IllegalStateException -> L148 IOException -> L150
    L159:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IllegalStateException -> L148 IOException -> L150
        throw th;     // Catch: IllegalStateException -> L148 IOException -> L150
    L150:
        e = move-exception;
        r24.c(7, e);
    L148:
        e = move-exception;
        r24.c(8, e);
        goto L165
    L167:
        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
    L168:
        byte[] r09 = r72.f7000h;
        if (r09 != null) goto L288;
        r06 = false;
        r82 = true;
    L252:
        if (r06 == false) goto L260;
        e(r12, r13);
        goto L260
    L288:
        if (r72.f6999f == false) goto L257;
        ByteArrayInputStream r25 = new ByteArrayInputStream(r09);     // Catch: Throwable -> L192 IOException -> L243 FileNotFoundException -> L245
        FileOutputStream r34 = new FileOutputStream(r72.f6997d);     // Catch: Throwable -> L235
        FileChannel r43 = r34.getChannel();     // Catch: Throwable -> L227
        FileLock r55 = r43.tryLock();     // Catch: Throwable -> L218
        if (r55 == null) goto L210;
    L207:
        th = th;
    L205:
        Throwable r64 = th;
        if (r55 == null) goto L326;
        r55.close();     // Catch: Throwable -> L214
    L327:
        throw r64;     // Catch: Throwable -> L202
    L214:
        th = move-exception;
        r64.addSuppressed(th);     // Catch: Throwable -> L202
        throw r64;     // Catch: Throwable -> L202
    L326:
        throw r64;     // Catch: Throwable -> L202
    L179:
        if (r55.isValid() == false) goto L210;
        byte[] r010 = new byte[512];     // Catch: Throwable -> L207
    L181:
        int r65 = r25.read(r010);     // Catch: Throwable -> L207
        if (r65 <= 0) goto L185;
        r34.write(r010, 0, r65);     // Catch: Throwable -> L207
        goto L181
    L185:
        r82 = true;
        r72.b(1, null);     // Catch: Throwable -> L204
        r55.close();     // Catch: Throwable -> L202
        r43.close();     // Catch: Throwable -> L200
        r34.close();     // Catch: Throwable -> L198
        r25.close();     // Catch: Throwable -> L192 IOException -> L194 FileNotFoundException -> L196
        r72.f7000h = null;
        r72.g = null;
        r06 = true;
    L210:
        throw new IOException("Unable to acquire a lock on the underlying file channel.");     // Catch: Throwable -> L204
    L202:
        th = th;
    L203:
        Throwable r56 = th;
        if (r43 == null) goto L328;
        r43.close();     // Catch: Throwable -> L223
    L329:
        throw r56;     // Catch: Throwable -> L200
    L223:
        th = move-exception;
        r56.addSuppressed(th);     // Catch: Throwable -> L200
        throw r56;     // Catch: Throwable -> L200
    L328:
        throw r56;     // Catch: Throwable -> L200
    L204:
        th = th;
    L218:
        th = th;
    L227:
        th = th;
    L201:
        Throwable r44 = th;
        r34.close();     // Catch: Throwable -> L231
    L330:
        throw r44;     // Catch: Throwable -> L198
    L231:
        th = move-exception;
        r44.addSuppressed(th);     // Catch: Throwable -> L198
        throw r44;     // Catch: Throwable -> L198
    L200:
        th = th;
    L198:
        th = th;
    L199:
        Throwable r35 = th;
        r25.close();     // Catch: Throwable -> L239
        throw r35;     // Catch: Throwable -> L192 IOException -> L194 FileNotFoundException -> L196
    L239:
        th = move-exception;
        r35.addSuppressed(th);     // Catch: Throwable -> L192 IOException -> L194 FileNotFoundException -> L196
        throw r35;     // Catch: Throwable -> L192 IOException -> L194 FileNotFoundException -> L196
    L235:
        th = th;
        goto L199
    L245:
        e = e;
        r8 = 1;
    L249:
        r72.b(6, e);     // Catch: Throwable -> L192
        boolean r83 = r8;
    L248:
        r72.f7000h = null;
        r72.g = null;
        r06 = false;
        r82 = r83;
    L243:
        e = e;
        r8 = 1;
    L247:
        r72.b(7, e);     // Catch: Throwable -> L192
        r83 = r8;
    L196:
        e = e;
    L194:
        e = e;
        goto L247
    L257:
        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
    L192:
        th = move-exception;
        r72.f7000h = null;
        r72.g = null;
        throw th;
    L274:
    L115:
        th = move-exception;
        r53.close();     // Catch: Throwable -> L121
        throw th;     // Catch: IllegalStateException -> L109 IOException -> L111 FileNotFoundException -> L113
    L121:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IllegalStateException -> L109 IOException -> L111 FileNotFoundException -> L113
        throw th;     // Catch: IllegalStateException -> L109 IOException -> L111 FileNotFoundException -> L113
    L105:
        if (Arrays.equals(f7011c, f(r53, 4)) == false) goto L118;
        r7.g = i(r53, f(r53, 4), r23, r07);     // Catch: Throwable -> L115
        r53.close();     // Catch: IllegalStateException -> L109 IOException -> L111 FileNotFoundException -> L113
        r72 = r7;
        goto L132
    L118:
        throw new IllegalStateException("Invalid magic");     // Catch: Throwable -> L115
    L113:
        e = move-exception;
        r8.c(9, e);
    L111:
        e = move-exception;
        r8.c(7, e);
    L109:
        e = move-exception;
        r7.g = null;
        r8.c(8, e);
    L134:
        r72 = r7;
        goto L135
    L314:
    L66:
        e = move-exception;
        int r15 = 7;
        r8.c(7, e);     // Catch: Throwable -> L62
        r62.close();     // Catch: IOException -> L81
    L83:
        b[] r57 = null;
    L84:
        r7.g = r57;
    L81:
        e = move-exception;
        IOException r58 = e;
    L75:
        r8.c(r15, r58);
    L64:
        e = move-exception;
        r8.c(8, e);     // Catch: Throwable -> L76
        r62.close();     // Catch: IOException -> L73
    L73:
        e = move-exception;
        r58 = e;
        r15 = 7;
    L76:
        th = th;
    L60:
        Throwable r14 = th;
        r62.close();     // Catch: IOException -> L87
        throw r14;
    L87:
        e = move-exception;
        r8.c(7, e);
        throw r14;
    L54:
        if (Arrays.equals(r33, f(r62, 4)) == false) goto L69;
        r57 = l(r62, f(r62, 4), r7.f6998e);     // Catch: Throwable -> L62 IllegalStateException -> L64 IOException -> L66
        r62.close();     // Catch: IOException -> L58
    L58:
        e = move-exception;
        r8.c(7, e);
        goto L84
    L69:
        throw new IllegalStateException("Invalid magic");     // Catch: Throwable -> L62 IllegalStateException -> L64 IOException -> L66
    L62:
        th = th;
        goto L60
    L48:
        e = move-exception;
        r8.c(6, e);
    L50:
        r62 = null;
    L46:
        e = move-exception;
        r8.c(7, e);
        goto L50
    L36:
        if (r05.canWrite() == true) goto L43;
        r7.b(4, null);
    L266:
        e = move-exception;
        r8.c(7, e);
        j.c(r18, false);
    }

    public static void u(ByteArrayOutputStream r6, long r7, int r9) {
        byte[] r02 = new byte[r9];
        int r12 = 0;
    L3:
        if (r12 >= r9) goto L5;
        r02[r12] = (byte) ((r7 >> (r12 * 8)) & 255);
        r12 = r12 + 1;
        goto L3
    L5:
        r6.write(r02);
    }

    public static void v(ByteArrayOutputStream r22, int r32) {
        u(r22, r32, 2);
    }
}
