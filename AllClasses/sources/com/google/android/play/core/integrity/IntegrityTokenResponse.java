package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public abstract class IntegrityTokenResponse {
    public IntegrityTokenResponse() {
    }

    public abstract Task<Integer> showDialog(Activity r12, int r22);

    public abstract String token();
}
