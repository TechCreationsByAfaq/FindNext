package okhttp3.internal.http2;

import A.AbstractC0028w;
import H5.e;
import Y5.B;
import Y5.g;
import Y5.j;
import Y5.t;
import Y5.z;
import com.google.android.gms.common.api.f;
import d4.AbstractC0984a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http2.Hpack;
import okhttp3.internal.http2.Http2Connection;
import p5.AbstractC1544j;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class Http2Reader implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public static final Companion f14661d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f14662e = null;

    /* renamed from: a, reason: collision with root package name */
    public final t f14663a;

    /* renamed from: b, reason: collision with root package name */
    public final ContinuationSource f14664b;

    /* renamed from: c, reason: collision with root package name */
    public final Hpack.Reader f14665c;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        public static int a(int r22, int r32, int r42) {
            if ((r32 & 8) == 0) goto L5;
            r22 = r22 - 1;
        L5:
            if (r42 > r22) goto L9;
            return r22 - r42;
        L9:
            throw new IOException(AbstractC0028w.n("PROTOCOL_ERROR padding ", r42, r22, " > remaining length "));
        }

        private Companion() {
        }
    }

    public static final class ContinuationSource implements z {

        /* renamed from: a, reason: collision with root package name */
        public final t f14666a;

        /* renamed from: b, reason: collision with root package name */
        public int f14667b;

        /* renamed from: c, reason: collision with root package name */
        public int f14668c;

        /* renamed from: d, reason: collision with root package name */
        public int f14669d;

        /* renamed from: e, reason: collision with root package name */
        public int f14670e;

        /* renamed from: f, reason: collision with root package name */
        public int f14671f;

        public ContinuationSource(t r22) {
            l.g(r22, "source");
            this.f14666a = r22;
        }

        @Override // Y5.z
        public final B a() {
            return this.f14666a.f7580a.a();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // Y5.z
        public final long g(long r9, g r11) {
            l.g(r11, "sink");
        L3:
            int r02 = this.f14670e;
            t r32 = this.f14666a;
            if (r02 != 0) goto L19;
            r32.r(this.f14671f);
            this.f14671f = 0;
            if ((this.f14668c & 4) != 0) goto L7;
            int r03 = this.f14669d;
            int r12 = Util.s(r32);
            this.f14670e = r12;
            this.f14667b = r12;
            int r13 = r32.d() & 255;
            this.f14668c = r32.d() & 255;
            Http2Reader.f14661d.getClass();
            Logger r22 = Http2Reader.f14662e;
            if (r22.isLoggable(Level.FINE) == false) goto L11;
            Http2 r42 = Http2.f14586a;
            int r52 = this.f14669d;
            int r6 = this.f14667b;
            int r7 = this.f14668c;
            r42.getClass();
            r22.fine(Http2.a(true, r52, r6, r13, r7));
        L11:
            int r23 = r32.k() & f.API_PRIORITY_OTHER;
            this.f14669d = r23;
            if (r13 != 9) goto L18;
            if (r23 == r03) goto L3;
            throw new IOException("TYPE_CONTINUATION streamId changed");
        L18:
            throw new IOException(r13 + " != TYPE_CONTINUATION");
        L7:
            return -1;
        L19:
            long r92 = r32.g(Math.min(r9, r02), r11);
            if (r92 != (-1)) goto L22;
            return -1;
        L22:
            this.f14670e -= (int) r92;
            return r92;
        }
    }

    public interface Handler {
    }

    static {
        f14661d = new Companion(0);
        Logger r02 = Logger.getLogger(Http2.class.getName());
        l.f(r02, "getLogger(Http2::class.java.name)");
        f14662e = r02;
    }

    public Http2Reader(t r22) {
        l.g(r22, "source");
        this.f14663a = r22;
        ContinuationSource r02 = new ContinuationSource(r22);
        this.f14664b = r02;
        this.f14665c = new Hpack.Reader(r02);
    }

    public final boolean b(boolean r18, final Http2Connection.ReaderRunnable r19) {
        t r6 = this.f14663a;
        r6.q(9);     // Catch: EOFException -> L205
        int r7 = Util.s(r6);
        if (r7 > 16384) goto L204;
        int r9 = r6.d() & 255;
        byte r10 = r6.d();
        int r11 = r10 & 255;
        int r12 = r6.k();
        final int r14 = r12 & f.API_PRIORITY_OTHER;
        Level r15 = Level.FINE;
        Logger r8 = f14662e;
        if (r8.isLoggable(r15) == false) goto L10;
        Http2.f14586a.getClass();
        r8.fine(Http2.a(true, r14, r7, r9, r11));
    L10:
        if (r18 == false) goto L19;
        if (r9 == 4) goto L19;
        Http2.f14586a.getClass();
        String[] r22 = Http2.f14588c;
        if (r9 >= r22.length) goto L16;
        String r23 = r22[r9];
    L18:
        throw new IOException(l.k(r23, "Expected a SETTINGS frame but was "));
    L16:
        r23 = Util.i("0x%02x", new Object[]{Integer.valueOf(r9)});
    L19:
        Companion r152 = f14661d;
        switch(r9) {
            case 0: goto L186;
            case 1: goto L171;
            case 2: goto L164;
            case 3: goto L139;
            case 4: goto L89;
            case 5: goto L81;
            case 6: goto L70;
            case 7: goto L50;
            case 8: goto L23;
            default: goto L21;
        };
    L21:
        r6.r(r7);
        return true;
    L23:
        if (r7 != 4) goto L49;
        long r24 = r6.k() & 2147483647L;
        if (r24 == 0) goto L47;
        if (r14 != 0) goto L35;
        Http2Connection r42 = r19.f14652b;
        monitor-enter(r42);
        r42.f14593A += r24;
        r42.notifyAll();     // Catch: Throwable -> L32
        monitor-exit(r42);
        return true;
    L32:
        th = move-exception;
        throw th;
    L35:
        Http2Stream r52 = r19.f14652b.d(r14);
        if (r52 == null) goto L223;
        monitor-enter(r52);
        r52.f14677f += r24;
        if (r24 <= 0) goto L41;
        r52.notifyAll();     // Catch: Throwable -> L43
    L41:
        monitor-exit(r52);
        return true;
    L43:
        th = move-exception;
        throw th;
    L223:
        return true;
    L47:
        throw new IOException("windowSizeIncrement was 0");
    L49:
        throw new IOException(l.k(Integer.valueOf(r7), "TYPE_WINDOW_UPDATE length !=4: "));
    L50:
        if (r7 < 8) goto L69;
        if (r14 != 0) goto L67;
        int r25 = r6.k();
        int r43 = r6.k();
        int r72 = r7 - 8;
        ErrorCode.f14553b.getClass();
        ErrorCode[] r32 = ErrorCode.values();
        int r53 = r32.length;
        int r82 = 0;
    L53:
        if (r82 >= r53) goto L58;
        ErrorCode r92 = r32[r82];
        if (r92.f14561a == r43) goto L59;
        r82 = r82 + 1;
    L59:
        if (r92 == null) goto L65;
        j r33 = j.f7556d;
        if (r72 <= 0) goto L63;
        r33 = r6.e(r72);
    L63:
        r19.c(r25, r92, r33);
        return true;
    L65:
        throw new IOException(l.k(Integer.valueOf(r43), "TYPE_GOAWAY unexpected error code: "));
    L58:
        r92 = null;
        goto L59
    L67:
        throw new IOException("TYPE_GOAWAY streamId != 0");
    L69:
        throw new IOException(l.k(Integer.valueOf(r7), "TYPE_GOAWAY length < 8: "));
    L70:
        if (r7 != 8) goto L80;
        if (r14 != 0) goto L78;
        int r26 = r6.k();
        int r34 = r6.k();
        if ((r10 & 1) == 0) goto L75;
        boolean r44 = true;
    L76:
        r19.e(r26, r34, r44);
        return true;
    L75:
        r44 = false;
        goto L76
    L78:
        throw new IOException("TYPE_PING streamId != 0");
    L80:
        throw new IOException(l.k(Integer.valueOf(r7), "TYPE_PING length != 8: "));
    L81:
        if (r14 == 0) goto L88;
        if ((r10 & 8) == 0) goto L85;
        int r45 = r6.d() & 255;
    L86:
        int r27 = r6.k() & f.API_PRIORITY_OTHER;
        r152.getClass();
        r19.f(r27, c(Companion.a(r7 - 4, r11, r45), r45, r11, r14));
        return true;
    L85:
        r45 = 0;
        goto L86
    L88:
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    L89:
        if (r14 != 0) goto L138;
        if ((r10 & 1) == 0) goto L97;
        if (r7 != 0) goto L95;
        return true;
    L95:
        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
    L97:
        if ((r7 % 6) != 0) goto L136;
        final Settings r93 = new Settings();
        e r35 = AbstractC0984a.V(AbstractC0984a.X(0, r7), 6);
        int r73 = r35.f2831a;
        int r102 = r35.f2832b;
        int r36 = r35.f2833c;
        if (r36 <= 0) goto L101;
        if (r73 > r102) goto L101;
    L103:
        int r112 = r73 + r36;
        short r122 = r6.n();
        byte[] r13 = Util.f14379a;
        int r123 = r122 & 65535;
        int r132 = r6.k();
        if (r123 == 2) goto L124;
        if (r123 == 3) goto L122;
        if (r123 == 4) goto L118;
        if (r123 == 5) goto L111;
    L130:
        r93.c(r123, r132);
        if (r73 == r102) goto L134;
        r73 = r112;
    L134:
        Http2Connection r28 = r19.f14652b;
        TaskQueue r37 = r28.f14605m;
        final String r29 = l.k(" applyAndAckSettings", r28.f14600c);
        r37.c(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(r29, r19, r93), 0);
        return true;
    L111:
        if (r132 < 16384) goto L116;
        if (r132 <= 16777215) goto L130;
    L116:
        throw new IOException(l.k(Integer.valueOf(r132), "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
    L118:
        if (r132 < 0) goto L121;
        r123 = 7;
        goto L130
    L121:
        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
    L122:
        r123 = 4;
        goto L130
    L124:
        if (r132 == 0) goto L130;
        if (r132 == 1) goto L130;
        throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
    L101:
        if (r36 >= 0) goto L134;
        if (r102 > r73) goto L134;
    L136:
        throw new IOException(l.k(Integer.valueOf(r7), "TYPE_SETTINGS length % 6 != 0: "));
    L138:
        throw new IOException("TYPE_SETTINGS streamId != 0");
    L139:
        if (r7 != 4) goto L163;
        if (r14 == 0) goto L161;
        int r210 = r6.k();
        ErrorCode.f14553b.getClass();
        ErrorCode[] r38 = ErrorCode.values();
        int r62 = r38.length;
        int r74 = 0;
    L142:
        if (r74 >= r62) goto L147;
        ErrorCode r83 = r38[r74];
        if (r83.f14561a == r210) goto L145;
        r74 = r74 + 1;
        goto L142
    L145:
        final ErrorCode r39 = r83;
    L148:
        if (r39 == null) goto L159;
        final Http2Connection r02 = r19.f14652b;
        r02.getClass();
        if (r14 != 0) goto L152;
    L154:
        Http2Stream r03 = r02.f(r14);
        if (r03 == null) goto L236;
        r03.k(r39);
        return true;
    L236:
        return true;
    L152:
        if ((r12 & 1) != 0) goto L154;
        final String r211 = r02.f14600c + '[' + r14 + "] onReset";
        r02.f14606n.c(new Http2Connection$pushResetLater$$inlined$execute$default$1(r211, r02, r14, r39), 0);
        return true;
    L159:
        throw new IOException(l.k(Integer.valueOf(r210), "TYPE_RST_STREAM unexpected error code: "));
    L147:
        r39 = null;
        goto L148
    L161:
        throw new IOException("TYPE_RST_STREAM streamId == 0");
    L163:
        throw new IOException(AbstractC0028w.o("TYPE_RST_STREAM length: ", r7, " != 4"));
    L164:
        if (r7 != 5) goto L170;
        if (r14 == 0) goto L168;
        d(r19, r14);
        return true;
    L168:
        throw new IOException("TYPE_PRIORITY streamId == 0");
    L170:
        throw new IOException(AbstractC0028w.o("TYPE_PRIORITY length: ", r7, " != 5"));
    L171:
        if (r14 == 0) goto L185;
        if ((r10 & 1) == 0) goto L175;
        boolean r212 = true;
    L177:
        if ((8 & r10) == 0) goto L179;
        int r46 = r6.d() & 255;
    L181:
        if ((r10 & 32) == 0) goto L183;
        d(r19, r14);
        r7 = r7 - 5;
    L183:
        r152.getClass();
        r19.d(r14, c(Companion.a(r7, r11, r46), r46, r11, r14), r212);
        return true;
    L179:
        r46 = 0;
        goto L181
    L175:
        r212 = false;
        goto L177
    L185:
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    L186:
        if (r14 == 0) goto L202;
        if ((r10 & 1) == 0) goto L190;
        boolean r94 = true;
    L192:
        if ((r10 & 32) != 0) goto L200;
        if ((r10 & 8) == 0) goto L196;
        int r47 = r6.d() & 255;
    L197:
        r152.getClass();
        r19.b(r94, r14, r6, Companion.a(r7, r11, r47));
        r6.r(r47);
        return true;
    L196:
        r47 = 0;
        goto L197
    L200:
        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
    L190:
        r94 = false;
        goto L192
    L202:
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    L204:
        throw new IOException(l.k(Integer.valueOf(r7), "FRAME_SIZE_ERROR: "));
    L206:
        return false;
    }

    public final List c(int r7, int r8, int r9, int r10) {
        ContinuationSource r32 = this.f14664b;
        r32.f14670e = r7;
        r32.f14667b = r7;
        r32.f14671f = r8;
        r32.f14668c = r9;
        r32.f14669d = r10;
    L3:
        Hpack.Reader r72 = this.f14665c;
        t r82 = r72.f14575c;
        boolean r92 = r82.b();
        ArrayList r102 = r72.f14574b;
        if (r92 == true) goto L47;
        byte r83 = r82.d();
        byte[] r93 = Util.f14379a;
        int r94 = r83 & 255;
        if (r94 == 128) goto L46;
        if ((r83 & 128) == 128) goto L9;
        if (r94 == 64) goto L22;
        if ((r83 & 64) == 64) goto L25;
        if ((r83 & 32) == 32) goto L28;
        if (r94 == 16) goto L44;
        if (r94 == 0) goto L44;
        r102.add(new Header(r72.b(r72.e(r94, 15) - 1), r72.d()));
    L44:
        Hpack r84 = Hpack.f14570a;
        j r95 = r72.d();
        r84.getClass();
        Hpack.a(r95);
        r102.add(new Header(r95, r72.d()));
        goto L3
    L28:
        int r85 = r72.e(r94, 31);
        r72.f14573a = r85;
        if (r85 < 0) goto L38;
        if (r85 > 4096) goto L38;
        int r96 = r72.g;
        if (r85 >= r96) goto L3;
        if (r85 == 0) goto L35;
        r72.a(r96 - r85);
        goto L3
    L35:
        AbstractC1544j.e0(r72.f14576d);
        r72.f14577e = r72.f14576d.length - 1;
        r72.f14578f = 0;
        r72.g = 0;
    L38:
        throw new IOException(l.k(Integer.valueOf(r72.f14573a), "Invalid dynamic table size update "));
    L25:
        r72.c(new Header(r72.b(r72.e(r94, 63) - 1), r72.d()));
        goto L3
    L22:
        Hpack r86 = Hpack.f14570a;
        j r97 = r72.d();
        r86.getClass();
        Hpack.a(r97);
        r72.c(new Header(r97, r72.d()));
        goto L3
    L9:
        int r87 = r72.e(r94, 127);
        int r98 = r87 - 1;
        if (r98 < 0) goto L14;
        Hpack r33 = Hpack.f14570a;
        r33.getClass();
        Header[] r42 = Hpack.f14571b;
        if (r98 > (r42.length - 1)) goto L14;
        r33.getClass();
        r102.add(r42[r98]);
    L14:
        Hpack.f14570a.getClass();
        int r34 = (r72.f14577e + 1) + (r98 - Hpack.f14571b.length);
        if (r34 < 0) goto L20;
        Header[] r73 = r72.f14576d;
        if (r34 >= r73.length) goto L20;
        Header r74 = r73[r34];
        l.d(r74);
        r102.add(r74);
    L20:
        throw new IOException(l.k(Integer.valueOf(r87), "Header index too large "));
    L46:
        throw new IOException("index == 0");
    L47:
        List r75 = AbstractC1545k.J0(r102);
        r102.clear();
        return r75;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f14663a.close();
    }

    public final void d(Http2Connection.ReaderRunnable r12, int r22) {
        t r13 = this.f14663a;
        r13.k();
        r13.d();
        byte[] r14 = Util.f14379a;
    }
}
