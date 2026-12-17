package org.chromium.net;

import java.util.Comparator;
import org.chromium.net.CronetEngine;

/* loaded from: classes.dex */
public final class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object r32, Object r42) {
        CronetProvider r33 = (CronetProvider) r32;
        CronetProvider r43 = (CronetProvider) r42;
        if (CronetProvider.PROVIDER_NAME_FALLBACK.equals(r33.getName()) == false) goto L6;
        return 1;
    L6:
        if (CronetProvider.PROVIDER_NAME_FALLBACK.equals(r43.getName()) == false) goto L9;
        return -1;
    L9:
        return -CronetEngine.Builder.compareVersions(r33.getVersion(), r43.getVersion());
    }
}
