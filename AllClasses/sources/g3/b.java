package G3;

import S0.r;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f2729h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f2730a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2731b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2732c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2733d;

    /* renamed from: e, reason: collision with root package name */
    public final long f2734e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2735f;
    public final String g;

    static {
        byte r02 = (byte) (((byte) (0 | 2)) | 1);
        if (r02 != 3) goto L5;
        return;
    L5:
        StringBuilder r12 = new StringBuilder();
        if ((r02 & 1) != 0) goto L9;
        r12.append(" expiresInSecs");
    L9:
        if ((r02 & 2) != 0) goto L12;
        r12.append(" tokenCreationEpochInSecs");
    L12:
        throw new IllegalStateException("Missing required properties:" + r12);
    }

    public b(String r12, int r22, String r32, String r42, long r52, long r7, String r9) {
        this.f2730a = r12;
        this.f2731b = r22;
        this.f2732c = r32;
        this.f2733d = r42;
        this.f2734e = r52;
        this.f2735f = r7;
        this.g = r9;
    }

    public final a a() {
        a r02 = new a();
        r02.f2722a = this.f2730a;
        r02.f2723b = this.f2731b;
        r02.f2724c = this.f2732c;
        r02.f2725d = this.f2733d;
        r02.f2726e = this.f2734e;
        r02.f2727f = this.f2735f;
        r02.g = this.g;
        r02.f2728h = 3;
        return r02;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == false) goto L41;
        b r82 = (b) r8;
        String r12 = this.f2730a;
        if (r12 != null) goto L13;
        if (r82.f2730a != null) goto L40;
    L14:
        int r13 = r82.f2731b;
        if (AbstractC1756i.c(this.f2731b, r13) == false) goto L40;
        String r14 = r82.f2732c;
        String r32 = this.f2732c;
        if (r32 != null) goto L21;
        if (r14 != null) goto L40;
    L22:
        String r15 = r82.f2733d;
        String r33 = this.f2733d;
        if (r33 != null) goto L27;
        if (r15 != null) goto L40;
    L29:
        if (this.f2734e != r82.f2734e) goto L40;
        if (this.f2735f != r82.f2735f) goto L40;
        String r83 = r82.g;
        String r16 = this.g;
        if (r16 != null) goto L37;
        if (r83 != null) goto L40;
        return true;
    L37:
        if (r16.equals(r83) == false) goto L40;
        return true;
    L27:
        if (r33.equals(r15) == false) goto L40;
    L21:
        if (r32.equals(r14) == true) goto L22;
    L40:
        return false;
    L13:
        if (r12.equals(r82.f2730a) == false) goto L40;
    L41:
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        String r12 = this.f2730a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = (((r13 ^ 1000003) * 1000003) ^ AbstractC1756i.e(this.f2731b)) * 1000003;
        String r32 = this.f2732c;
        if (r32 != null) goto L9;
        int r33 = 0;
    L10:
        int r15 = (r14 ^ r33) * 1000003;
        String r34 = this.f2733d;
        if (r34 != null) goto L13;
        int r35 = 0;
    L14:
        int r16 = (r15 ^ r35) * 1000003;
        long r36 = this.f2734e;
        int r17 = (r16 ^ ((int) (r36 ^ (r36 >>> 32)))) * 1000003;
        long r37 = this.f2735f;
        int r18 = (r17 ^ ((int) (r37 ^ (r37 >>> 32)))) * 1000003;
        String r22 = this.g;
        if (r22 == null) goto L19;
        r02 = r22.hashCode();
    L19:
        return r02 ^ r18;
    L13:
        r35 = r34.hashCode();
        goto L14
    L9:
        r33 = r32.hashCode();
        goto L10
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        r02.append(this.f2730a);
        r02.append(", registrationStatus=");
        int r12 = this.f2731b;
        if (r12 != 1) goto L5;
        String r13 = "ATTEMPT_MIGRATION";
    L18:
        r02.append(r13);
        r02.append(", authToken=");
        r02.append(this.f2732c);
        r02.append(", refreshToken=");
        r02.append(this.f2733d);
        r02.append(", expiresInSecs=");
        r02.append(this.f2734e);
        r02.append(", tokenCreationEpochInSecs=");
        r02.append(this.f2735f);
        r02.append(", fisError=");
        return r.u(r02, this.g, "}");
    L5:
        if (r12 != 2) goto L7;
        r13 = "NOT_GENERATED";
        goto L18
    L7:
        if (r12 != 3) goto L9;
        r13 = "UNREGISTERED";
        goto L18
    L9:
        if (r12 != 4) goto L11;
        r13 = "REGISTERED";
        goto L18
    L11:
        if (r12 == 5) goto L13;
        r13 = "null";
        goto L18
    L13:
        r13 = "REGISTER_ERROR";
        goto L18
    }
}
