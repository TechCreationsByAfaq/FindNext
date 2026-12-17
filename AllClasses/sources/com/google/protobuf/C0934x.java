package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0934x {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10893c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C0931u0 f10894a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10895b;

    static {
        new C0934x(0);
    }

    public C0934x() {
        this.f10894a = new C0931u0(16);
    }

    public static void b(r r22, T0 r32, int r42, Object r52) {
        if (r32 != T0.f10761d) goto L5;
        r22.K0(r42, 3);
        ((AbstractC0891a) r52).e(r22);
        r22.K0(r42, 4);
        return;
    L5:
        r22.K0(r42, r32.f10765b);
        switch(r32.ordinal()) {
            case 0: goto L34;
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L31;
            case 4: goto L30;
            case 5: goto L29;
            case 6: goto L28;
            case 7: goto L27;
            case 8: goto L24;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L18;
            case 12: goto L16;
            case 13: goto L13;
            case 14: goto L11;
            case 15: goto L10;
            case 16: goto L9;
            case 17: goto L8;
            default: goto L57;
        };
    L8:
        long r33 = ((Long) r52).longValue();
        long r02 = r33 << 1;
        r22.O0((r33 >> 63) ^ r02);
        return;
    L9:
        int r34 = ((Integer) r52).intValue();
        int r43 = r34 << 1;
        r22.M0((r34 >> 31) ^ r43);
        return;
    L10:
        r22.D0(((Long) r52).longValue());
        return;
    L11:
        r22.B0(((Integer) r52).intValue());
        return;
    L16:
        r22.M0(((Integer) r52).intValue());
        return;
    L21:
        r22.H0((AbstractC0891a) r52);
        return;
    L22:
        ((AbstractC0891a) r52).e(r22);
        return;
    L27:
        r22.v0(((Boolean) r52).booleanValue() ? 1 : 0);
        return;
    L28:
        r22.B0(((Integer) r52).intValue());
        return;
    L29:
        r22.D0(((Long) r52).longValue());
        return;
    L30:
        r22.F0(((Integer) r52).intValue());
        return;
    L31:
        r22.O0(((Long) r52).longValue());
        return;
    L32:
        r22.O0(((Long) r52).longValue());
        return;
    L33:
        r22.B0(Float.floatToRawIntBits(((Float) r52).floatValue()));
        return;
    L34:
        r22.D0(Double.doubleToRawLongBits(((Double) r52).doubleValue()));
        return;
    L57:
        return;
    L13:
        if ((r52 instanceof H) == false) goto L15;
        r22.F0(((H) r52).a());
        return;
    L15:
        r22.F0(((Integer) r52).intValue());
        return;
    L18:
        if ((r52 instanceof AbstractC0911k) == false) goto L20;
        r22.z0((AbstractC0911k) r52);
        return;
    L20:
        byte[] r53 = (byte[]) r52;
        r22.x0(r53, r53.length);
        return;
    L24:
        if ((r52 instanceof AbstractC0911k) == false) goto L26;
        r22.z0((AbstractC0911k) r52);
        return;
    L26:
        r22.J0((String) r52);
    }

    public final void a() {
        if (this.f10895b == false) goto L5;
        return;
    L5:
        int r12 = 0;
    L6:
        C0931u0 r22 = this.f10894a;
        if (r12 >= r22.f10886b.size()) goto L13;
        Map.Entry r23 = r22.e(r12);
        if ((r23.getValue() instanceof D) == false) goto L11;
        D r24 = (D) r23.getValue();
        r24.getClass();
        C0916m0 r32 = C0916m0.f10840c;
        r32.getClass();
        r32.a(r24.getClass()).b(r24);
        r24.o();
    L11:
        r12 = r12 + 1;
        goto L6
    L13:
        if (r22.f10888d == true) goto L24;
        if (r22.f10886b.size() > 0) goto L21;
        Iterator r02 = r22.f().iterator();
        if (r02.hasNext() == false) goto L24;
        ((Map.Entry) r02.next()).getKey().getClass();
        throw new ClassCastException();
    L21:
        r22.e(0).getKey().getClass();
        throw new ClassCastException();
    L24:
        if (r22.f10888d == false) goto L26;
    L34:
        this.f10895b = true;
        return;
    L26:
        if (r22.f10887c.isEmpty() == false) goto L28;
        Map r03 = Collections.emptyMap();
    L29:
        r22.f10887c = r03;
        if (r22.f10890f.isEmpty() == false) goto L32;
        Map r04 = Collections.emptyMap();
    L33:
        r22.f10890f = r04;
        r22.f10888d = true;
        goto L34
    L32:
        r04 = Collections.unmodifiableMap(r22.f10890f);
        goto L33
    L28:
        r03 = Collections.unmodifiableMap(r22.f10887c);
        goto L29
    }

    public final Object clone() {
        C0934x r02 = new C0934x();
        C0931u0 r12 = this.f10894a;
        if (r12.f10886b.size() > 0) goto L13;
        Iterator r13 = r12.f().iterator();
        if (r13.hasNext() == true) goto L7;
        return r02;
    L7:
        Map.Entry r03 = (Map.Entry) r13.next();
        if (r03.getKey() != null) goto L12;
        r03.getValue();
        throw null;
    L12:
        throw new ClassCastException();
    L13:
        Map.Entry r04 = r12.e(0);
        if (r04.getKey() != null) goto L18;
        r04.getValue();
        throw null;
    L18:
        throw new ClassCastException();
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof C0934x) == true) goto L10;
        return false;
    L10:
        return this.f10894a.equals(((C0934x) r22).f10894a);
    }

    public final int hashCode() {
        return this.f10894a.hashCode();
    }

    public C0934x(int r22) {
        this.f10894a = new C0931u0(0);
        a();
        a();
    }
}
