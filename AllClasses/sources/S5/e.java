package S5;

import L5.AbstractC0321z;
import Q5.n;

/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: b, reason: collision with root package name */
    public static final e f6794b = null;

    static {
        int r22 = k.f6802c;
        int r32 = k.f6803d;
        long r42 = k.f6804e;
        String r6 = k.f6800a;
        e r02 = new e();
        r02.f6796a = new c(r22, r32, r42, r6);
        f6794b = r02;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // L5.AbstractC0321z
    public final AbstractC0321z limitedParallelism(int r22, String r32) {
        Q5.a.a(r22);
        if (r22 < k.f6802c) goto L9;
        if (r32 == null) goto L7;
        return new n(this, r32);
    L7:
        return this;
    L9:
        return super.limitedParallelism(r22, r32);
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        return "Dispatchers.Default";
    }
}
