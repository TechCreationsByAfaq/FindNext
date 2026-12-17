package m0;

/* renamed from: m0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1336c {

    /* renamed from: a, reason: collision with root package name */
    public final String f13327a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13328b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13329c;

    public AbstractC1336c(String r12, long r22, int r42) {
        this.f13327a = r12;
        this.f13328b = r22;
        this.f13329c = r42;
        if (r12.length() == 0) goto L12;
        if (r42 < (-1)) goto L10;
        if (r42 > 63) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("The id must be between -1 and 63");
    L12:
        throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
    }

    public abstract float a(int r12);

    public abstract float b(int r12);

    public boolean c() {
        return false;
    }

    public abstract long d(float r12, float r22, float r32);

    public abstract float e(float r12, float r22, float r32);

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
        return false;
    L8:
        if (getClass() != r52.getClass()) goto L19;
        AbstractC1336c r53 = (AbstractC1336c) r52;
        if (this.f13329c == r53.f13329c) goto L14;
        return false;
    L14:
        if (kotlin.jvm.internal.l.c(this.f13327a, r53.f13327a) == true) goto L17;
        return false;
    L17:
        return AbstractC1335b.a(this.f13328b, r53.f13328b);
    L19:
        return false;
    }

    public abstract long f(float r12, float r22, float r32, float r42, AbstractC1336c r52);

    public int hashCode() {
        int r02 = this.f13327a.hashCode() * 31;
        int r12 = AbstractC1335b.f13326e;
        long r22 = this.f13328b;
        return ((r02 + ((int) (r22 ^ (r22 >>> 32)))) * 31) + this.f13329c;
    }

    public final String toString() {
        return this.f13327a + " (id=" + this.f13329c + ", model=" + AbstractC1335b.b(this.f13328b) + ')';
    }
}
