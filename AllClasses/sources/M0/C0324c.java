package M0;

import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: M0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0324c implements Appendable {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f3731a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f3732b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3733c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f3734d;

    public C0324c(C0327f r32) {
        this.f3731a = new StringBuilder(16);
        this.f3732b = new ArrayList();
        this.f3733c = new ArrayList();
        this.f3734d = new ArrayList();
        new ArrayList();
        b(r32);
    }

    public final void a(B r32, int r42, int r52) {
        this.f3732b.add(new C0323b(r32, r42, r52));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence r22) {
        if ((r22 instanceof C0327f) == false) goto L5;
        b((C0327f) r22);
    L6:
        return this;
    L5:
        this.f3731a.append(r22);
        goto L6
    }

    public final void b(C0327f r11) {
        StringBuilder r02 = this.f3731a;
        int r12 = r02.length();
        r02.append(r11.f3739a);
        int r03 = 0;
        List r22 = r11.f3740b;
        if (r22 == null) goto L7;
        int r32 = r22.size();
        int r42 = 0;
    L5:
        if (r42 >= r32) goto L7;
        C0325d r52 = (C0325d) r22.get(r42);
        a((B) r52.f3735a, r52.f3736b + r12, r52.f3737c + r12);
        r42 = r42 + 1;
    L7:
        List r23 = r11.f3741c;
        if (r23 == null) goto L12;
        int r33 = r23.size();
        int r43 = 0;
    L10:
        if (r43 >= r33) goto L12;
        C0325d r53 = (C0325d) r23.get(r43);
        this.f3733c.add(new C0323b((s) r53.f3735a, r53.f3736b + r12, r53.f3737c + r12));
        r43 = r43 + 1;
    L12:
        List r112 = r11.f3742d;
        if (r112 == null) goto L17;
        int r24 = r112.size();
    L15:
        if (r03 >= r24) goto L21;
        C0325d r34 = (C0325d) r112.get(r03);
        this.f3734d.add(new C0323b(r34.f3735a, r34.f3736b + r12, r34.f3737c + r12, r34.f3738d));
        r03 = r03 + 1;
        goto L15
    L21:
        return;
    }

    public final C0327f c() {
        StringBuilder r02 = this.f3731a;
        String r12 = r02.toString();
        ArrayList r22 = this.f3732b;
        ArrayList r32 = new ArrayList(r22.size());
        int r42 = r22.size();
        int r52 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r42) goto L5;
        r32.add(((C0323b) r22.get(r6)).a(r02.length()));
        r6 = r6 + 1;
        goto L3
    L5:
        ArrayList r43 = null;
        if (r32.isEmpty() == false) goto L8;
        r32 = null;
    L8:
        ArrayList r23 = this.f3733c;
        ArrayList r62 = new ArrayList(r23.size());
        int r7 = r23.size();
        int r8 = 0;
    L9:
        if (r8 >= r7) goto L12;
        r62.add(((C0323b) r23.get(r8)).a(r02.length()));
        r8 = r8 + 1;
        goto L9
    L12:
        if (r62.isEmpty() == false) goto L14;
        r62 = null;
    L14:
        ArrayList r24 = this.f3734d;
        ArrayList r72 = new ArrayList(r24.size());
        int r82 = r24.size();
    L15:
        if (r52 >= r82) goto L18;
        r72.add(((C0323b) r24.get(r52)).a(r02.length()));
        r52 = r52 + 1;
        goto L15
    L18:
        if (r72.isEmpty() == true) goto L22;
        r43 = r72;
    L22:
        return new C0327f(r12, r32, r62, r43);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence r13, int r14, int r15) {
        boolean r02 = r13 instanceof C0327f;
        StringBuilder r12 = this.f3731a;
        if (r02 == false) goto L54;
        C0327f r132 = (C0327f) r13;
        int r03 = r12.length();
        r12.append(r132.f3739a, r14, r15);
        List r16 = AbstractC0328g.b(r132, r14, r15);
        int r22 = 0;
        if (r16 == null) goto L9;
        int r32 = r16.size();
        int r42 = 0;
    L7:
        if (r42 >= r32) goto L9;
        C0325d r52 = (C0325d) r16.get(r42);
        a((B) r52.f3735a, r52.f3736b + r03, r52.f3737c + r03);
        r42 = r42 + 1;
    L9:
        List r17 = null;
        String r33 = r132.f3739a;
        if (r14 != r15) goto L12;
    L11:
        ?? r43 = 0;
    L28:
        if (r43 == 0) goto L32;
        int r53 = r43.size();
        int r6 = 0;
    L30:
        if (r6 >= r53) goto L32;
        C0325d r7 = (C0325d) r43.get(r6);
        this.f3733c.add(new C0323b((s) r7.f3735a, r7.f3736b + r03, r7.f3737c + r03));
        r6 = r6 + 1;
    L32:
        if (r14 == r15) goto L50;
        ?? r133 = r132.f3742d;
        if (r133 == 0) goto L50;
        if (r14 == 0) goto L39;
    L41:
        ArrayList r18 = new ArrayList(r133.size());
        int r34 = r133.size();
        int r44 = 0;
    L42:
        if (r44 >= r34) goto L47;
        Object r54 = r133.get(r44);
        C0325d r62 = (C0325d) r54;
        if (AbstractC0328g.c(r14, r15, r62.f3736b, r62.f3737c) == false) goto L46;
        r18.add(r54);
    L46:
        r44 = r44 + 1;
        goto L42
    L47:
        r133 = new ArrayList(r18.size());
        int r35 = r18.size();
        int r45 = 0;
    L48:
        if (r45 >= r35) goto L40;
        C0325d r55 = (C0325d) r18.get(r45);
        String r63 = r55.f3738d;
        r133.add(new C0325d(r55.f3735a, AbstractC0984a.w(r55.f3736b, r14, r15) - r14, AbstractC0984a.w(r55.f3737c, r14, r15) - r14, r63));
        r45 = r45 + 1;
    L40:
        r17 = r133;
        goto L50
    L39:
        if (r15 < r33.length()) goto L41;
    L50:
        if (r17 == null) goto L55;
        int r134 = r17.size();
    L52:
        if (r22 >= r134) goto L55;
        C0325d r142 = (C0325d) r17.get(r22);
        this.f3734d.add(new C0323b(r142.f3735a, r142.f3736b + r03, r142.f3737c + r03, r142.f3738d));
        r22 = r22 + 1;
    L55:
        return this;
    L12:
        r43 = r132.f3741c;
        if (r43 == 0) goto L11;
        if (r14 == 0) goto L17;
    L19:
        ArrayList r56 = new ArrayList(r43.size());
        int r64 = r43.size();
        int r72 = 0;
    L20:
        if (r72 >= r64) goto L25;
        Object r8 = r43.get(r72);
        C0325d r9 = (C0325d) r8;
        if (AbstractC0328g.c(r14, r15, r9.f3736b, r9.f3737c) == false) goto L24;
        r56.add(r8);
    L24:
        r72 = r72 + 1;
        goto L20
    L25:
        r43 = new ArrayList(r56.size());
        int r65 = r56.size();
        int r73 = 0;
    L26:
        if (r73 >= r65) goto L28;
        C0325d r82 = (C0325d) r56.get(r73);
        r43.add(new C0325d(r82.f3735a, AbstractC0984a.w(r82.f3736b, r14, r15) - r14, AbstractC0984a.w(r82.f3737c, r14, r15) - r14));
        r73 = r73 + 1;
        goto L26
    L17:
        if (r15 < r33.length()) goto L19;
    L54:
        r12.append(r13, r14, r15);
        goto L55
    }

    @Override // java.lang.Appendable
    public final Appendable append(char r22) {
        this.f3731a.append(r22);
        return this;
    }
}
