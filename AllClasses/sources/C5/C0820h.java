package c5;

import e5.C1031c1;
import e5.C1078s1;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* renamed from: c5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0820h implements InterfaceC0821i, Y, h0, V {

    /* renamed from: b, reason: collision with root package name */
    public static final C0820h f9959b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f9960c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9961a;

    static {
        f9959b = new C0820h(0);
        f9960c = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
    }

    public /* synthetic */ C0820h(int r12) {
        this.f9961a = r12;
    }

    @Override // c5.V
    public String a(Object r12) {
        return (String) r12;
    }

    @Override // c5.InterfaceC0821i
    public OutputStream b(C1031c1 r22) {
        switch(this.f9961a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        return r22;
    L5:
        return new GZIPOutputStream(r22);
    }

    @Override // c5.h0
    public boolean c(Object r22) {
        switch(this.f9961a) {
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        ((e0) r22).getClass();
        return true;
    L6:
        ((Q) r22).getClass();
        return true;
    L8:
        ((N) r22).getClass();
        return true;
    }

    @Override // c5.Y
    public Object d(byte[] r9) {
        switch(this.f9961a) {
            case 1: goto L29;
            default: goto L4;
        };
    L4:
        char r22 = 0;
        if (r9.length == 1) goto L7;
    L9:
        int r02 = r9.length;
        if (r02 != 1) goto L12;
        int r03 = 0;
    L20:
        byte r23 = r9[r22];
        if (r23 < 48) goto L28;
        if (r23 > 57) goto L28;
        int r24 = (r23 - 48) + r03;
        List r04 = j0.f9984d;
        if (r24 >= r04.size()) goto L28;
        return (j0) r04.get(r24);
    L28:
        return j0.g.g("Unknown code ".concat(new String(r9, X2.b.f7292a)));
    L12:
        if (r02 != 2) goto L28;
        byte r05 = r9[0];
        if (r05 < 48) goto L28;
        if (r05 > 57) goto L28;
        r03 = (r05 - 48) * 10;
        r22 = 1;
        goto L20
    L7:
        if (r9[0] != 48) goto L9;
        return j0.f9985e;
    L29:
        int r12 = 0;
    L31:
        if (r12 >= r9.length) goto L53;
        byte r25 = r9[r12];
        if (r25 < 32) goto L41;
        if (r25 >= 126) goto L41;
        if (r25 != 37) goto L40;
        if ((r12 + 2) < r9.length) goto L41;
    L40:
        r12 = r12 + 1;
    L41:
        ByteBuffer r13 = ByteBuffer.allocate(r9.length);
        int r26 = 0;
    L43:
        if (r26 >= r9.length) goto L72;
        if (r9[r26] != 37) goto L50;
        if ((r26 + 2) >= r9.length) goto L50;
        r13.put((byte) Integer.parseInt(new String(r9, r26 + 1, 2, X2.b.f7292a), 16));     // Catch: NumberFormatException -> L54
        r26 = r26 + 3;
    L50:
        r13.put(r9[r26]);
        r26 = r26 + 1;
        goto L43
    L72:
        return new String(r13.array(), 0, r13.position(), X2.b.f7293b);
    L53:
        return new String(r9, 0);
    }

    @Override // c5.h0
    public int e(Object r32) {
        switch(this.f9961a) {
            case 6: goto L11;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        ((e0) r32).getClass();
        return 5;
    L6:
        ((f5.i) ((Q) r32)).getClass();
        Class.forName("android.app.Application", false, f5.i.class.getClassLoader());     // Catch: Exception -> L9
        return 8;
    L9:
        return 3;
    L11:
        ((N) r32).getClass();
        return 5;
    }

    @Override // c5.InterfaceC0821i
    public InputStream f(C1078s1 r22) {
        switch(this.f9961a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        return r22;
    L5:
        return new GZIPInputStream(r22);
    }

    @Override // c5.InterfaceC0821i
    public String g() {
        switch(this.f9961a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        return "gzip";
    L6:
        return "identity";
    }

    public String toString() {
        switch(this.f9961a) {
            case 5: goto L6;
            default: goto L5;
        };
    L6:
        return "internal:health-check-consumer-listener";
    L5:
        return super.toString();
    }

    public C0820h(SSLSession r6) {
        this.f9961a = 4;
        r6.getCipherSuite();
        Certificate[] r02 = r6.getLocalCertificates();
        if (r02 == null) goto L12;
        Certificate r03 = r02[0];
    L12:
        Certificate[] r04 = r6.getPeerCertificates();     // Catch: SSLPeerUnverifiedException -> L9
        if (r04 == null) goto L14;
        Certificate r62 = r04[0];     // Catch: SSLPeerUnverifiedException -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        C0807A.f9870d.log(Level.FINE, "Peer cert not available for peerHost=" + r6.getPeerHost(), e);
    }

    @Override // c5.Y
    /* renamed from: a, reason: collision with other method in class */
    public byte[] mo4a(Object r11) {
        switch(this.f9961a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        byte[] r112 = ((String) r11).getBytes(X2.b.f7293b);
        int r12 = 0;
    L8:
        if (r12 >= r112.length) goto L38;
        byte r22 = r112[r12];
        if (r22 < 32) goto L15;
        if (r22 >= 126) goto L15;
        if (r22 == 37) goto L15;
        r12 = r12 + 1;
    L15:
        byte[] r23 = new byte[((r112.length - r12) * 3) + r12];
        if (r12 == 0) goto L18;
        System.arraycopy(r112, 0, r23, 0, r12);
    L18:
        int r02 = r12;
    L20:
        if (r12 >= r112.length) goto L30;
        byte r6 = r112[r12];
        if (r6 < 32) goto L27;
        if (r6 >= 126) goto L27;
        if (r6 == 37) goto L27;
        r23[r02] = r6;
        r02 = r02 + 1;
    L28:
        r12 = r12 + 1;
    L27:
        r23[r02] = 37;
        byte[] r8 = f9960c;
        r23[r02 + 1] = r8[(r6 >> 4) & 15];
        r23[r02 + 2] = r8[r6 & 15];
        r02 = r02 + 3;
        goto L28
    L30:
        return Arrays.copyOf(r23, r02);
    L38:
        return r112;
    L5:
        return ((j0) r11).f9995a.f9981b;
    }

    @Override // c5.V
    public Object h(String r12) {
        return r12;
    }
}
