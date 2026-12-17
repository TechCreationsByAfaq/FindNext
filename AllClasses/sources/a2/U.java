package a2;

import android.content.Context;
import com.google.firebase.firestore.FirebaseFirestore;
import t3.C1717e;
import t3.C1718f;

/* loaded from: classes.dex */
public final /* synthetic */ class U implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8061a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8062b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8063c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8064d;

    public /* synthetic */ U(Context r22, S.X r32, S.X r42) {
        this.f8061a = 2;
        this.f8062b = r22;
        this.f8064d = r32;
        this.f8063c = r42;
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f8061a) {
            case 0: goto L12;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g((O1.d) r42, "$this$LifecycleResumeEffect");
        Context r43 = (Context) this.f8062b;
        Boolean r02 = Boolean.valueOf(K2.h.C(r43));
        this.f8064d.setValue(r02);
        Boolean r44 = Boolean.valueOf(new f1.y(r43).a());
        ((S.X) this.f8063c).setValue(r44);
        return new J1();
    L6:
        kotlin.jvm.internal.l.g((S.F) r42, "$this$DisposableEffect");
        String r45 = (String) this.f8062b;
        if (r45 == null) goto L9;
        C1718f r46 = ((FirebaseFirestore) this.f8063c).a("findnextCircles").c(r45);
        final S.X r12 = this.f8064d;
        final int r22 = 1;
        C1717e r47 = r46.a(new V(r12, r22));
    L11:
        return new Z(r47, 1);
    L9:
        r47 = null;
        goto L11
    L12:
        kotlin.jvm.internal.l.g((S.F) r42, "$this$DisposableEffect");
        String r48 = (String) this.f8062b;
        if (r48 == null) goto L15;
        C1718f r49 = ((FirebaseFirestore) this.f8063c).a("findnextMemberships").c(r48);
        final S.X r13 = this.f8064d;
        final int r23 = 0;
        C1717e r410 = r49.a(new V(r13, r23));
    L17:
        return new Z(r410, 0);
    L15:
        r410 = null;
        goto L17
    }

    public /* synthetic */ U(String r12, FirebaseFirestore r22, S.X r32, int r42) {
        this.f8061a = r42;
        this.f8062b = r12;
        this.f8063c = r22;
        this.f8064d = r32;
    }
}
