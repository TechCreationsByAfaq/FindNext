package f2;

import android.content.Context;
import c5.p0;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f11959a;

    /* renamed from: b, reason: collision with root package name */
    public final d f11960b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f11961c;

    public f(Context r32, d r42) {
        p0 r02 = new p0(r32, 5);
        this.f11961c = new HashMap();
        this.f11959a = r02;
        this.f11960b = r42;
    }

    public final synchronized g a(String r6) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f11961c.containsKey(r6) == false) goto L10;
        g r62 = (g) this.f11961c.get(r6);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r62;
    L10:
        CctBackendFactory r02 = this.f11959a.f(r6);     // Catch: Throwable -> L8
        if (r02 != null) goto L15;
        monitor-exit(this);
        return null;
    L15:
        d r12 = this.f11960b;     // Catch: Throwable -> L8
        g r03 = r02.create(new b(r12.f11954a, r12.f11955b, r12.f11956c, r6));     // Catch: Throwable -> L8
        this.f11961c.put(r6, r03);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r03;
    }
}
