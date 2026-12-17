package l3;

import B3.RunnableC0081f;
import a2.N1;
import a2.Y;
import c5.p0;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.concurrent.Callable;
import o5.C1507g;
import o5.C1514n;
import p5.AbstractC1557w;
import t3.C1718f;
import t3.C1719g;
import t3.C1727o;
import v3.B;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13100a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13101b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13102c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13103d;

    public /* synthetic */ f(Object r12, Object r22, Object r32, int r42) {
        this.f13100a = r42;
        this.f13101b = r12;
        this.f13102c = r22;
        this.f13103d = r32;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object r02 = this.f13102c;
        Object r12 = this.f13103d;
        Object r22 = this.f13101b;
        switch(this.f13100a) {
            case 0: goto L27;
            default: goto L4;
        };
    L4:
        FirebaseFirestore r23 = (FirebaseFirestore) r22;
        r23.getClass();
        p0 r32 = new p0((B) r12, r23);
        Y r03 = (Y) r02;
        C1718f r13 = r03.f8109a;
        r23.d(r13);
    L7:
        if (((C1719g) Tasks.await(r32.g(r13))).f15551c != null) goto L14;
        C1718f r24 = r03.f8111c;
        if (r03.f8110b != null) goto L11;
        r32.v(r24, AbstractC1557w.Y(new C1507g("ownerUid", r03.f8112d)));
    L11:
        r32.v(r13, AbstractC1557w.Y(new C1507g("circleId", r24.f15547a.f17072a.f())));
        N1 r14 = r03.f8114f;
        r32.v(r03.f8113e, AbstractC1557w.Z(new C1507g[]{new C1507g("name", r14.f7916a), new C1507g("role", r14.f7917b)}));
        return C1514n.f14137a;
    L14:
        throw new IllegalStateException("Already in a family circle");
    L15:
        e = move-exception;
        throw new RuntimeException(e);
    L17:
        e = move-exception;
        if ((e.getCause() instanceof C1727o) == false) goto L26;
        throw ((C1727o) e.getCause());
    L26:
        throw new RuntimeException(e.getCause());
    L27:
        int r42 = 21;
        return ((g) r22).f13104a.submit(new RunnableC0081f(r42, (Callable) r02, (C2.f) r12));
    }
}
