package c5;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: c5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0822j {

    /* renamed from: b, reason: collision with root package name */
    public static final C0822j f9982b = null;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f9983a;

    static {
        f9982b = new C0822j(new InterfaceC0821i[]{new C0820h(2), C0820h.f9959b});
    }

    public C0822j(InterfaceC0821i... r6) {
        this.f9983a = new ConcurrentHashMap();
        int r02 = r6.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        InterfaceC0821i r22 = r6[r12];
        this.f9983a.put(r22.g(), r22);
        r12 = r12 + 1;
        goto L3
    }
}
