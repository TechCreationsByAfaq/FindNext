package r0;

/* renamed from: r0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1614B {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15096a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15097b;

    public AbstractC1614B(int r42) {
        boolean r12 = true;
        if ((r42 & 1) == 0) goto L5;
        boolean r02 = false;
    L7:
        if ((r42 & 2) == 0) goto L9;
        r12 = false;
    L9:
        this.f15096a = r02;
        this.f15097b = r12;
        return;
    L5:
        r02 = true;
        goto L7
    }
}
