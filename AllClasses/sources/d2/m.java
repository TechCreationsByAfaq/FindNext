package d2;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m extends t {

    /* renamed from: a, reason: collision with root package name */
    public final long f11098a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11099b;

    /* renamed from: c, reason: collision with root package name */
    public final k f11100c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f11101d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11102e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f11103f;

    public m(long r22, long r42, k r6, Integer r7, String r8, ArrayList r9) {
        x r02 = x.f11113a;
        this.f11098a = r22;
        this.f11099b = r42;
        this.f11100c = r6;
        this.f11101d = r7;
        this.f11102e = r8;
        this.f11103f = r9;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof t) == false) goto L32;
        m r82 = (m) ((t) r8);
        long r32 = r82.f11098a;
        if (this.f11098a != r32) goto L31;
        long r33 = r82.f11099b;
        if (this.f11099b != r33) goto L31;
        k r12 = r82.f11100c;
        if (this.f11100c.equals(r12) == false) goto L31;
        Integer r13 = r82.f11101d;
        Integer r34 = this.f11101d;
        if (r34 != null) goto L18;
        if (r13 != null) goto L31;
    L19:
        String r14 = r82.f11102e;
        String r35 = this.f11102e;
        if (r35 != null) goto L24;
        if (r14 != null) goto L31;
    L25:
        ArrayList r83 = r82.f11103f;
        if (this.f11103f.equals(r83) == false) goto L31;
        Object r84 = x.f11113a;
        if (r84.equals(r84) == false) goto L31;
        return true;
    L24:
        if (r35.equals(r14) == false) goto L31;
    L18:
        if (r34.equals(r13) == true) goto L19;
    L31:
        return false;
    L32:
        return false;
    }

    public final int hashCode() {
        long r02 = this.f11098a;
        long r32 = this.f11099b;
        int r03 = (((((((int) (r02 ^ (r02 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((r32 >>> 32) ^ r32))) * 1000003) ^ this.f11100c.hashCode()) * 1000003;
        int r22 = 0;
        Integer r33 = this.f11101d;
        if (r33 != null) goto L5;
        int r34 = 0;
    L6:
        int r04 = (r03 ^ r34) * 1000003;
        String r35 = this.f11102e;
        if (r35 == null) goto L11;
        r22 = r35.hashCode();
    L11:
        return ((((r04 ^ r22) * 1000003) ^ this.f11103f.hashCode()) * 1000003) ^ x.f11113a.hashCode();
    L5:
        r34 = r33.hashCode();
        goto L6
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f11098a + ", requestUptimeMs=" + this.f11099b + ", clientInfo=" + this.f11100c + ", logSource=" + this.f11101d + ", logSourceName=" + this.f11102e + ", logEvents=" + this.f11103f + ", qosTier=" + x.f11113a + "}";
    }
}
