package t3;

import android.util.SparseArray;

/* renamed from: t3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1726n extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1726n f15556b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1726n f15557c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1726n f15558d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1726n f15559e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1726n f15560f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final EnumC1726n f15561l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final EnumC1726n f15562m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1726n f15563n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC1726n f15564o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC1726n f15565p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC1726n f15566q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final SparseArray f15567r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ EnumC1726n[] f15568s = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f15569a;

    static {
        EnumC1726n r02 = new EnumC1726n("OK", 0, 0);
        f15556b = r02;
        EnumC1726n r12 = new EnumC1726n("CANCELLED", 1, 1);
        f15557c = r12;
        EnumC1726n r32 = new EnumC1726n("UNKNOWN", 2, 2);
        f15558d = r32;
        EnumC1726n r52 = new EnumC1726n("INVALID_ARGUMENT", 3, 3);
        f15559e = r52;
        EnumC1726n r7 = new EnumC1726n("DEADLINE_EXCEEDED", 4, 4);
        EnumC1726n r9 = new EnumC1726n("NOT_FOUND", 5, 5);
        EnumC1726n r11 = new EnumC1726n("ALREADY_EXISTS", 6, 6);
        f15560f = r11;
        EnumC1726n r13 = new EnumC1726n("PERMISSION_DENIED", 7, 7);
        f15561l = r13;
        EnumC1726n r15 = new EnumC1726n("RESOURCE_EXHAUSTED", 8, 8);
        EnumC1726n r14 = new EnumC1726n("FAILED_PRECONDITION", 9, 9);
        f15562m = r14;
        EnumC1726n r122 = new EnumC1726n("ABORTED", 10, 10);
        f15563n = r122;
        EnumC1726n r10 = new EnumC1726n("OUT_OF_RANGE", 11, 11);
        EnumC1726n r8 = new EnumC1726n("UNIMPLEMENTED", 12, 12);
        EnumC1726n r6 = new EnumC1726n("INTERNAL", 13, 13);
        f15564o = r6;
        EnumC1726n r42 = new EnumC1726n("UNAVAILABLE", 14, 14);
        f15565p = r42;
        EnumC1726n r22 = new EnumC1726n("DATA_LOSS", 15, 15);
        EnumC1726n r62 = new EnumC1726n("UNAUTHENTICATED", 16, 16);
        f15566q = r62;
        f15568s = new EnumC1726n[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r14, r122, r10, r8, r6, r42, r22, r62};
        SparseArray r03 = new SparseArray();
        EnumC1726n[] r16 = values();
        int r23 = r16.length;
        int r33 = 0;
    L3:
        if (r33 >= r23) goto L9;
        EnumC1726n r43 = r16[r33];
        EnumC1726n r53 = (EnumC1726n) r03.get(r43.f15569a);
        if (r53 != null) goto L8;
        r03.put(r43.f15569a, r43);
        r33 = r33 + 1;
        goto L3
    L8:
        throw new IllegalStateException("Code value duplication between " + r53 + "&" + r43.name());
    L9:
        f15567r = r03;
    }

    EnumC1726n(String r12, int r22, int r32) {
        this.f15569a = r32;
    }

    public static EnumC1726n valueOf(String r12) {
        return (EnumC1726n) Enum.valueOf(EnumC1726n.class, r12);
    }

    public static EnumC1726n[] values() {
        return (EnumC1726n[]) f15568s.clone();
    }
}
