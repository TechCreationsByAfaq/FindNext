package B;

import S.C0464d;
import S.C0467e0;
import S.Q0;
import d4.AbstractC0984a;

/* loaded from: classes.dex */
public final class v implements Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0467e0 f383a;

    /* renamed from: b, reason: collision with root package name */
    public int f384b;

    public v(int r42) {
        int r02 = (r42 / 30) * 30;
        this.f383a = C0464d.M(AbstractC0984a.X(Math.max(r02 - 100, 0), r02 + 130), S.Q.f6396f);
        this.f384b = r42;
    }

    @Override // S.Q0
    public final Object getValue() {
        return (H5.g) this.f383a.getValue();
    }

    static {
    }
}
