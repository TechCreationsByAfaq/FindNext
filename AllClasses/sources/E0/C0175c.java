package E0;

import java.text.BreakIterator;

/* renamed from: E0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0175c extends AbstractC0172b {

    /* renamed from: e, reason: collision with root package name */
    public static C0175c f2020e;

    /* renamed from: f, reason: collision with root package name */
    public static C0175c f2021f;
    public static C0175c g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2022c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2023d;

    public /* synthetic */ C0175c(int r12) {
        this.f2022c = r12;
    }

    @Override // E0.AbstractC0172b
    public final int[] e(int r6) {
        switch(this.f2022c) {
            case 0: goto L68;
            case 1: goto L35;
            default: goto L5;
        };
    L68:
        int r02 = i().length();
        if (r02 <= 0) goto L118;
        if (r6 >= r02) goto L119;
        if (r6 >= 0) goto L75;
        r6 = 0;
    L75:
        BreakIterator r03 = (BreakIterator) this.f2023d;
        if (r03 == null) goto L95;
        if (r03.isBoundary(r6) == true) goto L86;
        BreakIterator r04 = (BreakIterator) this.f2023d;
        if (r04 == null) goto L84;
        r6 = r04.following(r6);
        if (r6 != (-1)) goto L75;
        return null;
    L84:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L86:
        BreakIterator r05 = (BreakIterator) this.f2023d;
        if (r05 == null) goto L93;
        int r06 = r05.following(r6);
        if (r06 != (-1)) goto L92;
        return null;
    L92:
        return h(r6, r06);
    L93:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L95:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L119:
        return null;
    L118:
        return null;
    L5:
        if (i().length() > 0) goto L8;
        return null;
    L8:
        if (r6 >= i().length()) goto L111;
        X0.h r07 = X0.h.f7270b;
        if (r6 >= 0) goto L17;
        M0.G r62 = (M0.G) this.f2023d;
        if (r62 == null) goto L15;
        int r63 = r62.e(0);
    L23:
        M0.G r32 = (M0.G) this.f2023d;
        if (r32 != null) goto L26;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L26:
        if (r63 < r32.f3703b.f3766f) goto L29;
        return null;
    L29:
        return h(m(r63, r07), m(r63, X0.h.f7269a) + 1);
    L15:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L17:
        M0.G r33 = (M0.G) this.f2023d;
        if (r33 == null) goto L32;
        int r34 = r33.e(r6);
        if (m(r34, r07) != r6) goto L22;
        r63 = r34;
        goto L23
    L22:
        r63 = r34 + 1;
        goto L23
    L32:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L111:
        return null;
    L35:
        if (i().length() > 0) goto L38;
        return null;
    L38:
        if (r6 >= i().length()) goto L115;
        if (r6 >= 0) goto L43;
        r6 = 0;
    L43:
        if (p(r6) == true) goto L57;
        if (p(r6) == false) goto L50;
        if (r6 == 0) goto L57;
        if (p(r6 - 1) == false) goto L57;
    L50:
        BreakIterator r08 = (BreakIterator) this.f2023d;
        if (r08 == null) goto L55;
        r6 = r08.following(r6);
        if (r6 != (-1)) goto L43;
        return null;
    L55:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L57:
        BreakIterator r09 = (BreakIterator) this.f2023d;
        if (r09 == null) goto L66;
        int r010 = r09.following(r6);
        if (r010 != (-1)) goto L62;
        return null;
    L62:
        if (o(r010) == true) goto L65;
        return null;
    L65:
        return h(r6, r010);
    L66:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L115:
        return null;
    }

    @Override // E0.AbstractC0172b
    public final int[] k(int r52) {
        switch(this.f2022c) {
            case 0: goto L61;
            case 1: goto L28;
            default: goto L5;
        };
    L28:
        int r02 = i().length();
        if (r02 <= 0) goto L109;
        if (r52 <= 0) goto L110;
        if (r52 <= r02) goto L36;
        r52 = r02;
    L36:
        if (r52 <= 0) goto L48;
        if (p(r52 - 1) == true) goto L48;
        if (o(r52) == true) goto L48;
        BreakIterator r32 = (BreakIterator) this.f2023d;
        if (r32 == null) goto L46;
        r52 = r32.preceding(r52);
        if (r52 != (-1)) goto L36;
        return null;
    L46:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L48:
        BreakIterator r33 = (BreakIterator) this.f2023d;
        if (r33 == null) goto L59;
        int r22 = r33.preceding(r52);
        if (r22 != (-1)) goto L53;
        return null;
    L53:
        if (p(r22) == false) goto L107;
        if (r22 == 0) goto L58;
        if (p(r22 - 1) == false) goto L58;
        return null;
    L58:
        return h(r22, r52);
    L107:
        return null;
    L59:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L110:
        return null;
    L109:
        return null;
    L61:
        int r03 = i().length();
        if (r03 <= 0) goto L112;
        if (r52 <= 0) goto L113;
        if (r52 <= r03) goto L68;
        r52 = r03;
    L68:
        BreakIterator r04 = (BreakIterator) this.f2023d;
        if (r04 == null) goto L88;
        if (r04.isBoundary(r52) == true) goto L79;
        BreakIterator r05 = (BreakIterator) this.f2023d;
        if (r05 == null) goto L77;
        r52 = r05.preceding(r52);
        if (r52 != (-1)) goto L68;
        return null;
    L77:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L79:
        BreakIterator r06 = (BreakIterator) this.f2023d;
        if (r06 == null) goto L86;
        int r07 = r06.preceding(r52);
        if (r07 != (-1)) goto L85;
        return null;
    L85:
        return h(r07, r52);
    L86:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L88:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L113:
        return null;
    L112:
        return null;
    L5:
        if (i().length() <= 0) goto L103;
        if (r52 <= 0) goto L104;
        int r08 = i().length();
        X0.h r23 = X0.h.f7269a;
        if (r52 <= r08) goto L16;
        M0.G r53 = (M0.G) this.f2023d;
        if (r53 == null) goto L14;
        int r54 = r53.e(i().length());
    L22:
        if (r54 >= 0) goto L25;
        return null;
    L25:
        return h(m(r54, X0.h.f7270b), m(r54, r23) + 1);
    L14:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L16:
        M0.G r09 = (M0.G) this.f2023d;
        if (r09 == null) goto L26;
        int r010 = r09.e(r52);
        if ((m(r010, r23) + 1) != r52) goto L21;
        r54 = r010;
        goto L22
    L21:
        r54 = r010 - 1;
        goto L22
    L26:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L104:
        return null;
    L103:
        return null;
    }

    public int m(int r52, X0.h r6) {
        M0.G r02 = (M0.G) this.f2023d;
        if (r02 == null) goto L21;
        int r03 = r02.h(r52);
        M0.G r32 = (M0.G) this.f2023d;
        if (r32 != null) goto L7;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L7:
        if (r6 == r32.i(r03)) goto L14;
        M0.G r62 = (M0.G) this.f2023d;
        if (r62 != null) goto L23;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L23:
        return r62.h(r52);
    L14:
        if (((M0.G) this.f2023d) != null) goto L16;
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    L16:
        return r6.d(r52, false) - 1;
    L21:
        kotlin.jvm.internal.l.l("layoutResult");
        throw null;
    }

    public void n(String r22) {
        switch(this.f2022c) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        this.f2008a = r22;
        BreakIterator r02 = (BreakIterator) this.f2023d;
        if (r02 == null) goto L8;
        r02.setText(r22);
        return;
    L8:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    L10:
        this.f2008a = r22;
        BreakIterator r03 = (BreakIterator) this.f2023d;
        if (r03 == null) goto L14;
        r03.setText(r22);
        return;
    L14:
        kotlin.jvm.internal.l.l("impl");
        throw null;
    }

    public boolean o(int r22) {
        if (r22 > 0) goto L4;
    L10:
        return false;
    L4:
        if (p(r22 - 1) == false) goto L10;
        if (r22 != i().length()) goto L8;
    L9:
        return true;
    L8:
        if (p(r22) == true) goto L10;
        goto L9
    }

    public boolean p(int r22) {
        if (r22 >= 0) goto L4;
        return false;
    L4:
        if (r22 < i().length()) goto L6;
        return false;
    L6:
        return Character.isLetterOrDigit(i().codePointAt(r22));
    }
}
