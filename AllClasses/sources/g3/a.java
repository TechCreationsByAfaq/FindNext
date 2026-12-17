package G3;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f2722a;

    /* renamed from: b, reason: collision with root package name */
    public int f2723b;

    /* renamed from: c, reason: collision with root package name */
    public String f2724c;

    /* renamed from: d, reason: collision with root package name */
    public String f2725d;

    /* renamed from: e, reason: collision with root package name */
    public long f2726e;

    /* renamed from: f, reason: collision with root package name */
    public long f2727f;
    public String g;

    /* renamed from: h, reason: collision with root package name */
    public byte f2728h;

    public final b a() {
        if (this.f2728h == 3) goto L5;
    L9:
        StringBuilder r02 = new StringBuilder();
        if (this.f2723b != 0) goto L13;
        r02.append(" registrationStatus");
    L13:
        if ((this.f2728h & 1) != 0) goto L16;
        r02.append(" expiresInSecs");
    L16:
        if ((this.f2728h & 2) != 0) goto L19;
        r02.append(" tokenCreationEpochInSecs");
    L19:
        throw new IllegalStateException("Missing required properties:" + r02);
    L5:
        if (this.f2723b == 0) goto L9;
        return new b(this.f2722a, this.f2723b, this.f2724c, this.f2725d, this.f2726e, this.f2727f, this.g);
    }
}
