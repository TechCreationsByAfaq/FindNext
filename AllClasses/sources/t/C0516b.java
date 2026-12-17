package T;

import A.AbstractC0028w;
import D0.C0139v;
import S.C0464d;
import S.C0488p;
import S.P0;
import a.AbstractC0552a;
import java.util.ArrayList;

/* renamed from: T.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0516b {

    /* renamed from: a, reason: collision with root package name */
    public final C0488p f6823a;

    /* renamed from: b, reason: collision with root package name */
    public C0515a f6824b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6825c;

    /* renamed from: d, reason: collision with root package name */
    public final C0139v f6826d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6827e;

    /* renamed from: f, reason: collision with root package name */
    public int f6828f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public final P0 f6829h;

    /* renamed from: i, reason: collision with root package name */
    public int f6830i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f6831k;

    /* renamed from: l, reason: collision with root package name */
    public int f6832l;

    public C0516b(C0488p r22, C0515a r32) {
        this.f6823a = r22;
        this.f6824b = r32;
        this.f6826d = new C0139v(1, false);
        this.f6827e = true;
        this.f6829h = new P0(0);
        this.f6830i = -1;
        this.j = -1;
        this.f6831k = -1;
    }

    public final void a() {
        c();
        P0 r02 = this.f6829h;
        if (r02.f6391b.isEmpty() == true) goto L5;
        r02.f6391b.remove(r0.size() - 1);
        return;
    L5:
        this.g++;
    }

    public final void b() {
        C0516b r02 = this;
        int r12 = r02.g;
        int r11 = 0;
        if (r12 <= 0) goto L27;
        C0515a r13 = r02.f6824b;
        r13.getClass();
        A r14 = A.f6812c;
        D r132 = r13.j;
        r132.h0(r14);
        AbstractC0552a.V(r132, 0, r12);
        int r15 = r132.f6821p;
        int r152 = r14.f6814a;
        int r22 = D.a0(r132, r152);
        int r122 = r14.f6815b;
        if (r15 == r22) goto L7;
    L9:
        StringBuilder r16 = new StringBuilder();
        int r23 = 0;
    L10:
        if (r23 >= r152) goto L17;
        int r19 = r152;
        if (((1 << r23) & r132.f6821p) == 0) goto L16;
        if (r11 <= 0) goto L15;
        r16.append(", ");
    L15:
        r16.append(r14.b(r23));
        r11 = r11 + 1;
    L16:
        r23 = r23 + 1;
        r152 = r19;
        goto L10
    L17:
        String r17 = r16.toString();
        StringBuilder r24 = AbstractC0028w.r(r17, "StringBuilder().apply(builderAction).toString()");
        int r03 = 0;
        int r153 = 0;
    L18:
        if (r153 >= r122) goto L25;
        int r18 = r122;
        if (((1 << r153) & r132.f6822q) == 0) goto L24;
        if (r11 <= 0) goto L23;
        r24.append(", ");
    L23:
        r24.append(r14.c(r153));
        r03 = r03 + 1;
    L24:
        r153 = r153 + 1;
        r122 = r18;
        goto L18
    L25:
        String r25 = r24.toString();
        kotlin.jvm.internal.l.f(r25, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r9 = new StringBuilder("Error while pushing ");
        r9.append(r14);
        r9.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r9, r11, " int arguments (", r17, ") and ");
        AbstractC0028w.v(r9, r03, " object arguments (", r25, ").");
        throw null;
    L7:
        if (r132.f6822q != D.a0(r132, r122)) goto L9;
        r02.g = 0;
    L28:
        P0 r110 = r02.f6829h;
        if (r110.f6391b.isEmpty() == true) goto L59;
        C0515a r26 = r02.f6824b;
        ArrayList r111 = r110.f6391b;
        int r112 = r111.size();
        Object[] r123 = new Object[r112];
        int r133 = 0;
    L31:
        if (r133 >= r112) goto L33;
        r123[r133] = r111.get(r133);
        r133 = r133 + 1;
        goto L31
    L33:
        r26.getClass();
        if (r112 == 0) goto L40;
        g r113 = g.f6837c;
        D r27 = r26.j;
        r27.h0(r113);
        AbstractC0552a.W(r27, 0, r123);
        int r124 = r27.f6821p;
        int r142 = r113.f6814a;
        int r154 = D.a0(r27, r142);
        int r134 = r113.f6815b;
        if (r124 == r154) goto L39;
    L41:
        StringBuilder r114 = new StringBuilder();
        int r125 = 0;
        int r155 = 0;
    L42:
        if (r125 >= r142) goto L49;
        if (((1 << r125) & r27.f6821p) == 0) goto L48;
        if (r155 <= 0) goto L47;
        r114.append(", ");
    L47:
        r114.append(r113.b(r125));
        r155 = r155 + 1;
    L48:
        r125 = r125 + 1;
        goto L42
    L49:
        String r04 = r114.toString();
        StringBuilder r115 = AbstractC0028w.r(r04, "StringBuilder().apply(builderAction).toString()");
        int r126 = 0;
        int r143 = 0;
    L50:
        if (r126 >= r134) goto L57;
        int r182 = r134;
        if (((1 << r126) & r27.f6822q) == 0) goto L56;
        if (r155 <= 0) goto L55;
        r115.append(", ");
    L55:
        r115.append(r113.c(r126));
        r143 = r143 + 1;
    L56:
        r126 = r126 + 1;
        r134 = r182;
        goto L50
    L57:
        String r116 = r115.toString();
        kotlin.jvm.internal.l.f(r116, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r28 = new StringBuilder("Error while pushing ");
        r28.append(r113);
        r28.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r28, r155, " int arguments (", r04, ") and ");
        AbstractC0028w.v(r28, r143, " object arguments (", r116, ").");
        throw null;
    L39:
        if (r27.f6822q != D.a0(r27, r134)) goto L41;
    L40:
        r111.clear();
        return;
    L59:
        return;
    L27:
        r02 = this;
        goto L28
    }

    public final void c() {
        int r12 = this.f6832l;
        if (r12 <= 0) goto L54;
        int r22 = this.f6830i;
        if (r22 < 0) goto L30;
        b();
        C0515a r15 = this.f6824b;
        r15.getClass();
        t r32 = t.f6853c;
        D r152 = r15.j;
        r152.h0(r32);
        AbstractC0552a.V(r152, 0, r22);
        AbstractC0552a.V(r152, 1, r12);
        int r13 = r152.f6821p;
        int r23 = r32.f6814a;
        int r132 = D.a0(r152, r23);
        int r14 = r32.f6815b;
        if (r13 == r132) goto L9;
    L12:
        StringBuilder r16 = new StringBuilder();
        int r122 = 0;
        int r133 = 0;
    L13:
        if (r122 >= r23) goto L20;
        int r19 = r23;
        if (((1 << r122) & r152.f6821p) == 0) goto L19;
        if (r133 <= 0) goto L18;
        r16.append(", ");
    L18:
        r16.append(r32.b(r122));
        r133 = r133 + 1;
    L19:
        r122 = r122 + 1;
        r23 = r19;
        goto L13
    L20:
        String r17 = r16.toString();
        StringBuilder r24 = AbstractC0028w.r(r17, "StringBuilder().apply(builderAction).toString()");
        int r02 = 0;
        int r123 = 0;
    L21:
        if (r123 >= r14) goto L28;
        int r192 = r14;
        if (((1 << r123) & r152.f6822q) == 0) goto L27;
        if (r133 <= 0) goto L26;
        r24.append(", ");
    L26:
        r24.append(r32.c(r123));
        r02 = r02 + 1;
    L27:
        r123 = r123 + 1;
        r14 = r192;
        goto L21
    L28:
        String r25 = r24.toString();
        kotlin.jvm.internal.l.f(r25, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r10 = new StringBuilder("Error while pushing ");
        r10.append(r32);
        r10.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r10, r133, " int arguments (", r17, ") and ");
        AbstractC0028w.v(r10, r02, " object arguments (", r25, ").");
        throw null;
    L9:
        if (r152.f6822q != D.a0(r152, r14)) goto L12;
        this.f6830i = -1;
    L35:
        this.f6832l = 0;
        return;
    L30:
        int r26 = this.f6831k;
        int r33 = this.j;
        b();
        C0515a r134 = this.f6824b;
        r134.getClass();
        q r142 = q.f6850c;
        D r135 = r134.j;
        r135.h0(r142);
        AbstractC0552a.V(r135, 1, r26);
        AbstractC0552a.V(r135, 0, r33);
        AbstractC0552a.V(r135, 2, r12);
        int r18 = r135.f6821p;
        int r27 = r142.f6814a;
        int r34 = D.a0(r135, r27);
        int r153 = r142.f6815b;
        if (r18 == r34) goto L33;
    L36:
        int r110 = 0;
        StringBuilder r35 = new StringBuilder();
        int r124 = 0;
    L37:
        if (r124 >= r27) goto L44;
        if (((1 << r124) & r135.f6821p) == 0) goto L43;
        if (r110 <= 0) goto L42;
        r35.append(", ");
    L42:
        r35.append(r142.b(r124));
        r110 = r110 + 1;
    L43:
        r124 = r124 + 1;
        goto L37
    L44:
        String r03 = r35.toString();
        StringBuilder r28 = AbstractC0028w.r(r03, "StringBuilder().apply(builderAction).toString()");
        int r36 = 0;
        int r125 = 0;
    L45:
        if (r36 >= r153) goto L52;
        int r182 = r153;
        if (((1 << r36) & r135.f6822q) == 0) goto L51;
        if (r110 <= 0) goto L50;
        r28.append(", ");
    L50:
        r28.append(r142.c(r36));
        r125 = r125 + 1;
    L51:
        r36 = r36 + 1;
        r153 = r182;
        goto L45
    L52:
        String r29 = r28.toString();
        kotlin.jvm.internal.l.f(r29, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r37 = new StringBuilder("Error while pushing ");
        r37.append(r142);
        r37.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r37, r110, " int arguments (", r03, ") and ");
        AbstractC0028w.v(r37, r125, " object arguments (", r29, ").");
        throw null;
    L33:
        if (r135.f6822q != D.a0(r135, r153)) goto L36;
        this.j = -1;
        this.f6831k = -1;
        goto L35
    }

    public final void d(boolean r14) {
        C0488p r02 = this.f6823a;
        if (r14 == false) goto L5;
        int r142 = r02.f6489F.f6605i;
    L6:
        int r03 = r142 - this.f6828f;
        int r22 = 0;
        if (r03 < 0) goto L9;
        boolean r32 = true;
    L11:
        if (r32 == false) goto L38;
        if (r03 <= 0) goto L37;
        C0515a r33 = this.f6824b;
        r33.getClass();
        C0518d r52 = C0518d.f6834c;
        D r34 = r33.j;
        r34.h0(r52);
        AbstractC0552a.V(r34, 0, r03);
        int r04 = r34.f6821p;
        int r6 = r52.f6814a;
        int r7 = D.a0(r34, r6);
        int r8 = r52.f6815b;
        if (r04 == r7) goto L16;
    L18:
        StringBuilder r143 = new StringBuilder();
        int r05 = 0;
        int r72 = 0;
    L20:
        if (r05 >= r6) goto L27;
        if (((1 << r05) & r34.f6821p) == 0) goto L26;
        if (r72 <= 0) goto L25;
        r143.append(", ");
    L25:
        r143.append(r52.b(r05));
        r72 = r72 + 1;
    L26:
        r05 = r05 + 1;
        goto L20
    L27:
        String r144 = r143.toString();
        StringBuilder r62 = AbstractC0028w.r(r144, "StringBuilder().apply(builderAction).toString()");
        int r10 = 0;
    L28:
        if (r22 >= r8) goto L35;
        if (((1 << r22) & r34.f6822q) == 0) goto L34;
        if (r72 <= 0) goto L33;
        r62.append(", ");
    L33:
        r62.append(r52.c(r22));
        r10 = r10 + 1;
    L34:
        r22 = r22 + 1;
        goto L28
    L35:
        String r12 = r62.toString();
        kotlin.jvm.internal.l.f(r12, "StringBuilder().apply(builderAction).toString()");
        StringBuilder r06 = new StringBuilder("Error while pushing ");
        r06.append(r52);
        r06.append(". Not all arguments were provided. Missing ");
        AbstractC0028w.t(r06, r72, " int arguments (", r144, ") and ");
        AbstractC0028w.v(r06, r10, " object arguments (", r12, ").");
        throw null;
    L16:
        if (r34.f6822q != D.a0(r34, r8)) goto L18;
        this.f6828f = r142;
        return;
    L37:
        return;
    L38:
        C0464d.x("Tried to seek backward");
        throw null;
    L9:
        r32 = false;
        goto L11
    L5:
        r142 = r02.f6489F.g;
        goto L6
    }

    public final void e(int r22, int r32) {
        if (r32 <= 0) goto L13;
        if (r22 < 0) goto L5;
        boolean r02 = true;
    L6:
        if (r02 == true) goto L8;
        C0464d.x("Invalid remove index " + r22);
        throw null;
    L8:
        if (this.f6830i != r22) goto L10;
        this.f6832l += r32;
        return;
    L10:
        c();
        this.f6830i = r22;
        this.f6832l = r32;
        return;
    L5:
        r02 = false;
        goto L6
    }
}
