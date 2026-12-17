package f5;

import e5.f2;
import h5.C1145b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class x {
    static {
        Logger.getLogger(x.class.getName());
    }

    public static byte[][] a(ArrayList r14) {
        int r02 = r14.size() * 2;
        byte[][] r12 = new byte[r02][];
        Iterator r142 = r14.iterator();
        int r32 = 0;
    L4:
        if (r142.hasNext() == false) goto L6;
        C1145b r42 = (C1145b) r142.next();
        int r52 = r32 + 1;
        r12[r32] = r42.f12259a.k();
        r32 = r32 + 2;
        r12[r52] = r42.f12260b.k();
        goto L4
    L6:
        Logger r143 = f2.f11668a;
        int r144 = 0;
    L7:
        if (r144 >= r02) goto L50;
        byte[] r33 = r12[r144];
        int r43 = r144 + 1;
        byte[] r53 = r12[r43];
        byte[] r6 = f2.f11669b;
        if (f2.a(r33, r6) == false) goto L36;
        int r34 = 0;
    L12:
        if (r34 >= r53.length) goto L35;
        if (r53[r34] == 44) goto L15;
        r34 = r34 + 1;
        goto L12
    L15:
        ArrayList r35 = new ArrayList(r02 + 10);
        int r44 = 0;
    L16:
        if (r44 >= r144) goto L18;
        r35.add(r12[r44]);
        r44 = r44 + 1;
    L18:
        if (r144 >= r02) goto L37;
        byte[] r45 = r12[r144];
        byte[] r54 = r12[r144 + 1];
        if (f2.a(r45, r6) == true) goto L22;
        r35.add(r45);
        r35.add(r54);
    L32:
        r144 = r144 + 2;
        goto L18
    L22:
        int r7 = 0;
        int r9 = 0;
    L24:
        if (r7 > r54.length) goto L32;
        if (r7 != r54.length) goto L28;
    L30:
        byte[] r92 = Z2.e.f7619c.a(new String(r54, r9, r7 - r9, X2.b.f7292a));
        r35.add(r45);
        r35.add(r92);
        r9 = r7 + 1;
    L31:
        r7 = r7 + 1;
        goto L24
    L28:
        if (r54[r7] == 44) goto L30;
    L37:
        return (byte[][]) r35.toArray(new byte[0][]);
    L35:
        r12[r43] = Z2.e.f7619c.a(new String(r53, X2.b.f7292a));
    L36:
        r144 = r144 + 2;
        goto L7
    L50:
        return r12;
    }
}
