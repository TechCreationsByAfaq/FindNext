package N3;

import B3.D;
import android.text.format.DateUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: i, reason: collision with root package name */
    public static final long f4178i = 0;
    public static final int[] j = null;

    /* renamed from: a, reason: collision with root package name */
    public final F3.e f4179a;

    /* renamed from: b, reason: collision with root package name */
    public final E3.b f4180b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f4181c;

    /* renamed from: d, reason: collision with root package name */
    public final Random f4182d;

    /* renamed from: e, reason: collision with root package name */
    public final e f4183e;

    /* renamed from: f, reason: collision with root package name */
    public final ConfigFetchHttpClient f4184f;
    public final p g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f4185h;

    static {
        f4178i = TimeUnit.HOURS.toSeconds(12);
        j = new int[]{2, 4, 8, 16, 32, 64, 128, 256};
    }

    public k(F3.e r12, E3.b r22, Executor r32, Random r42, e r52, ConfigFetchHttpClient r6, p r7, HashMap r8) {
        this.f4179a = r12;
        this.f4180b = r22;
        this.f4181c = r32;
        this.f4182d = r42;
        this.f4183e = r52;
        this.f4184f = r6;
        this.g = r7;
        this.f4185h = r8;
    }

    public final j a(String r12, String r13, Date r14, HashMap r15) {
        HttpURLConnection r22 = this.f4184f.b();     // Catch: M3.f -> L16
        ConfigFetchHttpClient r16 = this.f4184f;     // Catch: M3.f -> L16
        HashMap r52 = new HashMap();     // Catch: M3.f -> L16
        if (this.f4180b.get() != null) goto L26;
        String r6 = this.g.f4213a.getString("last_fetch_etag", null);     // Catch: M3.f -> L16
        if (this.f4180b.get() != null) goto L24;
        j r122 = r16.fetch(r22, r12, r13, r52, r6, r15, null, r14, this.g.b());     // Catch: M3.f -> L16
        g r132 = r122.f4176b;     // Catch: M3.f -> L16
        if (r132 == null) goto L18;
        p r152 = this.g;     // Catch: M3.f -> L16
        long r02 = r132.f4166f;     // Catch: M3.f -> L16
        Object r133 = r152.f4214b;     // Catch: M3.f -> L16
        monitor-enter(r133);     // Catch: M3.f -> L16
        r152.f4213a.edit().putLong("last_template_version", r02).apply();     // Catch: Throwable -> L13
        monitor-exit(r133);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;     // Catch: M3.f -> L16
    L18:
        String r134 = r122.f4177c;     // Catch: M3.f -> L16
        if (r134 == null) goto L21;
        this.g.e(r134);     // Catch: M3.f -> L16
    L21:
        this.g.d(0, p.f4212f);     // Catch: M3.f -> L16
        return r122;
    L24:
        throw new ClassCastException();     // Catch: M3.f -> L16
    L26:
        throw new ClassCastException();     // Catch: M3.f -> L16
    L16:
        e = move-exception;
        int r135 = e.f4050a;
        p r153 = this.g;
        if (r135 != 429) goto L30;
    L35:
        int r136 = r153.a().f4209a + 1;
        TimeUnit r23 = TimeUnit.MINUTES;
        int[] r32 = j;
        r153.d(r136, new Date(r14.getTime() + ((r23.toMillis(r32[Math.min(r136, r32.length) - 1]) / 2) + this.f4182d.nextInt((int) r2))));
    L36:
        o r137 = r153.a();
        int r142 = e.f4050a;
        if (r137.f4209a > 1) goto L56;
        if (r142 == 429) goto L56;
        if (r142 != 401) goto L42;
        String r138 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
    L55:
        throw new M3.f(e.f4050a, "Fetch failed: ".concat(r138), e);
    L42:
        if (r142 == 403) goto L52;
        if (r142 == 429) goto L51;
        if (r142 == 500) goto L49;
        switch(r142) {
            case 502: goto L48;
            case 503: goto L48;
            case 504: goto L48;
            default: goto L47;
        };
    L47:
        r138 = "The server returned an unexpected error.";
        goto L55
    L48:
        r138 = "The server is unavailable. Please try again later.";
        goto L55
    L49:
        r138 = "There was an internal server error.";
        goto L55
    L51:
        throw new M3.c("The throttled response from the server was not handled correctly by the FRC SDK.");
    L52:
        r138 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
    L56:
        r137.f4210b.getTime();
        throw new M3.e("Fetch was throttled.");
    L30:
        if (r135 == 502) goto L35;
        if (r135 == 503) goto L35;
        if (r135 != 504) goto L36;
        goto L35
    }

    public final Task b(Task r10, long r11, final HashMap r13) {
        final Date r8 = new Date(System.currentTimeMillis());
        boolean r102 = r10.isSuccessful();
        p r22 = this.g;
        Date r32 = null;
        if (r102 == false) goto L11;
        Date r103 = new Date(r22.f4213a.getLong("last_fetch_time_in_millis", -1));
        if (r103.equals(p.f4211e) == false) goto L7;
        boolean r104 = false;
    L8:
        if (r104 == false) goto L11;
        return Tasks.forResult(new j(2, null, null));
    L7:
        r104 = r8.before(new Date(TimeUnit.SECONDS.toMillis(r11) + r103.getTime()));
    L11:
        Date r105 = r22.a().f4210b;
        if (r8.before(r105) == false) goto L14;
        r32 = r105;
    L14:
        Executor r106 = this.f4181c;
        if (r32 == null) goto L17;
        String r12 = "Fetch is throttled. Please wait before calling fetch again: " + DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(r32.getTime() - r8.getTime()));
        r32.getTime();
        Task r112 = Tasks.forException(new M3.e(r12));
    L19:
        return r112.continueWithTask(r106, new D(4, this, r8));
    L17:
        F3.d r113 = (F3.d) this.f4179a;
        final Task r42 = r113.d();
        final Task r52 = r113.e();
        r112 = Tasks.whenAllComplete(new Task[]{r42, r52}).continueWithTask(r106, new i(this, r42, r52, r8, r13));
        goto L19
    }

    public final Task c(int r42) {
        HashMap r02 = new HashMap(this.f4185h);
        r02.put("X-Firebase-RC-Fetch-Type", "REALTIME/" + r42);
        return this.f4183e.b().continueWithTask(this.f4181c, new D(3, this, r02));
    }
}
