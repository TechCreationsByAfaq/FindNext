package okhttp3.internal.http2;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class Settings {

    /* renamed from: a, reason: collision with root package name */
    public int f14710a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f14711b;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public Settings() {
        this.f14711b = new int[10];
    }

    public final int a() {
        if ((this.f14710a & 128) != 0) goto L7;
        return 65535;
    L7:
        return this.f14711b[7];
    }

    public final void b(Settings r7) {
        l.g(r7, "other");
        int r12 = 0;
    L4:
        if (r12 >= 10) goto L13;
        int r22 = r12 + 1;
        boolean r32 = true;
        if (((1 << r12) & r7.f14710a) != 0) goto L9;
        r32 = false;
    L9:
        if (r32 == false) goto L12;
        c(r12, r7.f14711b[r12]);
    L12:
        r12 = r22;
        goto L4
    }

    public final void c(int r42, int r52) {
        if (r42 < 0) goto L8;
        int[] r02 = this.f14711b;
        if (r42 >= r02.length) goto L9;
        this.f14710a = (1 << r42) | this.f14710a;
        r02[r42] = r52;
        return;
    L9:
        return;
    }
}
