package j5;

import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;

/* renamed from: j5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1234b {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f12803d = null;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0912k0 f12804a;

    /* renamed from: b, reason: collision with root package name */
    public final D f12805b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12806c;

    static {
        f12803d = new ThreadLocal();
    }

    public C1234b(D r22) {
        v0.c.t(r22, "defaultInstance cannot be null");
        this.f12805b = r22;
        this.f12804a = (InterfaceC0912k0) r22.j(7);
        this.f12806c = -1;
    }
}
