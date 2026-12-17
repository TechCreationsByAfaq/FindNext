package B3;

import android.content.Intent;
import android.content.IntentSender;
import c.C0755k;
import com.google.protobuf.AbstractC0891a;
import f.C1104e;
import f.InterfaceC1101b;
import java.io.Serializable;

/* renamed from: B3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0080e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f607b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f608c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f609d;

    public /* synthetic */ RunnableC0080e(Object r12, int r22, int r32, Object r42) {
        this.f606a = r32;
        this.f608c = r12;
        this.f607b = r22;
        this.f609d = r42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r22 = this.f607b;
        Object r32 = this.f608c;
        Object r42 = this.f609d;
        switch(this.f606a) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((C0755k) r32).a(r22, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) r42));
        return;
    L6:
        Serializable r02 = (Serializable) ((x2.i) r42).f16851b;
        C0755k r33 = (C0755k) r32;
        String r12 = (String) r33.f9590a.get(Integer.valueOf(r22));
        if (r12 == null) goto L28;
        C1104e r23 = (C1104e) r33.f9594e.get(r12);
        if (r23 == null) goto L12;
        InterfaceC1101b r43 = r23.f11874a;
    L13:
        if (r43 != null) goto L15;
        r33.g.remove(r12);
        r33.f9595f.put(r12, r02);
        return;
    L15:
        InterfaceC1101b r24 = r23.f11874a;
        if (r33.f9593d.remove(r12) == false) goto L27;
        r24.f(r02);
        return;
    L27:
        return;
    L12:
        r43 = null;
        goto L13
    L28:
        return;
    L19:
        ((U1.a) r32).f6995b.c(r22, (Serializable) r42);
        return;
    L21:
        AbstractC0082g r34 = (AbstractC0082g) ((B.K) r32).f296d;
        AbstractC0891a r44 = (AbstractC0891a) r42;
        I2.b.z(1, r34.getClass().getSimpleName(), "(%x) Stream received (%s): %s", new Object[]{Integer.valueOf(System.identityHashCode(r34)), Integer.valueOf(r22), r44});
        if (r22 != 1) goto L24;
        r34.e(r44);
        return;
    L24:
        r34.f(r44);
    }
}
