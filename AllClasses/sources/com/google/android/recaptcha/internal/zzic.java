package com.google.android.recaptcha.internal;

import java.net.ConnectException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzic implements zzih {
    public zzic() {
    }

    private static final boolean zzb(int r22) {
        new Socket("localhost", r22).close();     // Catch: ConnectException -> L4
        return true;
    L4:
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final /* synthetic */ Object cs(Object[] r12) {
        return zzie.zza(this, r12);
    }

    @Override // com.google.android.recaptcha.internal.zzih
    public final Object zza(Object... r8) {
        int r12 = r8.length;
        ArrayList r02 = new ArrayList(r12);
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L12;
        Object r32 = r8[r22];
        if (true == (r32 instanceof Integer)) goto L7;
        r32 = null;
    L7:
        Integer r33 = (Integer) r32;
        if (r33 == null) goto L11;
        r02.add(Integer.valueOf(r33.intValue()));
        r22 = r22 + 1;
        goto L3
    L11:
        throw new zzce(4, 5, null);
    L12:
        ArrayList r82 = new ArrayList();
        Iterator r03 = r02.iterator();
    L14:
        if (r03.hasNext() == false) goto L18;
        int r13 = ((Number) r03.next()).intValue();
        if (zzb(r13) == false) goto L14;
        r82.add(Integer.valueOf(r13));
        goto L14
    L18:
        return r82;
    }
}
