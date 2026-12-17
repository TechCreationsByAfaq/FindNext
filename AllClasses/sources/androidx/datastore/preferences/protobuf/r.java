package androidx.datastore.preferences.protobuf;

import u.AbstractC1756i;

/* loaded from: classes.dex */
public enum r extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final r f9279b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final r f9280c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final r[] f9281d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ r[] f9282e = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f9283a;

    static {
        A r7 = A.f9155f;
        r r6 = new r("DOUBLE", 0, 0, 1, r7);
        A r16 = A.f9154e;
        r r15 = new r("FLOAT", 1, 1, 1, r16);
        A r18 = A.f9153d;
        r r17 = new r("INT64", 2, 2, 1, r18);
        r r19 = new r("UINT64", 3, 3, 1, r18);
        A r21 = A.f9152c;
        r r20 = new r("INT32", 4, 4, 1, r21);
        r r22 = new r("FIXED64", 5, 5, 1, r18);
        r r23 = new r("FIXED32", 6, 6, 1, r21);
        A r25 = A.f9156l;
        r r24 = new r("BOOL", 7, 7, 1, r25);
        A r27 = A.f9157m;
        r r26 = new r("STRING", 8, 8, 1, r27);
        A r29 = A.f9160p;
        r r28 = new r("MESSAGE", 9, 9, 1, r29);
        A r31 = A.f9158n;
        r r30 = new r("BYTES", 10, 10, 1, r31);
        r r32 = new r("UINT32", 11, 11, 1, r21);
        A r34 = A.f9159o;
        r r33 = new r("ENUM", 12, 12, 1, r34);
        r r35 = new r("SFIXED32", 13, 13, 1, r21);
        r r36 = new r("SFIXED64", 14, 14, 1, r18);
        r r37 = new r("SINT32", 15, 15, 1, r21);
        r r38 = new r("SINT64", 16, 16, 1, r18);
        r r39 = new r("GROUP", 17, 17, 1, r29);
        r r8 = new r("DOUBLE_LIST", 18, 18, 2, r7);
        r r10 = new r("FLOAT_LIST", 19, 19, 2, r16);
        r r11 = new r("INT64_LIST", 20, 20, 2, r18);
        r r12 = new r("UINT64_LIST", 21, 21, 2, r18);
        r r13 = new r("INT32_LIST", 22, 22, 2, r21);
        r r14 = new r("FIXED64_LIST", 23, 23, 2, r18);
        r r40 = new r("FIXED32_LIST", 24, 24, 2, r21);
        r r41 = new r("BOOL_LIST", 25, 25, 2, r25);
        r r42 = new r("STRING_LIST", 26, 26, 2, r27);
        r r272 = new r("MESSAGE_LIST", 27, 27, 2, r29);
        r r43 = new r("BYTES_LIST", 28, 28, 2, r31);
        r r312 = new r("UINT32_LIST", 29, 29, 2, r21);
        r r44 = new r("ENUM_LIST", 30, 30, 2, r34);
        r r45 = new r("SFIXED32_LIST", 31, 31, 2, r21);
        r r46 = new r("SFIXED64_LIST", 32, 32, 2, r18);
        r r47 = new r("SINT32_LIST", 33, 33, 2, r21);
        r r48 = new r("SINT64_LIST", 34, 34, 2, r18);
        r r49 = new r("DOUBLE_LIST_PACKED", 35, 35, 3, r7);
        f9279b = r49;
        r r72 = new r("FLOAT_LIST_PACKED", 36, 36, 3, r16);
        r r162 = new r("INT64_LIST_PACKED", 37, 37, 3, r18);
        r r51 = new r("UINT64_LIST_PACKED", 38, 38, 3, r18);
        r r52 = new r("INT32_LIST_PACKED", 39, 39, 3, r21);
        r r53 = new r("FIXED64_LIST_PACKED", 40, 40, 3, r18);
        r r54 = new r("FIXED32_LIST_PACKED", 41, 41, 3, r21);
        r r55 = new r("BOOL_LIST_PACKED", 42, 42, 3, r25);
        r r252 = new r("UINT32_LIST_PACKED", 43, 43, 3, r21);
        r r56 = new r("ENUM_LIST_PACKED", 44, 44, 3, r34);
        r r342 = new r("SFIXED32_LIST_PACKED", 45, 45, 3, r21);
        r r57 = new r("SFIXED64_LIST_PACKED", 46, 46, 3, r18);
        r r58 = new r("SINT32_LIST_PACKED", 47, 47, 3, r21);
        r r212 = new r("SINT64_LIST_PACKED", 48, 48, 3, r18);
        f9280c = r212;
        int r210 = 0;
        f9282e = new r[]{r6, r15, r17, r19, r20, r22, r23, r24, r26, r28, r30, r32, r33, r35, r36, r37, r38, r39, r8, r10, r11, r12, r13, r14, r40, r41, r42, r272, r43, r312, r44, r45, r46, r47, r48, r49, r72, r162, r51, r52, r53, r54, r55, r252, r56, r342, r57, r58, r212, new r("GROUP_LIST", 49, 49, 2, r29), new r("MAP", 50, 50, 4, A.f9151b)};
        r[] r02 = values();
        f9281d = new r[r02.length];
        int r110 = r02.length;
    L3:
        if (r210 >= r110) goto L5;
        r r410 = r02[r210];
        f9281d[r410.f9283a] = r410;
        r210 = r210 + 1;
        goto L3
    }

    r(String r12, int r22, int r32, int r42, A r52) {
        this.f9283a = r32;
        int r13 = AbstractC1756i.e(r42);
        if (r13 != 1) goto L5;
        r52.getClass();
    L9:
        if (r42 != 1) goto L12;
        r52.ordinal();
        return;
    L12:
        return;
    L5:
        if (r13 != 3) goto L9;
        r52.getClass();
        goto L9
    }

    public static r valueOf(String r12) {
        return (r) Enum.valueOf(r.class, r12);
    }

    public static r[] values() {
        return (r[]) f9282e.clone();
    }

    public final int a() {
        return this.f9283a;
    }
}
