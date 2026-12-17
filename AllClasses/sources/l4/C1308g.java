package l4;

import android.util.Pair;

/* renamed from: l4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1308g extends Pair {
    @Override // android.util.Pair
    public final boolean equals(Object r32) {
        if ((r32 instanceof C1308g) == false) goto L14;
        C1308g r33 = (C1308g) r32;
        if (((Integer) ((Pair) this).first).equals(((Pair) r33).first) == false) goto L9;
        if (((Integer) ((Pair) this).second).equals(((Pair) r33).second) == false) goto L9;
        return true;
    L9:
        if (((Integer) ((Pair) this).first).equals(((Pair) r33).second) == true) goto L11;
        return false;
    L11:
        if (((Integer) ((Pair) this).second).equals(((Pair) r33).first) == false) goto L18;
        return true;
    L18:
        return false;
    L14:
        return false;
    }
}
