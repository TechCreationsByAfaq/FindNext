package V3;

import B3.G;
import L5.C0;
import X3.c;
import Y3.b;
import Y3.g;
import Y3.h;
import Y3.m;
import com.google.android.gms.internal.mlkit_common.zzqk;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import k3.d;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements d {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f7128b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a f7129c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a f7130d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a f7131e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a f7132f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ a f7133l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ a f7134m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ a f7135n = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7136a;

    static {
        f7128b = new a(0);
        f7129c = new a(1);
        f7130d = new a(2);
        f7131e = new a(3);
        f7132f = new a(4);
        f7133l = new a(5);
        f7134m = new a(6);
        f7135n = new a(7);
    }

    public /* synthetic */ a(int r12) {
        this.f7136a = r12;
    }

    @Override // k3.d
    public final Object e(G r52) {
        switch(this.f7136a) {
            case 0: goto L18;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        g r53 = (g) r52.b(g.class);
        zzqk.zzb("common");
        return new W3.a();
    L8:
        Y3.a r54 = (Y3.a) r52.b(Y3.a.class);
        return new b();
    L10:
        Y3.a r55 = new Y3.a();
        ReferenceQueue r12 = r55.f7492a;
        Set r22 = r55.f7493b;
        r22.add(new m(r55, r12, r22));
        Thread r13 = new Thread(new C0(3, r12, r22), "MlKitCleaner");
        r13.setDaemon(true);
        r13.start();
        return r55;
    L12:
        r52.h(h.class);
        return new Y3.d();
    L18:
        g r56 = (g) r52.b(g.class);
        return new Z3.a(0);
    L5:
        return new c(r52.h(W3.a.class));
    L15:
        return new X3.d(r52.r(c.class));
    L17:
        return new h();
    }
}
