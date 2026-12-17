package B;

/* renamed from: B.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0039h {

    /* renamed from: a, reason: collision with root package name */
    public final int f341a;

    /* renamed from: b, reason: collision with root package name */
    public final int f342b;

    /* renamed from: c, reason: collision with root package name */
    public final I.v f343c;

    public C0039h(int r12, int r22, I.v r32) {
        this.f341a = r12;
        this.f342b = r22;
        this.f343c = r32;
        if (r12 < 0) goto L9;
        if (r22 <= 0) goto L7;
        return;
    L7:
        throw new IllegalArgumentException(f5.f.q(r22, "size should be >0, but was ").toString());
    L9:
        throw new IllegalArgumentException(f5.f.q(r12, "startIndex should be >= 0, but was ").toString());
    }
}
