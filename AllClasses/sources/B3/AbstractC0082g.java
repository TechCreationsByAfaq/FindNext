package B3;

import c5.AbstractC0817e;
import c5.i0;
import c5.j0;
import com.google.android.gms.tasks.Task;
import com.google.protobuf.AbstractC0891a;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import u3.C1778a;

/* renamed from: B3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0082g {

    /* renamed from: m, reason: collision with root package name */
    public static final long f613m = 0;

    /* renamed from: n, reason: collision with root package name */
    public static final long f614n = 0;

    /* renamed from: o, reason: collision with root package name */
    public static final long f615o = 0;

    /* renamed from: p, reason: collision with root package name */
    public static final long f616p = 0;

    /* renamed from: q, reason: collision with root package name */
    public static final long f617q = 0;

    /* renamed from: a, reason: collision with root package name */
    public B.O f618a;

    /* renamed from: b, reason: collision with root package name */
    public B.O f619b;

    /* renamed from: c, reason: collision with root package name */
    public final A f620c;

    /* renamed from: d, reason: collision with root package name */
    public final C.G f621d;

    /* renamed from: e, reason: collision with root package name */
    public final RunnableC0078c f622e;

    /* renamed from: f, reason: collision with root package name */
    public final C3.g f623f;
    public final C3.f g;

    /* renamed from: h, reason: collision with root package name */
    public M f624h;

    /* renamed from: i, reason: collision with root package name */
    public long f625i;
    public y j;

    /* renamed from: k, reason: collision with root package name */
    public final C3.q f626k;

    /* renamed from: l, reason: collision with root package name */
    public final N f627l;

    static {
        TimeUnit r02 = TimeUnit.SECONDS;
        f613m = r02.toMillis(1);
        TimeUnit r32 = TimeUnit.MINUTES;
        f614n = r32.toMillis(1);
        f615o = r32.toMillis(1);
        f616p = r02.toMillis(10);
        f617q = r02.toMillis(10);
    }

    public AbstractC0082g(A r8, C.G r9, C3.g r10, C3.f r11, C3.f r12, N r13) {
        this.f624h = M.f559a;
        this.f625i = 0;
        this.f620c = r8;
        this.f621d = r9;
        this.f623f = r10;
        this.g = r12;
        this.f627l = r13;
        this.f622e = new RunnableC0078c(this, 0);
        long r52 = f614n;
        this.f626k = new C3.q(r10, r11, f613m, r52);
    }

    public final void a(M r10, j0 r11) {
        D5.b.B(d(), "Only started streams should be closed.", new Object[0]);
        M r02 = M.f563e;
        if (r10 != r02) goto L5;
    L8:
        boolean r32 = true;
    L9:
        D5.b.B(r32, "Can't provide an error when not in an error state.", new Object[0]);
        this.f623f.d();
        HashSet r33 = r.f652d;
        i0 r34 = r11.f9995a;
        Throwable r35 = r11.f9997c;
        if ((r35 instanceof SSLHandshakeException) == false) goto L12;
        r35.getMessage().contains("no ciphers available");
    L12:
        B.O r36 = this.f619b;
        if (r36 == null) goto L15;
        r36.k();
        this.f619b = null;
    L15:
        B.O r37 = this.f618a;
        if (r37 == null) goto L18;
        r37.k();
        this.f618a = null;
    L18:
        C3.q r38 = this.f626k;
        B.O r52 = r38.f954h;
        if (r52 == null) goto L21;
        r52.k();
        r38.f954h = null;
    L21:
        this.f625i++;
        i0 r53 = i0.f9962c;
        i0 r6 = r11.f9995a;
        if (r6 != r53) goto L25;
        r38.f953f = 0;
    L42:
        if (r10 == r02) goto L45;
        I2.b.z(1, getClass().getSimpleName(), "(%x) Performing stream teardown", new Object[]{Integer.valueOf(System.identityHashCode(this))});
        h();
    L45:
        if (this.j != null) goto L47;
    L54:
        this.f624h = r10;
        this.f627l.b(r11);
        return;
    L47:
        if (r11.e() == false) goto L53;
        I2.b.z(1, getClass().getSimpleName(), "(%x) Closing stream client-side", new Object[]{Integer.valueOf(System.identityHashCode(this))});
        this.j.b();     // Catch: IllegalStateException -> L51
    L51:
        e = move-exception;
        I2.b.z(1, getClass().getSimpleName(), "(%x) Closing stream client-side result in exception: [%s]", new Object[]{Integer.valueOf(System.identityHashCode(this)), e});
    L53:
        this.j = null;
        goto L54
    L25:
        if (r6 != i0.f9970p) goto L28;
        I2.b.z(1, getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", new Object[]{Integer.valueOf(System.identityHashCode(this))});
        r38.f953f = r38.f952e;
        goto L42
    L28:
        if (r6 != i0.f9978x) goto L36;
        if (this.f624h == M.f562d) goto L36;
        A r39 = this.f620c;
        r39.f511b.d0();
        C1778a r310 = r39.f512c;
        monitor-enter(r310);
        monitor-exit(r310);
    L36:
        if (r6 != i0.f9976v) goto L42;
        Throwable r54 = r11.f9997c;
        if ((r54 instanceof UnknownHostException) == false) goto L40;
    L41:
        r38.f952e = f617q;
        goto L42
    L40:
        if ((r54 instanceof ConnectException) == false) goto L42;
    L5:
        if (r11.e() == true) goto L8;
        r32 = false;
        goto L9
    }

    public final void b() {
        D5.b.B(!d(), "Can only inhibit backoff after in a stopped state", new Object[0]);
        this.f623f.d();
        this.f624h = M.f559a;
        this.f626k.f953f = 0;
    }

    public final boolean c() {
        this.f623f.d();
        M r02 = this.f624h;
        if (r02 != M.f561c) goto L5;
    L8:
        return true;
    L5:
        if (r02 == M.f562d) goto L8;
        return false;
    }

    public final boolean d() {
        this.f623f.d();
        M r02 = this.f624h;
        if (r02 != M.f560b) goto L5;
    L10:
        return true;
    L5:
        if (r02 == M.f564f) goto L10;
        if (c() == true) goto L10;
        return false;
    }

    public abstract void e(AbstractC0891a r12);

    public abstract void f(AbstractC0891a r12);

    public void g() {
        this.f623f.d();
        boolean r12 = true;
        int r22 = 0;
        if (this.j != null) goto L5;
        boolean r02 = true;
    L6:
        D5.b.B(r02, "Last call still set", new Object[0]);
        if (this.f619b != null) goto L9;
        boolean r03 = true;
    L10:
        D5.b.B(r03, "Idle timer still set", new Object[0]);
        M r04 = this.f624h;
        M r32 = M.f563e;
        if (r04 != r32) goto L18;
        if (r04 == r32) goto L15;
        r12 = false;
    L15:
        D5.b.B(r12, "Should only perform backoff in an error state", new Object[0]);
        this.f624h = M.f564f;
        this.f626k.a(new RunnableC0076a(this, r22));
        return;
    L18:
        if (r04 != M.f559a) goto L20;
        boolean r05 = true;
    L21:
        D5.b.B(r05, "Already started", new Object[0]);
        B.K r33 = new B.K(this, new C0077b(this.f625i, this));
        AbstractC0817e[] r06 = {null};
        A r13 = this.f620c;
        E r42 = r13.f513d;
        Task r23 = ((Task) r42.f524a).continueWithTask(((C3.g) r42.f525b).f926a, new D(r22, r42, this.f621d));
        r23.addOnCompleteListener(r13.f510a.f926a, new C0095u(r13, r06, r33, 3));
        this.j = new y(r13, r06, r23);
        this.f624h = M.f560b;
        return;
    L20:
        r05 = false;
        goto L21
    L9:
        r03 = false;
        goto L10
    L5:
        r02 = false;
        goto L6
    }

    public final void i(com.google.protobuf.D r52) {
        this.f623f.d();
        I2.b.z(1, getClass().getSimpleName(), "(%x) Stream sending: %s", new Object[]{Integer.valueOf(System.identityHashCode(this)), r52});
        B.O r02 = this.f619b;
        if (r02 == null) goto L5;
        r02.k();
        this.f619b = null;
    L5:
        this.j.d(r52);
    }

    public void h() {
    }
}
