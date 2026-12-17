package r3;

import java.util.Date;
import java.util.HashMap;
import q3.InterfaceC1575b;

/* loaded from: classes.dex */
public final class d implements InterfaceC1575b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f15398e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final b f15399f = null;
    public static final b g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final c f15400h = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f15401a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f15402b;

    /* renamed from: c, reason: collision with root package name */
    public final a f15403c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15404d;

    /* JADX WARN: Type inference failed for: r0v1, types: [r3.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [r3.b] */
    static {
        f15398e = new a();
        final int r12 = 0;
        f15399f = new b(r12);
        final int r13 = 1;
        g = new b(r13);
        f15400h = new c();
    }

    public d() {
        HashMap r02 = new HashMap();
        this.f15401a = r02;
        HashMap r12 = new HashMap();
        this.f15402b = r12;
        this.f15403c = f15398e;
        this.f15404d = false;
        r12.put(String.class, f15399f);
        r02.remove(String.class);
        r12.put(Boolean.class, g);
        r02.remove(Boolean.class);
        r12.put(Date.class, f15400h);
        r02.remove(Date.class);
    }

    @Override // q3.InterfaceC1575b
    public final InterfaceC1575b registerEncoder(Class r22, p3.d r32) {
        this.f15401a.put(r22, r32);
        this.f15402b.remove(r22);
        return this;
    }
}
