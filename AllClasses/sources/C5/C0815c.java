package c5;

import B3.C0096v;
import d4.AbstractC0984a;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: c5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0815c {

    /* renamed from: i, reason: collision with root package name */
    public static final C0815c f9934i = null;

    /* renamed from: a, reason: collision with root package name */
    public final C0828p f9935a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f9936b;

    /* renamed from: c, reason: collision with root package name */
    public final C0096v f9937c;

    /* renamed from: d, reason: collision with root package name */
    public final Object[][] f9938d;

    /* renamed from: e, reason: collision with root package name */
    public final List f9939e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f9940f;
    public final Integer g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f9941h;

    static {
        D0.Y r02 = new D0.Y();
        r02.f1204e = (Object[][]) Array.newInstance(Object.class, new int[]{0, 2});
        r02.f1205f = Collections.emptyList();
        f9934i = new C0815c(r02);
    }

    public C0815c(D0.Y r22) {
        this.f9935a = (C0828p) r22.f1201b;
        this.f9936b = (Executor) r22.f1202c;
        this.f9937c = (C0096v) r22.f1203d;
        this.f9938d = (Object[][]) r22.f1204e;
        this.f9939e = (List) r22.f1205f;
        this.f9940f = (Boolean) r22.g;
        this.g = (Integer) r22.f1206h;
        this.f9941h = (Integer) r22.f1207i;
    }

    public static D0.Y b(C0815c r22) {
        D0.Y r02 = new D0.Y();
        r02.f1201b = r22.f9935a;
        r02.f1202c = r22.f9936b;
        r02.f1203d = r22.f9937c;
        r02.f1204e = r22.f9938d;
        r02.f1205f = r22.f9939e;
        r02.g = r22.f9940f;
        r02.f1206h = r22.g;
        r02.f1207i = r22.f9941h;
        return r02;
    }

    public final Object a(L3.c r52) {
        v0.c.t(r52, "key");
        int r12 = 0;
    L3:
        Object[][] r22 = this.f9938d;
        if (r12 >= r22.length) goto L10;
        if (r52.equals(r22[r12][0]) == true) goto L8;
        r12 = r12 + 1;
        goto L3
    L8:
        return r22[r12][1];
    L10:
        return null;
    }

    public final C0815c c(L3.c r10, Object r11) {
        v0.c.t(r10, "key");
        D0.Y r22 = b(this);
        int r42 = 0;
    L3:
        Object[][] r52 = this.f9938d;
        if (r42 >= r52.length) goto L9;
        if (r10.equals(r52[r42][0]) == true) goto L10;
        r42 = r42 + 1;
    L10:
        int r6 = r52.length;
        if (r42 != (-1)) goto L13;
        int r8 = 1;
    L14:
        Object[][] r62 = (Object[][]) Array.newInstance(Object.class, new int[]{r6 + r8, 2});
        r22.f1204e = r62;
        System.arraycopy(r52, 0, r62, 0, r52.length);
        if (r42 != (-1)) goto L17;
        ((Object[][]) r22.f1204e)[r52.length] = new Object[]{r10, r11};
    L19:
        return new C0815c(r22);
    L17:
        ((Object[][]) r22.f1204e)[r42] = new Object[]{r10, r11};
        goto L19
    L13:
        r8 = 0;
        goto L14
    L9:
        r42 = -1;
        goto L10
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f9935a, "deadline");
        r02.a(null, "authority");
        r02.a(this.f9937c, "callCredentials");
        Executor r12 = this.f9936b;
        if (r12 == null) goto L5;
        Class<?> r13 = r12.getClass();
    L6:
        r02.a(r13, "executor");
        r02.a(null, "compressorName");
        r02.a(Arrays.deepToString(this.f9938d), "customOptions");
        r02.c("waitForReady", Boolean.TRUE.equals(this.f9940f));
        r02.a(this.g, "maxInboundMessageSize");
        r02.a(this.f9941h, "maxOutboundMessageSize");
        r02.a(this.f9939e, "streamTracerFactories");
        return r02.toString();
    L5:
        r13 = null;
        goto L6
    }
}
