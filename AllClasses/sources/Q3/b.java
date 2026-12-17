package Q3;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f5852a;

    /* renamed from: b, reason: collision with root package name */
    public String f5853b;

    /* renamed from: c, reason: collision with root package name */
    public String f5854c;

    /* renamed from: d, reason: collision with root package name */
    public String f5855d;

    /* renamed from: e, reason: collision with root package name */
    public long f5856e;

    /* renamed from: f, reason: collision with root package name */
    public byte f5857f;

    public final c a() {
        if (this.f5857f == 1) goto L5;
    L15:
        StringBuilder r02 = new StringBuilder();
        if (this.f5852a != null) goto L19;
        r02.append(" rolloutId");
    L19:
        if (this.f5853b != null) goto L22;
        r02.append(" variantId");
    L22:
        if (this.f5854c != null) goto L25;
        r02.append(" parameterKey");
    L25:
        if (this.f5855d != null) goto L28;
        r02.append(" parameterValue");
    L28:
        if ((1 & this.f5857f) != 0) goto L31;
        r02.append(" templateVersion");
    L31:
        throw new IllegalStateException("Missing required properties:" + r02);
    L5:
        if (this.f5852a == null) goto L15;
        if (this.f5853b == null) goto L15;
        if (this.f5854c == null) goto L15;
        if (this.f5855d == null) goto L15;
        return new c(this.f5852a, this.f5853b, this.f5854c, this.f5855d, this.f5856e);
    }
}
