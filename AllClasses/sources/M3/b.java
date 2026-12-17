package M3;

import B.O;
import B3.C0098x;
import N3.k;
import N3.l;
import N3.n;
import N3.p;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import d3.C0983c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final C0983c f4043a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f4044b;

    /* renamed from: c, reason: collision with root package name */
    public final N3.e f4045c;

    /* renamed from: d, reason: collision with root package name */
    public final N3.e f4046d;

    /* renamed from: e, reason: collision with root package name */
    public final k f4047e;

    /* renamed from: f, reason: collision with root package name */
    public final l f4048f;
    public final O g;

    /* renamed from: h, reason: collision with root package name */
    public final O f4049h;

    public b(C0983c r12, Executor r22, N3.e r32, N3.e r42, N3.e r52, k r6, l r7, O r8, O r9) {
        this.f4043a = r12;
        this.f4044b = r22;
        this.f4045c = r32;
        this.f4046d = r42;
        this.f4047e = r6;
        this.f4048f = r7;
        this.g = r8;
        this.f4049h = r9;
    }

    public static ArrayList c(JSONArray r7) {
        ArrayList r02 = new ArrayList();
        int r12 = 0;
    L4:
        if (r12 >= r7.length()) goto L10;
        HashMap r22 = new HashMap();
        JSONObject r32 = r7.getJSONObject(r12);
        Iterator<String> r42 = r32.keys();
    L7:
        if (r42.hasNext() == false) goto L9;
        String r52 = r42.next();
        r22.put(r52, r32.getString(r52));
        goto L7
    L9:
        r02.add(r22);
        r12 = r12 + 1;
        goto L4
    L10:
        return r02;
    }

    public final Task a() {
        final k r02 = this.f4047e;
        p r12 = r02.g;
        long r22 = k.f4178i;
        final long r13 = r12.f4213a.getLong("minimum_fetch_interval_in_seconds", r22);
        final HashMap r32 = new HashMap(r02.f4185h);
        r32.put("X-Firebase-RC-Fetch-Type", "BASE/1");
        Task r42 = r02.f4183e.b();
        Continuation r52 = new N3.h(r02, r13, r32);
        Task r03 = r42.continueWithTask(r02.f4181c, r52).onSuccessTask(l3.j.f13107a, new C0098x(11));
        a r14 = new a(this);
        return r03.onSuccessTask(this.f4044b, r14);
    }

    public final void b(boolean r32) {
        O r02 = this.g;
        monitor-enter(r02);
        ((n) r02.f319c).k(r32);     // Catch: Throwable -> L8
        if (r32 == true) goto L10;
        r02.i();     // Catch: Throwable -> L8
    L10:
        monitor-exit(r02);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
