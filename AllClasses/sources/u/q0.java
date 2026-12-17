package u;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.InterfaceC0862w;
import com.google.android.gms.common.internal.C0887w;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.TaskCompletionSource;
import l0.C1278f;
import z2.C1986a;
import z2.C1988c;

/* loaded from: classes.dex */
public final class q0 implements InterfaceC1765s, InterfaceC0862w {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15815a;

    public /* synthetic */ q0(Object r12) {
        this.f15815a = r12;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0862w
    public void accept(Object r32, Object r42) {
        C1986a r33 = (C1986a) ((C1988c) r32).getService();
        Parcel r02 = r33.zaa();
        zac.zac(r02, (C0887w) this.f15815a);
        r33.zad(1, r02);
        ((TaskCompletionSource) r42).setResult(null);
    }

    @Override // u.InterfaceC1765s
    public InterfaceC1744C get(int r12) {
        return (InterfaceC1744C) this.f15815a;
    }

    public q0(Uri r32, ClipDescription r42, Uri r52) {
        if (Build.VERSION.SDK_INT < 25) goto L5;
        this.f15815a = new w1.f(r32, r42, r52);
        return;
    L5:
        this.f15815a = new C1278f(r32, r42, r52);
    }
}
