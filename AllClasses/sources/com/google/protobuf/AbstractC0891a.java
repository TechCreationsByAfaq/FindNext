package com.google.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0891a {
    protected int memoizedHashCode;

    public static void b(List r52, List r6) {
        Charset r02 = K.f10723a;
        r52.getClass();
        if ((r52 instanceof Q) == false) goto L19;
        List r53 = ((Q) r52).b();
        Q r03 = (Q) r6;
        int r62 = r6.size();
        Iterator r54 = r53.iterator();
    L6:
        if (r54.hasNext() == false) goto L47;
        Object r32 = r54.next();
        if (r32 == null) goto L9;
        if ((r32 instanceof AbstractC0911k) == true) goto L16;
        r03.add((String) r32);
        goto L6
    L16:
        r03.g((AbstractC0911k) r32);
        goto L6
    L9:
        String r55 = "Element at index " + (r03.size() - r62) + " is null.";
        int r12 = r03.size() - 1;
    L10:
        if (r12 < r62) goto L13;
        r03.remove(r12);
        r12 = r12 - 1;
        goto L10
    L13:
        throw new NullPointerException(r55);
    L47:
        return;
    L19:
        if ((r52 instanceof InterfaceC0914l0) == false) goto L22;
        r6.addAll(r52);
        return;
    L22:
        if ((r6 instanceof ArrayList) == false) goto L24;
        ((ArrayList) r6).ensureCapacity(r52.size() + r6.size());
    L24:
        int r04 = r6.size();
        Iterator r56 = r52.iterator();
    L26:
        if (r56.hasNext() == false) goto L48;
        Object r33 = r56.next();
        if (r33 == null) goto L29;
        r6.add(r33);
        goto L26
    L29:
        String r57 = "Element at index " + (r6.size() - r04) + " is null.";
        int r13 = r6.size() - 1;
    L30:
        if (r13 < r04) goto L33;
        r6.remove(r13);
        r13 = r13 - 1;
        goto L30
    L33:
        throw new NullPointerException(r57);
    }

    public abstract int c(InterfaceC0927s0 r12);

    public final byte[] d() {
        int r02 = ((D) this).c(null);     // Catch: IOException -> L7
        byte[] r12 = new byte[r02];     // Catch: IOException -> L7
        Logger r22 = r.f10869d;     // Catch: IOException -> L7
        C0921p r23 = new C0921p(r12, 0, r02);     // Catch: IOException -> L7
        e(r23);     // Catch: IOException -> L7
        if (r23.P0() != 0) goto L6;
        return r12;
    L6:
        throw new IllegalStateException("Did not write as much data as expected.");     // Catch: IOException -> L7
    L7:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
    }

    public abstract void e(r r12);
}
