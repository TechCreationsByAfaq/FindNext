package m3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class k implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public final long f13423a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13424b;

    public k(int r7) {
        int r72 = r7 + 1;
        int r02 = (int) Math.floor(Math.log(r72) / Math.log(2.0d));
        this.f13424b = r02;
        this.f13423a = (((long) Math.pow(2.0d, r02)) - 1) & r72;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1366a(this);
    }
}
