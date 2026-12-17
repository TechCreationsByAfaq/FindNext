package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final K2.h f9273a = null;

    static {
        if (k0.f9263e == true) goto L5;
    L9:
        l0 r02 = new l0(0);
    L10:
        f9273a = r02;
        return;
    L5:
        if (k0.f9262d == false) goto L9;
        if (AbstractC0662c.a() == true) goto L9;
        r02 = new l0(1);
        goto L10
    }

    public static int a(String r8) {
        int r02 = r8.length();
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L7;
        if (r8.charAt(r22) >= 128) goto L7;
        r22 = r22 + 1;
    L7:
        int r32 = r02;
    L8:
        if (r22 >= r02) goto L28;
        char r42 = r8.charAt(r22);
        if (r42 >= 2048) goto L12;
        r32 = r32 + ((127 - r42) >>> 31);
        r22 = r22 + 1;
        goto L8
    L12:
        int r43 = r8.length();
    L13:
        if (r22 >= r43) goto L27;
        char r6 = r8.charAt(r22);
        if (r6 >= 2048) goto L17;
        r12 = r12 + ((127 - r6) >>> 31);
    L26:
        r22 = r22 + 1;
        goto L13
    L17:
        r12 = r12 + 2;
        if (55296 > r6) goto L26;
        if (r6 > 57343) goto L26;
        if (Character.codePointAt(r8, r22) < 65536) goto L25;
        r22 = r22 + 1;
        goto L26
    L25:
        throw new m0(r22, r43);
    L27:
        r32 = r32 + r12;
    L28:
        if (r32 < r02) goto L31;
        return r32;
    L31:
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (r32 + 4294967296L));
    }
}
