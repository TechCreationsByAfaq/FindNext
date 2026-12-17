package K5;

import A.AbstractC0028w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public abstract class g extends v0.c {
    public static String b0(String r9) {
        kotlin.jvm.internal.l.g(r9, "<this>");
        List r12 = J5.k.b0(new J5.l(r9, 2));
        ArrayList r22 = new ArrayList();
        Iterator r32 = r12.iterator();
    L4:
        if (r32.hasNext() == false) goto L8;
        Object r42 = r32.next();
        if (f.t0((String) r42) == true) goto L4;
        r22.add(r42);
        goto L4
    L8:
        ArrayList r33 = new ArrayList(AbstractC1547m.i0(r22));
        Iterator r23 = r22.iterator();
    L9:
        int r52 = 0;
        if (r23.hasNext() == false) goto L22;
        String r43 = (String) r23.next();
        int r6 = r43.length();
    L13:
        if (r52 >= r6) goto L18;
        if (AbstractC1693g.K(r43.charAt(r52)) == false) goto L19;
        r52 = r52 + 1;
    L19:
        if (r52 != (-1)) goto L21;
        r52 = r43.length();
    L21:
        r33.add(Integer.valueOf(r52));
        goto L9
    L18:
        r52 = -1;
        goto L19
    L22:
        Iterator r24 = r33.iterator();
        if (r24.hasNext() == true) goto L25;
        Comparable r34 = null;
    L31:
        Integer r35 = (Integer) r34;
        if (r35 == null) goto L34;
        int r25 = r35.intValue();
    L35:
        int r92 = r9.length();
        r12.size();
        int r36 = AbstractC1546l.d0(r12);
        ArrayList r62 = new ArrayList();
        Iterator r13 = r12.iterator();
    L37:
        if (r13.hasNext() == false) goto L60;
        Object r7 = r13.next();
        int r8 = r52 + 1;
        if (r52 < 0) goto L58;
        String r72 = (String) r7;
        if (r52 == 0) goto L44;
        if (r52 == r36) goto L44;
    L46:
        kotlin.jvm.internal.l.g(r72, "<this>");
        if (r25 < 0) goto L57;
        int r53 = r72.length();
        if (r25 > r53) goto L52;
        r53 = r25;
    L52:
        String r54 = r72.substring(r53);
        kotlin.jvm.internal.l.f(r54, "substring(...)");
    L53:
        if (r54 == null) goto L55;
        r62.add(r54);
    L55:
        r52 = r8;
        goto L37
    L57:
        throw new IllegalArgumentException(AbstractC0028w.o("Requested character count ", r25, " is less than zero.").toString());
    L44:
        if (f.t0(r72) == false) goto L46;
        r54 = null;
        goto L53
    L58:
        AbstractC1546l.h0();
        throw null;
    L60:
        StringBuilder r02 = new StringBuilder(r92);
        AbstractC1545k.y0(r62, r02, null, 124);
        return r02.toString();
    L34:
        r25 = 0;
        goto L35
    L25:
        r34 = (Comparable) r24.next();
    L27:
        if (r24.hasNext() == false) goto L31;
        Comparable r63 = (Comparable) r24.next();
        if (r34.compareTo(r63) <= 0) goto L27;
        r34 = r63;
        goto L27
    }

    public static String c0(String r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if (f.t0("|") == true) goto L39;
        List r13 = J5.k.b0(new J5.l(r12, 2));
        int r122 = r12.length();
        r13.size();
        int r22 = AbstractC1546l.d0(r13);
        ArrayList r32 = new ArrayList();
        Iterator r14 = r13.iterator();
        int r52 = 0;
    L5:
        String r7 = null;
        if (r14.hasNext() == false) goto L36;
        Object r6 = r14.next();
        int r8 = r52 + 1;
        if (r52 < 0) goto L34;
        String r62 = (String) r6;
        if (r52 == 0) goto L13;
        if (r52 == r22) goto L13;
    L15:
        int r53 = r62.length();
        int r9 = 0;
    L17:
        if (r9 >= r53) goto L22;
        if (AbstractC1693g.K(r62.charAt(r9)) == false) goto L23;
        r9 = r9 + 1;
    L23:
        if (r9 != (-1)) goto L26;
    L28:
        if (r7 != null) goto L31;
        r7 = r62;
    L31:
        if (r7 == null) goto L33;
        r32.add(r7);
    L33:
        r52 = r8;
        goto L5
    L26:
        if (m.h0(r62, "|", r9, false) == false) goto L28;
        r7 = r62.substring("|".length() + r9);
        kotlin.jvm.internal.l.f(r7, "substring(...)");
        goto L28
    L22:
        r9 = -1;
    L13:
        if (f.t0(r62) == false) goto L15;
    L34:
        AbstractC1546l.h0();
        throw null;
    L36:
        StringBuilder r02 = new StringBuilder(r122);
        AbstractC1545k.y0(r32, r02, null, 124);
        return r02.toString();
    L39:
        throw new IllegalArgumentException("marginPrefix must be non-blank string.");
    }
}
