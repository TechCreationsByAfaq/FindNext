package com.google.android.gms.common;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements SuccessContinuation {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j f10453b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ j f10454c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10455a;

    static {
        f10453b = new j(0);
        f10454c = new j(1);
    }

    public /* synthetic */ j(int r12) {
        this.f10455a = r12;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object r32) {
        int r12 = this.f10455a;
        Map r33 = (Map) r32;
        int r34 = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        switch(r12) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return Tasks.forResult(null);
    L7:
        return Tasks.forResult(null);
    }
}
