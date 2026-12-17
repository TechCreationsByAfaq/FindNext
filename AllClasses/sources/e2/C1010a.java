package e2;

import B3.E;
import java.util.HashMap;

/* renamed from: e2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1010a {

    /* renamed from: a, reason: collision with root package name */
    public final String f11193a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f11194b;

    /* renamed from: c, reason: collision with root package name */
    public final C1014e f11195c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11196d;

    /* renamed from: e, reason: collision with root package name */
    public final long f11197e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f11198f;

    public C1010a(String r12, Integer r22, C1014e r32, long r42, long r6, HashMap r8) {
        this.f11193a = r12;
        this.f11194b = r22;
        this.f11195c = r32;
        this.f11196d = r42;
        this.f11197e = r6;
        this.f11198f = r8;
    }

    public final String a(String r22) {
        String r23 = (String) this.f11198f.get(r22);
        if (r23 != null) goto L6;
        return "";
    L6:
        return r23;
    }

    public final int b(String r22) {
        String r23 = (String) this.f11198f.get(r22);
        if (r23 != null) goto L6;
        return 0;
    L6:
        return Integer.valueOf(r23).intValue();
    }

    public final E c() {
        E r02 = new E();
        String r12 = this.f11193a;
        if (r12 == null) goto L11;
        r02.f524a = r12;
        r02.f525b = this.f11194b;
        C1014e r13 = this.f11195c;
        if (r13 == null) goto L9;
        r02.f526c = r13;
        r02.f527d = Long.valueOf(this.f11196d);
        r02.f528e = Long.valueOf(this.f11197e);
        r02.f529f = new HashMap(this.f11198f);
        return r02;
    L9:
        throw new NullPointerException("Null encodedPayload");
    L11:
        throw new NullPointerException("Null transportName");
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1010a) == false) goto L26;
        C1010a r82 = (C1010a) r8;
        String r12 = r82.f11193a;
        if (this.f11193a.equals(r12) == false) goto L25;
        Integer r13 = r82.f11194b;
        Integer r32 = this.f11194b;
        if (r32 != null) goto L14;
        if (r13 != null) goto L25;
    L16:
        if (this.f11195c.equals(r82.f11195c) == false) goto L25;
        if (this.f11196d != r82.f11196d) goto L25;
        if (this.f11197e != r82.f11197e) goto L25;
        if (this.f11198f.equals(r82.f11198f) == false) goto L25;
        return true;
    L14:
        if (r32.equals(r13) == true) goto L16;
    L25:
        return false;
    L26:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f11193a.hashCode() ^ 1000003) * 1000003;
        Integer r22 = this.f11194b;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r03 = (((r02 ^ r23) * 1000003) ^ this.f11195c.hashCode()) * 1000003;
        long r24 = this.f11196d;
        int r04 = (r03 ^ ((int) (r24 ^ (r24 >>> 32)))) * 1000003;
        long r25 = this.f11197e;
        return ((r04 ^ ((int) (r25 ^ (r25 >>> 32)))) * 1000003) ^ this.f11198f.hashCode();
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f11193a + ", code=" + this.f11194b + ", encodedPayload=" + this.f11195c + ", eventMillis=" + this.f11196d + ", uptimeMillis=" + this.f11197e + ", autoMetadata=" + this.f11198f + "}";
    }
}
