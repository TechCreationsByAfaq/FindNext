package x2;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbb;
import com.google.android.gms.internal.p000authapi.zbc;

/* renamed from: x2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1934f extends zbb implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16845a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1935g f16846b;

    public BinderC1934f(C1935g r12, int r22) {
        this.f16845a = r22;
        this.f16846b = r12;
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // x2.j
    public void f(Status r22) {
        switch(this.f16845a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        this.f16846b.setResult(r22);
        return;
    L5:
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int r12, Parcel r22, Parcel r32, int r42) {
        switch(r12) {
            case 101: goto L9;
            case 102: goto L6;
            case 103: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        Status r13 = (Status) zbc.zba(r22, Status.CREATOR);
        zbc.zbb(r22);
        f(r13);
    L7:
        r32.writeNoException();
        return true;
    L6:
        Status r14 = (Status) zbc.zba(r22, Status.CREATOR);
        zbc.zbb(r22);
        zbc(r14);
        goto L7
    L9:
        GoogleSignInAccount r15 = (GoogleSignInAccount) zbc.zba(r22, GoogleSignInAccount.CREATOR);
        Status r16 = (Status) zbc.zba(r22, Status.CREATOR);
        zbc.zbb(r22);
        throw new UnsupportedOperationException();
    }

    @Override // x2.j
    public void zbc(Status r22) {
        switch(this.f16845a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        this.f16846b.setResult(r22);
        return;
    L5:
        throw new UnsupportedOperationException();
    }
}
