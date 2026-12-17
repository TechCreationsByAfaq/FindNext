package com.google.android.play.core.integrity;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class j implements k {
    public j() {
    }

    @Override // com.google.android.play.core.integrity.k
    public final com.google.android.gms.common.api.j a(Bundle r32) {
        int r33 = r32.getInt("error");
        if (r33 != 0) goto L6;
        return null;
    L6:
        return new StandardIntegrityException(r33, null);
    }
}
