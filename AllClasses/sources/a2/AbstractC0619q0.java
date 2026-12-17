package a2;

import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0500w;
import a.AbstractC0552a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o5.C1514n;
import t3.C1714b;
import t3.C1716d;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u5.AbstractC1783c;

/* renamed from: a2.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0619q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final O5.S f8512a = null;

    static {
        f8512a = O5.H.b(0L);
    }

    public static final void a(final C0598l r16, final C0571e0 r17, final String r18, final B5.c r19, final B5.a r20, C0488p r21, final int r22) {
        kotlin.jvm.internal.l.g(r19, "refresh");
        kotlin.jvm.internal.l.g(r20, "back");
        r21.U(838579116);
        if (r21.f(r16) == false) goto L5;
        int r23 = 4;
    L6:
        int r24 = r22 | r23;
        if (r21.h(r17) == false) goto L9;
        int r32 = 32;
    L10:
        int r25 = r24 | r32;
        if (r21.f(r18) == false) goto L13;
        int r33 = 256;
    L14:
        int r26 = r25 | r33;
        if (r21.h(r19) == false) goto L17;
        int r34 = 2048;
    L18:
        int r27 = r26 | r34;
        if (r21.h(r20) == false) goto L21;
        int r35 = 16384;
    L22:
        int r13 = r27 | r35;
        if ((r13 & 9363) == 9362) goto L25;
    L28:
        Object r28 = r21.I();
        S.Q r36 = C0480l.f6456a;
        if (r28 != r36) goto L31;
        C0500w r42 = new C0500w(C0464d.A(r21));
        r21.c0(r42);
        r28 = r42;
    L31:
        Q5.c r52 = ((C0500w) r28).f6594a;
        r21.T(-1784628662);
        Object r29 = r21.I();
        S.Q r43 = S.Q.f6396f;
        if (r29 != r36) goto L34;
        r29 = C0464d.M(Boolean.FALSE, r43);
        r21.c0(r29);
    L34:
        S.X r7 = (S.X) r29;
        r21.p(false);
        r21.T(-1784626894);
        Object r6 = r21.I();
        if (r6 != r36) goto L37;
        r6 = C0464d.M(null, r43);
        r21.c0(r6);
    L37:
        S.X r14 = (S.X) r6;
        r21.p(false);
        if (r16 == null) goto L43;
        String r210 = r16.f8399b;
        if (r210 == null) goto L43;
    L42:
        String r15 = r210;
    L46:
        I2.b.l("Find My Phone", r15, r20, a0.f.b(-1549944790, new C0599l0(r17, r18, r52, r19, r7, r14), r21), r21, ((r13 >> 6) & 896) | 3078, 0);
    L47:
        C0481l0 r72 = r21.s();
        if (r72 == null) goto L51;
        r72.f6460d = new C0591j0(r16, r17, r18, r19, r20, r22);
        return;
    L51:
        return;
    L43:
        if (r17 == null) goto L45;
        r210 = r17.f8251b;
        goto L42
    L45:
        r15 = null;
        goto L46
    L25:
        if (r21.z() == false) goto L28;
        r21.N();
        goto L47
    L21:
        r35 = 8192;
        goto L22
    L17:
        r34 = 1024;
        goto L18
    L13:
        r33 = 128;
        goto L14
    L9:
        r32 = 16;
        goto L10
    L5:
        r23 = 2;
        goto L6
    }

    public static final void b(final List r16, final C0575f0 r17, final String r18, final String r19, final B5.c r20, final B5.a r21, final B5.a r22, C0488p r23, final int r24) {
        kotlin.jvm.internal.l.g(r16, "members");
        kotlin.jvm.internal.l.g(r20, "onSelect");
        kotlin.jvm.internal.l.g(r21, "openFamily");
        r23.U(-1949434369);
        if (r23.h(r16) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r24 | r02;
        if (r23.h(r17) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if (r23.f(r18) == false) goto L13;
        int r13 = 256;
    L14:
        int r05 = r04 | r13;
        if (r23.f(r19) == false) goto L17;
        int r14 = 2048;
    L18:
        int r06 = r05 | r14;
        if (r23.h(r20) == false) goto L21;
        int r15 = 131072;
    L22:
        int r07 = r06 | r15;
        if (r23.h(r21) == false) goto L25;
        int r110 = 1048576;
    L26:
        int r08 = r07 | r110;
        if (r23.h(r22) == false) goto L29;
        int r111 = 8388608;
    L30:
        int r152 = r08 | r111;
        if ((4793491 & r152) == 4793490) goto L33;
    L36:
        ArrayList r112 = new ArrayList();
        Iterator r09 = r17.f8280a.iterator();
    L38:
        if (r09.hasNext() == false) goto L42;
        Object r25 = r09.next();
        if (kotlin.jvm.internal.l.c(((C0571e0) r25).f8250a, r18) == true) goto L38;
        r112.add(r25);
        goto L38
    L42:
        I2.b.l("Family View", "Choose a family member who has shared their location.", r22, a0.f.b(-1326391615, new C0599l0(r112, r19, r21, r17, r16, r20), r23), r23, ((r152 >> 15) & 896) | 3120, 0);
    L43:
        C0481l0 r122 = r23.s();
        if (r122 == null) goto L52;
        r122.f6460d = new C0587i0(r16, r17, r18, r19, r20, r21, r22, r24);
        return;
    L52:
        return;
    L33:
        if (r23.z() == false) goto L36;
        r23.N();
        goto L43
    L29:
        r111 = 4194304;
        goto L30
    L25:
        r110 = 524288;
        goto L26
    L21:
        r15 = 65536;
        goto L22
    L17:
        r14 = 1024;
        goto L18
    L13:
        r13 = 128;
        goto L14
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final Object c(FirebaseFirestore r7, String r8, AbstractC1783c r9) {
        if ((r9 instanceof C0607n0) == false) goto L7;
        C0607n0 r02 = (C0607n0) r9;
        int r12 = r02.f8451b;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f8451b = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f8450a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f8451b;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        K2.h.R(r92);
    L24:
        O5.S r72 = f8512a;
        r72.h(null, new Long(((Number) r72.getValue()).longValue() + 1));
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r92);
        C1714b r73 = r7.a("findnextCircles").c(r8).c("signals");
        v3.u r82 = r73.f15538a;
        if (AbstractC1756i.c(1, 2) == true) goto L17;
    L21:
        TaskCompletionSource r83 = new TaskCompletionSource();
        TaskCompletionSource r93 = new TaskCompletionSource();
        v3.g r23 = new v3.g();
        r23.f16192a = true;
        r23.f16193b = true;
        r23.f16194c = true;
        r93.setResult(r73.b(C3.p.f946b, r23, new C1716d(r83, r93, 1)));
        Task r74 = r83.getTask();
        kotlin.jvm.internal.l.f(r74, "get(...)");
        r02.f8451b = 1;
        if (AbstractC0552a.w(r74, r02) != r13) goto L24;
        return r13;
    L17:
        if (r82.f16240a.isEmpty() == false) goto L21;
        throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
    L7:
        r02 = new C0607n0(r9);
        goto L8
    }
}
