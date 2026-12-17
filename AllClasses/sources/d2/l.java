package d2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class l extends s {

    /* renamed from: a, reason: collision with root package name */
    public final long f11092a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f11093b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11094c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f11095d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11096e;

    /* renamed from: f, reason: collision with root package name */
    public final long f11097f;
    public final o g;

    public l(long r12, Integer r32, long r42, byte[] r6, String r7, long r8, o r10) {
        this.f11092a = r12;
        this.f11093b = r32;
        this.f11094c = r42;
        this.f11095d = r6;
        this.f11096e = r7;
        this.f11097f = r8;
        this.g = r10;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof s) == false) goto L41;
        s r82 = (s) r8;
        l r12 = (l) r82;
        long r32 = r12.f11092a;
        if (this.f11092a != r32) goto L40;
        Integer r33 = this.f11093b;
        if (r33 != null) goto L15;
        if (r12.f11093b != null) goto L40;
    L16:
        long r34 = r12.f11094c;
        if (this.f11094c != r34) goto L40;
        if ((r82 instanceof l) == false) goto L21;
        byte[] r83 = ((l) r82).f11095d;
    L23:
        if (Arrays.equals(this.f11095d, r83) == false) goto L40;
        String r84 = r12.f11096e;
        String r35 = this.f11096e;
        if (r35 != null) goto L29;
        if (r84 != null) goto L40;
    L31:
        if (this.f11097f != r12.f11097f) goto L40;
        o r85 = r12.g;
        o r13 = this.g;
        if (r13 != null) goto L37;
        if (r85 != null) goto L40;
        return true;
    L37:
        if (r13.equals(r85) == false) goto L40;
        return true;
    L29:
        if (r35.equals(r84) == false) goto L40;
    L21:
        r83 = r12.f11095d;
        goto L23
    L15:
        if (r33.equals(r12.f11093b) == true) goto L16;
    L40:
        return false;
    L41:
        return false;
    }

    public final int hashCode() {
        long r02 = this.f11092a;
        int r03 = (((int) (r02 ^ (r02 >>> 32))) ^ 1000003) * 1000003;
        int r32 = 0;
        Integer r42 = this.f11093b;
        if (r42 != null) goto L5;
        int r43 = 0;
    L6:
        int r04 = (r03 ^ r43) * 1000003;
        long r44 = this.f11094c;
        int r05 = (((r04 ^ ((int) (r44 ^ (r44 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f11095d)) * 1000003;
        String r45 = this.f11096e;
        if (r45 != null) goto L9;
        int r46 = 0;
    L10:
        int r06 = (r05 ^ r46) * 1000003;
        long r47 = this.f11097f;
        int r07 = (r06 ^ ((int) (r47 ^ (r47 >>> 32)))) * 1000003;
        o r12 = this.g;
        if (r12 == null) goto L15;
        r32 = r12.hashCode();
    L15:
        return r07 ^ r32;
    L9:
        r46 = r45.hashCode();
        goto L10
    L5:
        r43 = r42.hashCode();
        goto L6
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f11092a + ", eventCode=" + this.f11093b + ", eventUptimeMs=" + this.f11094c + ", sourceExtension=" + Arrays.toString(this.f11095d) + ", sourceExtensionJsonProto3=" + this.f11096e + ", timezoneOffsetSeconds=" + this.f11097f + ", networkConnectionInfo=" + this.g + "}";
    }
}
