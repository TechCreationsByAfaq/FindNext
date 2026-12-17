package e5;

import java.io.Closeable;

/* renamed from: e5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1053k implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final f5.g f11713a;

    /* renamed from: b, reason: collision with root package name */
    public final I0 f11714b;

    public C1053k(f5.g r12, I0 r22) {
        this.f11713a = r12;
        this.f11714b = r22;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11713a.close();
    }
}
