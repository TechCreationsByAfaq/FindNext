package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class J {
    public static int a(int r20, Object r21, Object r22) {
        int r12 = 1;
        I r23 = (I) r21;
        H r32 = (H) r22;
        int r52 = 0;
        if (r23.isEmpty() == true) goto L78;
        Iterator r24 = r23.entrySet().iterator();
    L7:
        if (r24.hasNext() == false) goto L78;
        Map.Entry r42 = (Map.Entry) r24.next();
        Object r6 = r42.getKey();
        Object r43 = r42.getValue();
        r32.getClass();
        int r7 = C0671l.w0(r20);
        G r8 = r32.f9171a;
        int r9 = C0676q.f9276c;
        int r92 = C0671l.w0(r12);
        p0 r10 = s0.f9287d;
        o0 r11 = r8.f9168a;
        if (r11 != r10) goto L12;
        r92 = r92 * 2;
    L12:
        switch(r11.ordinal()) {
            case 0: goto L42;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L38;
            case 5: goto L37;
            case 6: goto L36;
            case 7: goto L35;
            case 8: goto L31;
            case 9: goto L30;
            case 10: goto L29;
            case 11: goto L24;
            case 12: goto L23;
            case 13: goto L22;
            case 14: goto L20;
            case 15: goto L18;
            case 16: goto L17;
            case 17: goto L15;
            default: goto L14;
        };
    L15:
        long r16 = ((Long) r6).longValue();
        int r62 = C0671l.A0((r16 << r12) ^ (r16 >> 63));
    L16:
        Iterator r222 = r24;
    L43:
        int r63 = r62 + r92;
        int r13 = C0671l.w0(2);
        q0 r25 = r8.f9169b;
        if (r25 != r10) goto L47;
        r13 = r13 * 2;
    L47:
        switch(r25.ordinal()) {
            case 0: goto L76;
            case 1: goto L75;
            case 2: goto L74;
            case 3: goto L73;
            case 4: goto L72;
            case 5: goto L71;
            case 6: goto L70;
            case 7: goto L69;
            case 8: goto L65;
            case 9: goto L64;
            case 10: goto L63;
            case 11: goto L58;
            case 12: goto L57;
            case 13: goto L56;
            case 14: goto L54;
            case 15: goto L52;
            case 16: goto L51;
            case 17: goto L50;
            default: goto L49;
        };
    L50:
        long r82 = ((Long) r43).longValue();
        int r26 = 1;
        int r14 = C0671l.A0((r82 >> 63) ^ (r82 << 1));
    L77:
        int r142 = (r14 + r13) + r63;
        r52 = r52 + ((C0671l.y0(r142) + r142) + r7);
        r12 = r26;
        r24 = r222;
        goto L7
    L51:
        r26 = 1;
        int r44 = ((Integer) r43).intValue();
        r14 = C0671l.y0((r44 >> 31) ^ (r44 << 1));
        goto L77
    L52:
        r26 = 1;
        ((Long) r43).getClass();
    L53:
        r14 = 8;
        goto L77
    L54:
        r26 = 1;
        ((Integer) r43).getClass();
    L55:
        r14 = 4;
        goto L77
    L56:
        r26 = 1;
        r14 = C0671l.A0(((Integer) r43).intValue());
        goto L77
    L57:
        r26 = 1;
        r14 = C0671l.y0(((Integer) r43).intValue());
        goto L77
    L58:
        r26 = 1;
        if ((r43 instanceof C0666g) == false) goto L62;
        int r45 = ((C0666g) r43).size();
        int r83 = C0671l.y0(r45);
    L61:
        r14 = r83 + r45;
        goto L77
    L62:
        r45 = ((byte[]) r43).length;
        r83 = C0671l.y0(r45);
        goto L61
    L63:
        r26 = 1;
        r45 = ((AbstractC0680v) ((AbstractC0660a) r43)).a(null);
        r83 = C0671l.y0(r45);
        goto L61
    L64:
        r26 = 1;
        r14 = ((AbstractC0680v) ((AbstractC0660a) r43)).a(null);
        goto L77
    L65:
        r26 = 1;
        if ((r43 instanceof C0666g) == false) goto L68;
        r45 = ((C0666g) r43).size();
        r83 = C0671l.y0(r45);
        goto L61
    L68:
        r14 = C0671l.v0((String) r43);
        goto L77
    L69:
        r26 = 1;
        ((Boolean) r43).getClass();
        r14 = 1;
        goto L77
    L70:
        r26 = 1;
        ((Integer) r43).getClass();
        goto L55
    L71:
        r26 = 1;
        ((Long) r43).getClass();
        goto L53
    L72:
        r26 = 1;
        r14 = C0671l.A0(((Integer) r43).intValue());
        goto L77
    L73:
        r26 = 1;
        r14 = C0671l.A0(((Long) r43).longValue());
        goto L77
    L74:
        r26 = 1;
        r14 = C0671l.A0(((Long) r43).longValue());
        goto L77
    L75:
        r26 = 1;
        ((Float) r43).getClass();
        goto L55
    L76:
        r26 = 1;
        ((Double) r43).getClass();
        goto L53
    L49:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L17:
        int r64 = ((Integer) r6).intValue();
        r62 = C0671l.y0((r64 >> 31) ^ (r64 << 1));
        goto L16
    L18:
        ((Long) r6).getClass();
        r222 = r24;
    L19:
        r62 = 8;
        goto L43
    L20:
        ((Integer) r6).getClass();
        r222 = r24;
    L21:
        r62 = 4;
        goto L43
    L22:
        r222 = r24;
        r62 = C0671l.A0(((Integer) r6).intValue());
        goto L43
    L23:
        r222 = r24;
        r62 = C0671l.y0(((Integer) r6).intValue());
        goto L43
    L24:
        r222 = r24;
        if ((r6 instanceof C0666g) == false) goto L28;
        int r15 = ((C0666g) r6).size();
        int r27 = C0671l.y0(r15);
    L27:
        r62 = r27 + r15;
        goto L43
    L28:
        r15 = ((byte[]) r6).length;
        r27 = C0671l.y0(r15);
        goto L27
    L29:
        r222 = r24;
        r15 = ((AbstractC0680v) ((AbstractC0660a) r6)).a(null);
        r27 = C0671l.y0(r15);
        goto L27
    L30:
        r222 = r24;
        r62 = ((AbstractC0680v) ((AbstractC0660a) r6)).a(null);
        goto L43
    L31:
        r222 = r24;
        if ((r6 instanceof C0666g) == false) goto L34;
        r15 = ((C0666g) r6).size();
        r27 = C0671l.y0(r15);
        goto L27
    L34:
        r62 = C0671l.v0((String) r6);
        goto L43
    L35:
        r222 = r24;
        ((Boolean) r6).getClass();
        r62 = 1;
        goto L43
    L36:
        r222 = r24;
        ((Integer) r6).getClass();
        goto L21
    L37:
        r222 = r24;
        ((Long) r6).getClass();
        goto L19
    L38:
        r222 = r24;
        r62 = C0671l.A0(((Integer) r6).intValue());
        goto L43
    L39:
        r222 = r24;
        r62 = C0671l.A0(((Long) r6).longValue());
        goto L43
    L40:
        r222 = r24;
        r62 = C0671l.A0(((Long) r6).longValue());
        goto L43
    L41:
        r222 = r24;
        ((Float) r6).getClass();
        goto L21
    L42:
        r222 = r24;
        ((Double) r6).getClass();
        goto L19
    L14:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L78:
        return r52;
    }

    public static I b(Object r12, Object r22) {
        I r13 = (I) r12;
        I r23 = (I) r22;
        if (r23.isEmpty() == false) goto L5;
    L10:
        return r13;
    L5:
        if (r13.f9173a == true) goto L7;
        r13 = r13.f();
    L7:
        r13.b();
        if (r23.isEmpty() == true) goto L10;
        r13.putAll(r23);
        goto L10
    }

    public static void c(Object r12) {
        ((I) r12).f9173a = false;
    }
}
