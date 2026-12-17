package okhttp3;

import com.google.android.gms.common.api.f;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CacheControl {

    /* renamed from: n, reason: collision with root package name */
    public static final Companion f14151n = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14152a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14153b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14154c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14155d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14156e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14157f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14158h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14159i;
    public final boolean j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f14160k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f14161l;

    /* renamed from: m, reason: collision with root package name */
    public String f14162m;

    public static final class Builder {
        public Builder() {
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f14151n = new Companion(0);
        new Builder();
        new Builder();
        TimeUnit r02 = TimeUnit.SECONDS;
        l.g(r02, "timeUnit");
        r02.toSeconds(f.API_PRIORITY_OTHER);
    }

    public CacheControl(boolean r12, boolean r22, int r32, int r42, boolean r52, boolean r6, boolean r7, int r8, int r9, boolean r10, boolean r11, boolean r122, String r13) {
        this.f14152a = r12;
        this.f14153b = r22;
        this.f14154c = r32;
        this.f14155d = r42;
        this.f14156e = r52;
        this.f14157f = r6;
        this.g = r7;
        this.f14158h = r8;
        this.f14159i = r9;
        this.j = r10;
        this.f14160k = r11;
        this.f14161l = r122;
        this.f14162m = r13;
    }

    public final String toString() {
        String r02 = this.f14162m;
        if (r02 != null) goto L46;
        StringBuilder r03 = new StringBuilder();
        if (this.f14152a == false) goto L8;
        r03.append("no-cache, ");
    L8:
        if (this.f14153b == false) goto L10;
        r03.append("no-store, ");
    L10:
        int r12 = this.f14154c;
        if (r12 == (-1)) goto L13;
        r03.append("max-age=");
        r03.append(r12);
        r03.append(", ");
    L13:
        int r13 = this.f14155d;
        if (r13 == (-1)) goto L17;
        r03.append("s-maxage=");
        r03.append(r13);
        r03.append(", ");
    L17:
        if (this.f14156e == false) goto L20;
        r03.append("private, ");
    L20:
        if (this.f14157f == false) goto L23;
        r03.append("public, ");
    L23:
        if (this.g == false) goto L25;
        r03.append("must-revalidate, ");
    L25:
        int r14 = this.f14158h;
        if (r14 == (-1)) goto L28;
        r03.append("max-stale=");
        r03.append(r14);
        r03.append(", ");
    L28:
        int r15 = this.f14159i;
        if (r15 == (-1)) goto L32;
        r03.append("min-fresh=");
        r03.append(r15);
        r03.append(", ");
    L32:
        if (this.j == false) goto L35;
        r03.append("only-if-cached, ");
    L35:
        if (this.f14160k == false) goto L38;
        r03.append("no-transform, ");
    L38:
        if (this.f14161l == false) goto L41;
        r03.append("immutable, ");
    L41:
        if (r03.length() != 0) goto L44;
        return "";
    L44:
        r03.delete(r03.length() - 2, r03.length());
        String r04 = r03.toString();
        l.f(r04, "StringBuilder().apply(builderAction).toString()");
        this.f14162m = r04;
        return r04;
    L46:
        return r02;
    }
}
