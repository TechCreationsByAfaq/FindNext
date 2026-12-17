package Y5;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import p5.AbstractC1546l;
import p5.C1542h;

/* renamed from: Y5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0551b {

    /* renamed from: a, reason: collision with root package name */
    public static final f f7534a = null;

    static {
        f7534a = new f();
    }

    public static final boolean a(byte[] r42, int r52, byte[] r6, int r7, int r8) {
        kotlin.jvm.internal.l.g(r42, "a");
        kotlin.jvm.internal.l.g(r6, "b");
        int r12 = 0;
    L3:
        if (r12 >= r8) goto L8;
        if (r42[r12 + r52] != r6[r12 + r7]) goto L6;
        r12 = r12 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public static e b() {
        e r02 = e.f7544l;
        kotlin.jvm.internal.l.d(r02);
        e r03 = r02.f7546f;
        if (r03 != null) goto L10;
        long r22 = System.nanoTime();
        e.f7542i.await(e.j, TimeUnit.MILLISECONDS);
        e r04 = e.f7544l;
        kotlin.jvm.internal.l.d(r04);
        if (r04.f7546f == null) goto L7;
        return null;
    L7:
        if ((System.nanoTime() - r22) >= e.f7543k) goto L9;
        return null;
    L9:
        return e.f7544l;
    L10:
        long r23 = System.nanoTime();
        long r42 = r03.g - r23;
        if (r42 <= 0) goto L14;
        e.f7542i.await(r42, TimeUnit.NANOSECONDS);
        return null;
    L14:
        e r24 = e.f7544l;
        kotlin.jvm.internal.l.d(r24);
        r24.f7546f = r03.f7546f;
        r03.f7546f = null;
        return r03;
    }

    public static final s c(x r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return new s(r12);
    }

    public static void d(long r19, g r21, int r22, ArrayList r23, int r24, int r25, ArrayList r26) {
        int r12 = r22;
        if (r24 >= r25) goto L65;
        int r42 = r24;
    L5:
        if (r42 >= r25) goto L11;
        if (((j) r23.get(r42)).c() < r12) goto L10;
        r42 = r42 + 1;
        goto L5
    L10:
        throw new IllegalArgumentException("Failed requirement.");
    L11:
        j r32 = (j) r23.get(r24);
        j r43 = (j) r23.get(r25 - 1);
        int r13 = -1;
        if (r12 != r32.c()) goto L14;
        int r33 = ((Number) r26.get(r24)).intValue();
        int r27 = r24 + 1;
        j r52 = (j) r23.get(r27);
        int r6 = r27;
        int r28 = r33;
        r32 = r52;
    L16:
        if (r32.f(r12) == r43.f(r12)) goto L47;
        int r34 = r6 + 1;
        int r44 = 1;
    L18:
        if (r34 >= r25) goto L23;
        if (((j) r23.get(r34 - 1)).f(r12) == ((j) r23.get(r34)).f(r12)) goto L22;
        r44 = r44 + 1;
    L22:
        r34 = r34 + 1;
        goto L18
    L23:
        long r7 = 4;
        long r14 = (((r21.f7555b / r7) + r19) + 2) + (r44 * 2);
        r21.J(r44);
        r21.J(r28);
        int r29 = r6;
    L24:
        if (r29 >= r25) goto L31;
        int r35 = ((j) r23.get(r29)).f(r12);
        if (r29 != r6) goto L28;
    L29:
        r21.J(r35 & 255);
    L30:
        r29 = r29 + 1;
        goto L24
    L28:
        if (r35 == ((j) r23.get(r29 - 1)).f(r12)) goto L30;
    L31:
        g r9 = new g();
        int r72 = r6;
    L32:
        if (r72 >= r25) goto L46;
        byte r210 = ((j) r23.get(r72)).f(r12);
        int r36 = r72 + 1;
        int r45 = r36;
    L34:
        if (r45 >= r25) goto L39;
        if (r210 != ((j) r23.get(r45)).f(r12)) goto L37;
        r45 = r45 + 1;
        goto L34
    L37:
        int r8 = r45;
    L40:
        if (r36 == r8) goto L42;
    L44:
        r21.J(((int) ((r9.f7555b / r7) + r14)) * r13);
        int r18 = r8;
        g r132 = r9;
        d(r14, r9, r12 + 1, r23, r72, r8, r26);
    L45:
        r9 = r132;
        r72 = r18;
        r13 = -1;
        goto L32
    L42:
        if ((r12 + 1) != ((j) r23.get(r72)).c()) goto L44;
        r21.J(((Number) r26.get(r72)).intValue());
        r18 = r8;
        r132 = r9;
        goto L45
    L39:
        r8 = r25;
        goto L40
    L46:
        r21.j(r9);
        return;
    L47:
        int r53 = Math.min(r32.c(), r43.c());
        int r73 = 0;
        int r133 = r12;
    L48:
        if (r133 >= r53) goto L52;
        if (r32.f(r133) != r43.f(r133)) goto L52;
        r73 = r73 + 1;
        r133 = r133 + 1;
    L52:
        long r134 = 4;
        long r46 = ((((r21.f7555b / r134) + r19) + 2) + r73) + 1;
        r21.J(-r73);
        r21.J(r28);
        int r74 = r73 + r12;
    L53:
        if (r12 >= r74) goto L56;
        r21.J(r32.f(r12) & 255);
        r12 = r12 + 1;
        goto L53
    L56:
        if ((r6 + 1) == r25) goto L58;
        g r92 = new g();
        r21.J(((int) ((r92.f7555b / r134) + r46)) * (-1));
        d(r46, r92, r74, r23, r6, r25, r26);
        r21.j(r92);
        return;
    L58:
        if (r74 != ((j) r23.get(r6)).c()) goto L61;
        r21.J(((Number) r26.get(r6)).intValue());
        return;
    L61:
        throw new IllegalStateException("Check failed.");
    L14:
        r6 = r24;
        r28 = -1;
        goto L16
    L65:
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final void e(long r42, long r6, long r8) {
        if ((r6 | r8) < 0) goto L10;
        if (r6 > r42) goto L10;
        if ((r42 - r6) < r8) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException("size=" + r42 + " offset=" + r6 + " byteCount=" + r8);
    }

    public static final boolean f(AssertionError r22) {
        Logger r02 = q.f7575a;
        if (r22.getCause() == null) goto L11;
        String r23 = r22.getMessage();
        if (r23 == null) goto L7;
        boolean r24 = K5.f.l0(r23, "getsockname failed", false);
    L8:
        if (r24 == false) goto L12;
        return true;
    L12:
        return false;
    L7:
        r24 = false;
        goto L8
    L11:
        return false;
    }

    public static r g(j... r11) {
        int r22 = 0;
        if (r11.length == 0) goto L5;
        ArrayList r7 = new ArrayList(new C1542h(r11, false));
        if (r7.size() <= 1) goto L9;
        Collections.sort(r7);
    L9:
        ArrayList r02 = new ArrayList(r11.length);
        int r32 = r11.length;
        int r42 = 0;
    L10:
        if (r42 >= r32) goto L12;
        j r52 = r11[r42];
        r02.add(-1);
        r42 = r42 + 1;
        goto L10
    L12:
        Integer[] r03 = (Integer[]) r02.toArray(new Integer[0]);
        ArrayList r10 = AbstractC1546l.f0(Arrays.copyOf(r03, r03.length));
        int r04 = r11.length;
        int r12 = 0;
        int r33 = 0;
    L13:
        if (r12 >= r04) goto L16;
        r10.set(AbstractC1546l.c0(r7, r11[r12]), Integer.valueOf(r33));
        r12 = r12 + 1;
        r33 = r33 + 1;
        goto L13
    L16:
        if (((j) r7.get(0)).c() <= 0) goto L41;
        int r05 = 0;
    L19:
        if (r05 >= r7.size()) goto L34;
        j r13 = (j) r7.get(r05);
        int r34 = r05 + 1;
        int r43 = r34;
    L22:
        if (r43 >= r7.size()) goto L33;
        j r53 = (j) r7.get(r43);
        r53.getClass();
        kotlin.jvm.internal.l.g(r13, "prefix");
        if (r53.h(r13.c(), r13) == false) goto L33;
        if (r53.c() == r13.c()) goto L32;
        if (((Number) r10.get(r43)).intValue() > ((Number) r10.get(r05)).intValue()) goto L29;
        r43 = r43 + 1;
        goto L22
    L29:
        r7.remove(r43);
        r10.remove(r43);
        goto L22
    L32:
        throw new IllegalArgumentException(("duplicate option: " + r53).toString());
    L33:
        r05 = r34;
        goto L19
    L34:
        g r06 = new g();
        d(0, r06, 0, r7, 0, r7.size(), r10);
        int[] r14 = new int[(int) (r06.f7555b / 4)];
    L36:
        if (r06.m() == true) goto L38;
        r14[r22] = r06.w();
        r22 = r22 + 1;
        goto L36
    L38:
        Object[] r112 = Arrays.copyOf(r11, r11.length);
        kotlin.jvm.internal.l.f(r112, "copyOf(this, size)");
        return new r((j[]) r112, r14);
    L41:
        throw new IllegalArgumentException("the empty byte string is not a supported option");
    L5:
        return new r(new j[0], new int[]{0, -1});
    }

    public static final c h(Socket r32) {
        Logger r02 = q.f7575a;
        y r03 = new y(r32);
        OutputStream r33 = r32.getOutputStream();
        kotlin.jvm.internal.l.f(r33, "getOutputStream()");
        c r12 = new c(1, r33, r03);
        return new c(0, r03, r12);
    }

    public static final d i(Socket r32) {
        Logger r02 = q.f7575a;
        y r03 = new y(r32);
        InputStream r33 = r32.getInputStream();
        kotlin.jvm.internal.l.f(r33, "getInputStream()");
        d r12 = new d(1, r33, r03);
        return new d(0, r03, r12);
    }
}
