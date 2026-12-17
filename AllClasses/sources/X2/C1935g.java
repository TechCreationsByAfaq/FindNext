package x2;

import android.os.Parcel;
import com.google.android.gms.common.api.InterfaceC0839b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0845e;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.v;
import com.google.android.gms.internal.p000authapi.zbc;
import q2.AbstractC1571b;

/* renamed from: x2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1935g extends AbstractC0845e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16847a;

    public C1935g(p r12, int r22) {
        this.f16847a = r22;
        super(AbstractC1571b.f14950b, r12);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ v createFailedResult(Status r22) {
        int r02 = this.f16847a;
        return r22;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0845e
    public final void doExecute(InterfaceC0839b r42) {
        switch(this.f16847a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C1933e r43 = (C1933e) r42;
        k r02 = (k) r43.getService();
        BinderC1934f r12 = new BinderC1934f(this, 1);
        Parcel r22 = r02.zba();
        zbc.zbd(r22, r12);
        zbc.zbc(r22, r43.f16844a);
        r02.zbb(103, r22);
        return;
    L6:
        C1933e r44 = (C1933e) r42;
        k r03 = (k) r44.getService();
        BinderC1934f r13 = new BinderC1934f(this, 0);
        Parcel r23 = r03.zba();
        zbc.zbd(r23, r13);
        zbc.zbc(r23, r44.f16844a);
        r03.zbb(102, r23);
    }
}
