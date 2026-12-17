package C2;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class h extends zab implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f900a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f901b;

    public h(int r12, TaskCompletionSource r22) {
        this.f900a = r12;
        this.f901b = r22;
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // C2.d
    public void a(Status r22, B2.a r32) {
        switch(this.f900a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        K2.h.T(r22, r32, this.f901b);
        return;
    L5:
        throw new UnsupportedOperationException();
    }

    @Override // C2.d
    public void d(Status r22, B2.c r32) {
        switch(this.f900a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        K2.h.T(r22, r32, this.f901b);
        return;
    L5:
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int r12, Parcel r22, Parcel r32, int r42) {
        if (r12 != 1) goto L5;
        Status r13 = (Status) zac.zaa(r22, Status.CREATOR);
        B2.a r43 = (B2.a) zac.zaa(r22, B2.a.CREATOR);
        zac.zab(r22);
        a(r13, r43);
    L18:
        return true;
    L5:
        if (r12 != 2) goto L7;
        Status r14 = (Status) zac.zaa(r22, Status.CREATOR);
        B2.c r44 = (B2.c) zac.zaa(r22, B2.c.CREATOR);
        zac.zab(r22);
        d(r14, r44);
        goto L18
    L7:
        if (r12 != 3) goto L9;
        Status r15 = (Status) zac.zaa(r22, Status.CREATOR);
        B2.b r16 = (B2.b) zac.zaa(r22, B2.b.CREATOR);
        zac.zab(r22);
        throw new UnsupportedOperationException();
    L9:
        if (r12 == 4) goto L12;
        return false;
    L12:
        Status r17 = (Status) zac.zaa(r22, Status.CREATOR);
        zac.zab(r22);
        throw new UnsupportedOperationException();
    }
}
