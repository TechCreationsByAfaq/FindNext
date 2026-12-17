package com.google.protobuf;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final Y f10785a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10786b;

    public Z(P0 r22, T0 r32, Object r42) {
        this.f10785a = new Y(r22, r32, r42);
        this.f10786b = r42;
    }

    public static int a(Y r17, Object r18, Object r19) {
        int r42 = 1;
        int r52 = C0934x.f10893c;
        int r53 = r.p0(1);
        Q0 r6 = T0.f10761d;
        P0 r7 = r17.f10782a;
        if (r7 != r6) goto L6;
        r53 = r53 * 2;
    L6:
        switch(r7.ordinal()) {
            case 0: goto L38;
            case 1: goto L37;
            case 2: goto L36;
            case 3: goto L35;
            case 4: goto L34;
            case 5: goto L33;
            case 6: goto L32;
            case 7: goto L31;
            case 8: goto L28;
            case 9: goto L26;
            case 10: goto L25;
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L16;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L10;
            case 17: goto L9;
            default: goto L8;
        };
    L9:
        long r13 = ((Long) r18).longValue();
        int r12 = r.t0((r13 >> 63) ^ (r13 << 1));
    L39:
        int r14 = r12 + r53;
        int r54 = r.p0(2);
        T0 r02 = r17.f10783b;
        if (r02 != r6) goto L43;
        r54 = r54 * 2;
    L43:
        switch(r02.ordinal()) {
            case 0: goto L75;
            case 1: goto L74;
            case 2: goto L73;
            case 3: goto L72;
            case 4: goto L71;
            case 5: goto L70;
            case 6: goto L69;
            case 7: goto L68;
            case 8: goto L65;
            case 9: goto L63;
            case 10: goto L62;
            case 11: goto L58;
            case 12: goto L56;
            case 13: goto L53;
            case 14: goto L50;
            case 15: goto L48;
            case 16: goto L47;
            case 17: goto L46;
            default: goto L45;
        };
    L46:
        long r22 = ((Long) r19).longValue();
        r42 = r.t0((r22 >> 63) ^ (r22 << 1));
    L77:
        return (r42 + r54) + r14;
    L47:
        int r03 = ((Integer) r19).intValue();
        r42 = r.r0((r03 >> 31) ^ (r03 << 1));
        goto L77
    L48:
        ((Long) r19).getClass();
    L49:
        r42 = 8;
        goto L77
    L50:
        ((Integer) r19).getClass();
    L51:
        r42 = 4;
        goto L77
    L56:
        r42 = r.r0(((Integer) r19).intValue());
        goto L77
    L62:
        int r04 = ((D) ((AbstractC0891a) r19)).c(null);
        int r23 = r.r0(r04);
    L61:
        r42 = r23 + r04;
        goto L77
    L63:
        r42 = ((D) ((AbstractC0891a) r19)).c(null);
        goto L77
    L68:
        ((Boolean) r19).getClass();
        goto L77
    L69:
        ((Integer) r19).getClass();
        goto L51
    L70:
        ((Long) r19).getClass();
        goto L49
    L71:
        r42 = r.h0(((Integer) r19).intValue());
        goto L77
    L72:
        r42 = r.t0(((Long) r19).longValue());
        goto L77
    L73:
        r42 = r.t0(((Long) r19).longValue());
        goto L77
    L74:
        ((Float) r19).getClass();
        goto L51
    L75:
        ((Double) r19).getClass();
        goto L49
    L45:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L53:
        if ((r19 instanceof H) == false) goto L55;
        r42 = r.h0(((H) r19).a());
        goto L77
    L55:
        r42 = r.h0(((Integer) r19).intValue());
        goto L77
    L58:
        if ((r19 instanceof AbstractC0911k) == false) goto L60;
        r42 = r.Z((AbstractC0911k) r19);
        goto L77
    L60:
        r04 = ((byte[]) r19).length;
        r23 = r.r0(r04);
        goto L61
    L65:
        if ((r19 instanceof AbstractC0911k) == false) goto L67;
        r42 = r.Z((AbstractC0911k) r19);
        goto L77
    L67:
        r42 = r.o0((String) r19);
        goto L77
    L10:
        int r15 = ((Integer) r18).intValue();
        r12 = r.r0((r15 >> 31) ^ (r15 << 1));
        goto L39
    L11:
        ((Long) r18).getClass();
    L12:
        r12 = 8;
        goto L39
    L13:
        ((Integer) r18).getClass();
    L14:
        r12 = 4;
        goto L39
    L19:
        r12 = r.r0(((Integer) r18).intValue());
        goto L39
    L25:
        int r16 = ((D) ((AbstractC0891a) r18)).c(null);
        int r72 = r.r0(r16);
    L24:
        r12 = r16 + r72;
        goto L39
    L26:
        r12 = ((D) ((AbstractC0891a) r18)).c(null);
        goto L39
    L31:
        ((Boolean) r18).getClass();
        r12 = 1;
        goto L39
    L32:
        ((Integer) r18).getClass();
        goto L14
    L33:
        ((Long) r18).getClass();
        goto L12
    L34:
        r12 = r.h0(((Integer) r18).intValue());
        goto L39
    L35:
        r12 = r.t0(((Long) r18).longValue());
        goto L39
    L36:
        r12 = r.t0(((Long) r18).longValue());
        goto L39
    L37:
        ((Float) r18).getClass();
        goto L14
    L38:
        ((Double) r18).getClass();
        goto L12
    L8:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L16:
        if ((r18 instanceof H) == false) goto L18;
        r12 = r.h0(((H) r18).a());
        goto L39
    L18:
        r12 = r.h0(((Integer) r18).intValue());
        goto L39
    L21:
        if ((r18 instanceof AbstractC0911k) == false) goto L23;
        r12 = r.Z((AbstractC0911k) r18);
        goto L39
    L23:
        r16 = ((byte[]) r18).length;
        r72 = r.r0(r16);
        goto L24
    L28:
        if ((r18 instanceof AbstractC0911k) == false) goto L30;
        r12 = r.Z((AbstractC0911k) r18);
        goto L39
    L30:
        r12 = r.o0((String) r18);
        goto L39
    }
}
