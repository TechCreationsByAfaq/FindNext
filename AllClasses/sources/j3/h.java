package j3;

import L5.C0;
import com.google.android.gms.internal.p002firebaseauthapi.zze;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: f, reason: collision with root package name */
    public static final A2.a f12752f = null;

    /* renamed from: a, reason: collision with root package name */
    public volatile long f12753a;

    /* renamed from: b, reason: collision with root package name */
    public volatile long f12754b;

    /* renamed from: c, reason: collision with root package name */
    public long f12755c;

    /* renamed from: d, reason: collision with root package name */
    public zze f12756d;

    /* renamed from: e, reason: collision with root package name */
    public C0 f12757e;

    static {
        f12752f = new A2.a("TokenRefresher", new String[]{"FirebaseAuth:"});
    }

    public final void a() {
        f12752f.e(S0.r.p("Scheduling refresh for ", this.f12753a - this.f12755c), new Object[0]);
        this.f12756d.removeCallbacks(this.f12757e);
        long r02 = System.currentTimeMillis();
        this.f12754b = Math.max((this.f12753a - r02) - this.f12755c, 0) / 1000;
        this.f12756d.postDelayed(this.f12757e, this.f12754b * 1000);
    }
}
