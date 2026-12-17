package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
public class IntegrityManagerFactory {
    private IntegrityManagerFactory() {
    }

    public static IntegrityManager create(Context r02) {
        return z.a(r02).a();
    }

    public static StandardIntegrityManager createStandard(Context r02) {
        return ax.a(r02).a();
    }
}
