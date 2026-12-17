package D3;

import S.F;
import S.X;
import a.AbstractC0552a;
import a2.C0555a0;
import a2.W;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.Collection;
import java.util.HashSet;
import t3.C1717e;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1585e;

    public /* synthetic */ j(n r22, String r32, String r42, H1.e r52) {
        this.f1581a = 0;
        this.f1583c = r22;
        this.f1582b = r32;
        this.f1584d = r42;
        this.f1585e = r52;
    }

    @Override // B5.c
    public final Object invoke(Object r14) {
        switch(this.f1581a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g((F) r14, "$this$DisposableEffect");
        String r142 = this.f1582b;
        if (r142 == null) goto L7;
        int r32 = 0;
        C1717e r143 = ((FirebaseFirestore) this.f1583c).a("findnextCircles").c(r142).c("members").a(1, new W(r32, (X) this.f1584d, (X) this.f1585e));
    L9:
        return new C0555a0(r143, 0);
    L7:
        r143 = null;
        goto L9
    L10:
        n r02 = (n) this.f1583c;
        String r12 = this.f1582b;
        String r22 = (String) this.f1584d;
        H1.e r33 = (H1.e) this.f1585e;
        H1.b r144 = (H1.b) r14;
        r02.getClass();
        H1.e r42 = n.f1594d;
        if (((String) AbstractC0552a.K(r144, r42, "")).equals(r12) == false) goto L25;
        H1.e r43 = r02.e(r144, r12);
        if (r43 != null) goto L16;
        return null;
    L16:
        if (r43.f2771a.equals(r22) == true) goto L34;
        monitor-enter(r02);
        r02.h(r144, r12);     // Catch: Throwable -> L22
        HashSet r23 = new HashSet((Collection) AbstractC0552a.K(r144, r33, new HashSet()));     // Catch: Throwable -> L22
        r23.add(r12);     // Catch: Throwable -> L22
        r144.e(r33, r23);     // Catch: Throwable -> L22
        monitor-exit(r02);
        return null;
    L22:
        th = move-exception;
        throw th;
    L34:
        return null;
    L25:
        H1.e r24 = n.f1593c;
        long r52 = ((Long) AbstractC0552a.K(r144, r24, 0L)).longValue();
        if ((r52 + 1) != 30) goto L28;
        r52 = r02.a(r144);
    L28:
        HashSet r03 = new HashSet((Collection) AbstractC0552a.K(r144, r33, new HashSet()));
        r03.add(r12);
        r144.e(r33, r03);
        r144.e(r24, Long.valueOf(r52 + 1));
        r144.e(r42, r12);
        return null;
    }

    public /* synthetic */ j(String r22, FirebaseFirestore r32, X r42, X r52) {
        this.f1581a = 1;
        this.f1582b = r22;
        this.f1583c = r32;
        this.f1584d = r42;
        this.f1585e = r52;
    }
}
