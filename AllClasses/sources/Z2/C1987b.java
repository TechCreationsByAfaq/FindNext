package z2;

import C2.g;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.api.internal.B;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.internal.C0887w;
import com.google.android.gms.common.internal.InterfaceC0888x;
import com.google.android.gms.internal.base.zaf;
import com.google.android.gms.tasks.Task;
import u.q0;

/* renamed from: z2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1987b extends m implements InterfaceC0888x {

    /* renamed from: a, reason: collision with root package name */
    public static final i f17134a = null;

    static {
        h r02 = new h();
        f17134a = new i("ClientTelemetry.API", new g(8), r02);
    }

    public final Task c(C0887w r52) {
        A r02 = B.a();
        r02.f10172c = new com.google.android.gms.common.c[]{zaf.zaa};
        r02.f10171b = false;
        r02.f10170a = new q0(r52);
        return doBestEffortWrite(r02.a());
    }
}
