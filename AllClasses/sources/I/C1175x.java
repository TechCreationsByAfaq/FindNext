package i;

/* renamed from: i.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1175x {

    /* renamed from: d, reason: collision with root package name */
    public static C1175x f12464d;

    /* renamed from: a, reason: collision with root package name */
    public long f12465a;

    /* renamed from: b, reason: collision with root package name */
    public long f12466b;

    /* renamed from: c, reason: collision with root package name */
    public int f12467c;

    public final void a(long r16, double r18, double r20) {
        double r52 = (0.01720197f * ((r16 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double r9 = (((Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + ((Math.sin(2.0f * r4) * 3.4906598739326E-4d) + ((Math.sin(r52) * 0.03341960161924362d) + r52))) + 1.796593063d) + 3.141592653589793d;
        double r32 = (Math.sin(2.0d * r9) * (-0.0069d)) + ((Math.sin(r52) * 0.0053d) + ((Math.round((r3 - 9.0E-4f) - r7) + 9.0E-4f) + ((-r20) / 360.0d)));
        double r53 = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(r9));
        double r7 = 0.01745329238474369d * r18;
        double r92 = (Math.sin(-0.10471975803375244d) - (Math.sin(r53) * Math.sin(r7))) / (Math.cos(r53) * Math.cos(r7));
        if (r92 < 1.0d) goto L7;
        this.f12467c = 1;
        this.f12465a = -1;
        this.f12466b = -1;
        return;
    L7:
        if (r92 > (-1.0d)) goto L10;
        this.f12467c = 0;
        this.f12465a = -1;
        this.f12466b = -1;
        return;
    L10:
        double r72 = (float) (Math.acos(r92) / 6.283185307179586d);
        this.f12465a = Math.round((r32 + r72) * 8.64E7d) + 946728000000L;
        long r33 = Math.round((r32 - r72) * 8.64E7d) + 946728000000L;
        this.f12466b = r33;
        if (r33 < r16) goto L13;
    L15:
        this.f12467c = 1;
        return;
    L13:
        if (this.f12465a <= r16) goto L15;
        this.f12467c = 0;
    }
}
