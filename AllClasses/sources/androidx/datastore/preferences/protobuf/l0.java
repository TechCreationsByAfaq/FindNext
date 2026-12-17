package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class l0 extends K2.h {
    public final /* synthetic */ int g;

    public /* synthetic */ l0(int r12) {
        this.g = r12;
    }

    @Override // K2.h
    public final String u(byte[] r18, int r19, int r20) {
        int r12 = r19;
        switch(this.g) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        Charset r42 = AbstractC0682x.f9305a;
        String r32 = new String(r18, r12, r20, r42);
        if (r32.indexOf(65533) >= 0) goto L8;
    L9:
        return r32;
    L8:
        if (Arrays.equals(r32.getBytes(r42), Arrays.copyOfRange(r18, r12, r20 + r12)) == true) goto L9;
        throw C0684z.a();
    L13:
        if (((r12 | r20) | ((r18.length - r12) - r20)) < 0) goto L77;
        int r8 = r12 + r20;
        char[] r22 = new char[r20];
        int r9 = 0;
    L15:
        if (r12 >= r8) goto L19;
        byte r10 = r18[r12];
        if (r10 < 0) goto L19;
        r12 = r12 + 1;
        r22[r9] = (char) r10;
        r9 = r9 + 1;
    L19:
        if (r12 >= r8) goto L75;
        int r102 = r12 + 1;
        byte r11 = r18[r12];
        if (r11 >= 0) goto L22;
        if (r11 < (-32)) goto L30;
        if (r11 < (-16)) goto L43;
        if (r102 >= (r8 - 2)) goto L73;
        byte r103 = r18[r102];
        int r13 = r12 + 3;
        byte r122 = r18[r12 + 2];
        r12 = r12 + 4;
        byte r132 = r18[r13];
        int r14 = r9 + 1;
        if (I2.b.H(r103) == true) goto L71;
        if ((((r103 + 112) + (r11 << 28)) >> 30) != 0) goto L71;
        if (I2.b.H(r122) == true) goto L71;
        if (I2.b.H(r132) == true) goto L71;
        int r104 = ((((r103 & 63) << 12) | ((r11 & 7) << 18)) | ((r122 & 63) << 6)) | (r132 & 63);
        r22[r9] = (char) ((r104 >>> 10) + 55232);
        r22[r14] = (char) ((r104 & 1023) + 56320);
        r9 = r9 + 2;
    L71:
        throw C0684z.a();
    L73:
        throw C0684z.a();
    L43:
        if (r102 >= (r8 - 1)) goto L58;
        int r133 = r12 + 2;
        byte r105 = r18[r102];
        r12 = r12 + 3;
        byte r134 = r18[r133];
        int r142 = r9 + 1;
        if (I2.b.H(r105) == true) goto L56;
        if (r11 != (-32)) goto L50;
        if (r105 < (-96)) goto L56;
    L50:
        if (r11 != (-19)) goto L53;
        if (r105 >= (-96)) goto L56;
    L53:
        if (I2.b.H(r134) == true) goto L56;
        r22[r9] = (char) ((((r105 & 63) << 6) | ((r11 & 15) << 12)) | (r134 & 63));
        r9 = r142;
    L56:
        throw C0684z.a();
    L58:
        throw C0684z.a();
    L30:
        if (r102 >= r8) goto L39;
        r12 = r12 + 2;
        byte r106 = r18[r102];
        int r123 = r9 + 1;
        if (r11 < (-62)) goto L37;
        if (I2.b.H(r106) == true) goto L37;
        r22[r9] = (char) ((r106 & 63) | ((r11 & 31) << 6));
        r9 = r123;
    L37:
        throw C0684z.a();
    L39:
        throw C0684z.a();
    L22:
        int r15 = r9 + 1;
        r22[r9] = (char) r11;
    L23:
        if (r102 >= r8) goto L27;
        byte r92 = r18[r102];
        if (r92 < 0) goto L27;
        r102 = r102 + 1;
        r22[r15] = (char) r92;
        r15 = r15 + 1;
    L27:
        r9 = r15;
        r12 = r102;
        goto L19
    L75:
        return new String(r22, 0, r9);
    L77:
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(r18.length), Integer.valueOf(r19), Integer.valueOf(r20)}));
    }

    @Override // K2.h
    public final int v(String r24, byte[] r25, int r26, int r27) {
        switch(this.g) {
            case 0: goto L57;
            default: goto L4;
        };
    L4:
        long r52 = r26;
        long r7 = r27 + r52;
        int r9 = r24.length();
        String r10 = " at index ";
        String r11 = "Failed writing ";
        if (r9 > r27) goto L56;
        if ((r25.length - r27) < r26) goto L56;
        int r22 = 0;
    L9:
        long r12 = 1;
        if (r22 >= r9) goto L14;
        char r14 = r24.charAt(r22);
        if (r14 >= 128) goto L14;
        k0.j(r25, r52, (byte) r14);
        r22 = r22 + 1;
        r52 = 1 + r52;
    L14:
        if (r22 == r9) goto L54;
    L16:
        if (r22 >= r9) goto L54;
        char r142 = r24.charAt(r22);
        if (r142 >= 128) goto L23;
        if (r52 >= r7) goto L23;
        k0.j(r25, r52, (byte) r142);
        String r18 = r11;
        r52 = r52 + r12;
        String r15 = r10;
    L40:
        r22 = r22 + 1;
        r10 = r15;
        r11 = r18;
        r12 = 1;
    L23:
        if (r142 < 2048) goto L25;
    L27:
        r15 = r10;
        r18 = r11;
        if (r142 < 55296) goto L31;
        if (57343 < r142) goto L31;
    L34:
        if (r52 > (r7 - 4)) goto L44;
        int r32 = r22 + 1;
        if (r32 == r9) goto L43;
        char r23 = r24.charAt(r32);
        if (Character.isSurrogatePair(r142, r23) == false) goto L41;
        int r28 = Character.toCodePoint(r142, r23);
        k0.j(r25, r52, (byte) ((r28 >>> 18) | 240));
        k0.j(r25, r52 + 1, (byte) (((r28 >>> 12) & 63) | 128));
        long r122 = 3 + r52;
        k0.j(r25, r52 + 2, (byte) (((r28 >>> 6) & 63) | 128));
        r52 = r52 + 4;
        k0.j(r25, r122, (byte) ((r28 & 63) | 128));
        r22 = r32;
        goto L40
    L41:
        r22 = r32;
    L43:
        throw new m0(r22 - 1, r9);
    L44:
        if (55296 > r142) goto L53;
        if (r142 > 57343) goto L53;
        int r13 = r22 + 1;
        if (r13 == r9) goto L51;
        if (Character.isSurrogatePair(r142, r24.charAt(r13)) == true) goto L53;
    L51:
        throw new m0(r22, r9);
    L53:
        throw new ArrayIndexOutOfBoundsException(r18 + r142 + r15 + r52);
    L31:
        if (r52 > (r7 - 3)) goto L34;
        k0.j(r25, r52, (byte) ((r142 >>> '\f') | 480));
        long r123 = r52 + 2;
        k0.j(r25, r52 + 1, (byte) (((r142 >>> 6) & 63) | 128));
        r52 = r52 + 3;
        k0.j(r25, r123, (byte) ((r142 & '?') | 128));
        goto L40
    L25:
        if (r52 > (r7 - 2)) goto L27;
        r15 = r10;
        r18 = r11;
        long r102 = r52 + r12;
        k0.j(r25, r52, (byte) ((r142 >>> 6) | 960));
        r52 = r52 + 2;
        k0.j(r25, r102, (byte) ((r142 & '?') | 128));
    L54:
        return (int) r52;
    L56:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r24.charAt(r9 - 1) + " at index " + (r26 + r27));
    L57:
        int r33 = r24.length();
        int r42 = r27 + r26;
        int r53 = 0;
    L59:
        if (r53 >= r33) goto L65;
        int r72 = r53 + r26;
        if (r72 >= r42) goto L65;
        char r8 = r24.charAt(r53);
        if (r8 >= 128) goto L65;
        r25[r72] = (byte) r8;
        r53 = r53 + 1;
    L65:
        if (r53 == r33) goto L128;
        int r29 = r26 + r53;
    L68:
        if (r53 >= r33) goto L106;
        char r73 = r24.charAt(r53);
        if (r73 >= 128) goto L74;
        if (r29 >= r42) goto L74;
        r25[r29] = (byte) r73;
        r29 = r29 + 1;
    L91:
        r53 = r53 + 1;
    L74:
        if (r73 >= 2048) goto L79;
        if (r29 > (r42 - 2)) goto L79;
        int r82 = r29 + 1;
        r25[r29] = (byte) ((r73 >>> 6) | 960);
        r29 = r29 + 2;
        r25[r82] = (byte) ((r73 & '?') | 128);
    L79:
        if (r73 < 55296) goto L82;
        if (57343 < r73) goto L82;
    L85:
        if (r29 > (r42 - 4)) goto L95;
        int r83 = r53 + 1;
        if (r83 == r24.length()) goto L94;
        char r54 = r24.charAt(r83);
        if (Character.isSurrogatePair(r73, r54) == false) goto L92;
        int r55 = Character.toCodePoint(r73, r54);
        r25[r29] = (byte) ((r55 >>> 18) | 240);
        r25[r29 + 1] = (byte) (((r55 >>> 12) & 63) | 128);
        int r74 = r29 + 3;
        r25[r29 + 2] = (byte) (((r55 >>> 6) & 63) | 128);
        r29 = r29 + 4;
        r25[r74] = (byte) ((r55 & 63) | 128);
        r53 = r83;
        goto L91
    L92:
        r53 = r83;
    L94:
        throw new m0(r53 - 1, r33);
    L95:
        if (55296 > r73) goto L104;
        if (r73 > 57343) goto L104;
        int r16 = r53 + 1;
        if (r16 == r24.length()) goto L102;
        if (Character.isSurrogatePair(r73, r24.charAt(r16)) == true) goto L104;
    L102:
        throw new m0(r53, r33);
    L104:
        throw new ArrayIndexOutOfBoundsException("Failed writing " + r73 + " at index " + r29);
    L82:
        if (r29 > (r42 - 3)) goto L85;
        r25[r29] = (byte) ((r73 >>> '\f') | 480);
        int r92 = r29 + 2;
        r25[r29 + 1] = (byte) (((r73 >>> 6) & 63) | 128);
        r29 = r29 + 3;
        r25[r92] = (byte) ((r73 & '?') | 128);
        goto L91
    L106:
        return r29;
    L128:
        return r26 + r33;
    }
}
