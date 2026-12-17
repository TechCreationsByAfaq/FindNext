package N2;

import K2.h;
import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.fido.zzq;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class b extends zzq {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f4129a;

    public b(TaskCompletionSource r12) {
        this.f4129a = r12;
    }

    @Override // com.google.android.gms.internal.fido.zzr
    public final void zzb(Status r22, PendingIntent r32) {
        h.Q(r22, r32, this.f4129a);
    }
}
