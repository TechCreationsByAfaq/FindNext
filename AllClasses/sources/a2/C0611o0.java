package a2;

import a.AbstractC0552a;
import c3.C0803o;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.mapbox.geojson.Point;
import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t3.C1719g;
import t3.C1722j;
import t3.C1730r;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import y3.C1972k;

/* renamed from: a2.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0611o0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8476a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseFirestore f8477b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8478c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0.t f8480e;

    public C0611o0(FirebaseFirestore r12, String r22, String r32, c0.t r42, InterfaceC1690d r52) {
        this.f8477b = r12;
        this.f8478c = r22;
        this.f8479d = r32;
        this.f8480e = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        String r32 = this.f8479d;
        c0.t r42 = this.f8480e;
        return new C0611o0(this.f8477b, this.f8478c, r32, r42, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0611o0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r17) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r22 = this.f8476a;
        c0.t r42 = this.f8480e;
        String r52 = this.f8479d;
        if (r22 == 0) goto L11;
        if (r22 != 1) goto L10;
        K2.h.R(r17);     // Catch: CancellationException -> L7 Exception -> L41
        Object r23 = r17;
    L15:
        C1719g r24 = (C1719g) r23;     // Catch: CancellationException -> L7 Exception -> L41
        r24.getClass();     // Catch: CancellationException -> L7 Exception -> L41
        C1722j r6 = C1722j.a("point");     // Catch: CancellationException -> L7 Exception -> L41
        C1972k r7 = r24.f15551c;     // Catch: CancellationException -> L7 Exception -> L41
        if (r7 == null) goto L20;
        T3.t0 r62 = r7.f17081e.h(r6.f15554a);     // Catch: CancellationException -> L7 Exception -> L41
        if (r62 == null) goto L20;
        Object r63 = new L3.c(r24.f15549a, 29).o(r62);     // Catch: CancellationException -> L7 Exception -> L41
    L21:
        C1730r r03 = (C1730r) C1719g.a(r63, "point", C1730r.class);     // Catch: CancellationException -> L7 Exception -> L41
        if (r03 == null) goto L40;
        C0803o r64 = r24.c("expiresAt");     // Catch: CancellationException -> L7 Exception -> L41
        if (r64 == null) goto L38;
        long r14 = r64.a().getTime();     // Catch: CancellationException -> L7 Exception -> L41
        if (r14 <= System.currentTimeMillis()) goto L36;
        String r65 = this.f8479d;     // Catch: CancellationException -> L7 Exception -> L41
        String r72 = r24.b("device");     // Catch: CancellationException -> L7 Exception -> L41
        if (r72 != null) goto L31;
        r72 = "";
    L31:
        String r9 = r72;
        Point r10 = Point.fromLngLat(r03.f15578b, r03.f15577a);     // Catch: CancellationException -> L7 Exception -> L41
        kotlin.jvm.internal.l.f(r10, "fromLngLat(...)");     // Catch: CancellationException -> L7 Exception -> L41
        C0803o r04 = r24.c("updatedAt");     // Catch: CancellationException -> L7 Exception -> L41
        if (r04 == null) goto L35;
        r42.put(r65, new C0571e0(r65, r9, r10, r04.a().getTime(), r24.b("number"), r14));     // Catch: CancellationException -> L7 Exception -> L41
    L43:
        return C1514n.f14137a;
    L35:
        throw new IllegalArgumentException("Required value was null.");     // Catch: CancellationException -> L7 Exception -> L41
    L36:
        r42.remove(r52);     // Catch: CancellationException -> L7 Exception -> L41
        goto L43
    L38:
        throw new IllegalArgumentException("Required value was null.");     // Catch: CancellationException -> L7 Exception -> L41
    L40:
        throw new IllegalArgumentException("Required value was null.");     // Catch: CancellationException -> L7 Exception -> L41
    L20:
        r63 = null;
        goto L21
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r17);
        FirebaseFirestore r25 = this.f8477b;     // Catch: CancellationException -> L7 Exception -> L41
        String r66 = this.f8478c;     // Catch: CancellationException -> L7 Exception -> L41
        O5.S r73 = AbstractC0619q0.f8512a;     // Catch: CancellationException -> L7 Exception -> L41
        Task r26 = r25.a("findnextCircles").c(r66).c("locations").c(r52).d();     // Catch: CancellationException -> L7 Exception -> L41
        kotlin.jvm.internal.l.f(r26, "get(...)");     // Catch: CancellationException -> L7 Exception -> L41
        this.f8476a = 1;     // Catch: CancellationException -> L7 Exception -> L41
        r23 = AbstractC0552a.w(r26, this);     // Catch: CancellationException -> L7 Exception -> L41
        if (r23 != r02) goto L15;
        return r02;
    L7:
        e = move-exception;
        throw e;
    L41:
        r42.remove(r52);
        goto L43
    }
}
