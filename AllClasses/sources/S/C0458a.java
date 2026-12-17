package S;

import android.os.Looper;

/* renamed from: S.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0458a extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0458a f6404b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0458a f6405c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6406a;

    static {
        f6404b = new C0458a(0, 0);
        f6405c = new C0458a(0, 1);
    }

    public /* synthetic */ C0458a(int r12, int r22) {
        this.f6406a = r22;
        super(r12);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f6406a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        C0464d.y("Unexpected call to default provider");
        throw null;
    L7:
        if (Looper.getMainLooper() == null) goto L10;
        return A.f6292a;
    L10:
        return w0.f6595a;
    }
}
