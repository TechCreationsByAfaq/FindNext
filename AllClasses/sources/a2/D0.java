package a2;

import S.C0461b0;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class D0 implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7716a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7717b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f7718c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f7719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7720e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7721f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7722l;

    public /* synthetic */ D0(P1 r22, S.X r32, S.X r42, P1 r52, B5.c r6, S.X r7) {
        this.f7716a = 3;
        this.f7717b = r22;
        this.f7718c = r32;
        this.f7719d = r42;
        this.f7721f = r52;
        this.f7722l = r6;
        this.f7720e = r7;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f7716a) {
            case 0: goto L35;
            case 1: goto L33;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        T3.A.h((Q5.c) this.f7722l, this.f7718c, this.f7719d, "Could not create your circle. Check your connection.", new C0605m2((String) this.f7720e, (N1) this.f7721f, (SharedPreferences) this.f7717b, null));
        return C1514n.f14137a;
    L6:
        Iterator r02 = ((ArrayList) this.f7717b).iterator();
        Object r12 = null;
        boolean r22 = false;
        Object r32 = null;
    L7:
        boolean r42 = r02.hasNext();
        LinkedHashMap r52 = (LinkedHashMap) this.f7721f;
        if (r42 == false) goto L18;
        Object r43 = r02.next();
        C0571e0 r6 = (C0571e0) r52.get(((C0598l) r43).f8398a);
        if (r6 == null) goto L12;
        String r62 = r6.f8254e;
    L14:
        if (kotlin.jvm.internal.l.c(r62, (String) this.f7722l) == false) goto L7;
        if (r22 == true) goto L21;
        r22 = true;
        r32 = r43;
    L21:
        C0598l r13 = (C0598l) r12;
        S.X r03 = (S.X) this.f7720e;
        S.X r23 = this.f7719d;
        if (r13 == null) goto L26;
        String r14 = r13.f8398a;
        if (r52.containsKey(r14) == false) goto L26;
        this.f7718c.setValue(r14);
        T3.A.e(r23, r03, P1.f7953u);
    L28:
        return C1514n.f14137a;
    L26:
        T3.A.e(r23, r03, P1.f7954v);
        goto L28
    L12:
        r62 = null;
        goto L14
    L18:
        if (r22 == false) goto L21;
        r12 = r32;
        goto L21
    L29:
        T3.A.d((P1) this.f7717b, this.f7718c, this.f7719d, (P1) this.f7721f, (B5.c) this.f7722l, (S.X) this.f7720e);
        return C1514n.f14137a;
    L31:
        K2.h.f((Q5.c) this.f7722l, this.f7718c, this.f7719d, new H1((Context) this.f7720e, (C0594k) this.f7721f, (SharedPreferences) this.f7717b, null));
        return C1514n.f14137a;
    L33:
        K2.h.f((Q5.c) this.f7722l, this.f7718c, this.f7719d, new G1((Context) this.f7720e, (List) this.f7721f, (SharedPreferences) this.f7717b, null));
        return C1514n.f14137a;
    L35:
        S.X r04 = this.f7718c;
        r04.setValue(K5.f.C0((String) r04.getValue()).toString());
        ((SharedPreferences) this.f7717b).edit().putString("name", (String) r04.getValue()).putString("role", (String) this.f7719d.getValue()).putInt("pin", ((C0461b0) this.f7722l).f()).putString("photo", (String) ((S.X) this.f7720e).getValue()).apply();
        ((S.X) this.f7721f).setValue(EnumC0643w1.f8655e);
        return C1514n.f14137a;
    }

    public /* synthetic */ D0(SharedPreferences r22, S.X r32, S.X r42, C0461b0 r52, S.X r6, S.X r7) {
        this.f7716a = 0;
        this.f7717b = r22;
        this.f7718c = r32;
        this.f7719d = r42;
        this.f7722l = r52;
        this.f7720e = r6;
        this.f7721f = r7;
    }

    public /* synthetic */ D0(Object r12, Object r22, SharedPreferences r32, Q5.c r42, S.X r52, S.X r6, int r7) {
        this.f7716a = r7;
        this.f7720e = r12;
        this.f7721f = r22;
        this.f7717b = r32;
        this.f7722l = r42;
        this.f7718c = r52;
        this.f7719d = r6;
    }

    public /* synthetic */ D0(ArrayList r22, LinkedHashMap r32, String r42, S.X r52, S.X r6, S.X r7) {
        this.f7716a = 4;
        this.f7717b = r22;
        this.f7721f = r32;
        this.f7722l = r42;
        this.f7718c = r52;
        this.f7719d = r6;
        this.f7720e = r7;
    }
}
