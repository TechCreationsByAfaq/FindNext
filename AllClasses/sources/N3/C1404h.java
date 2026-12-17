package n3;

import D1.InterfaceC0152i;
import I5.j;
import L5.F;
import L5.P;
import android.content.Context;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.y;
import s5.C1697k;

/* renamed from: n3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1404h {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f13637d = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f13638a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadLocal f13639b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0152i f13640c;

    static {
        r r6 = new r(0, C1404h.class, kotlin.jvm.internal.c.NO_RECEIVER, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        y.f12982a.getClass();
        f13637d = new j[]{r6};
    }

    public C1404h(Context r6, String r7) {
        l.g(r6, "context");
        l.g(r7, "name");
        this.f13638a = r7;
        this.f13639b = new ThreadLocal();
        L3.c r02 = new L3.c(new C1397a(this, 0), 3);
        C1397a r12 = new C1397a(this, 1);
        S5.e r32 = P.f3565a;
        this.f13640c = (InterfaceC0152i) new G1.a(r7, r02, r12, F.b(S5.d.f6792a.plus(F.c()))).getValue(r6, f13637d[0]);
    }

    public final void a(B5.c r32) {
        C1399c r02 = new C1399c(this, r32, null);
        H1.b r33 = (H1.b) F.B(C1697k.f15469a, r02);
    }
}
