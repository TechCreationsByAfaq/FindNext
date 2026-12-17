package i3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* renamed from: i3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1206g implements j3.i, j3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12588a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f12589b;

    public C1206g(FirebaseAuth r12, int r22) {
        this.f12588a = r22;
        switch(r22) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        Objects.requireNonNull(r12);
        this.f12589b = r12;
        return;
    L6:
        Objects.requireNonNull(r12);
        this.f12589b = r12;
    }

    @Override // j3.u
    public final void a(zzahv r32, l r42) {
        switch(this.f12588a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        FirebaseAuth r02 = this.f12589b;
        r02.getClass();
        FirebaseAuth.h(r02, r42, r32, true, true);
        return;
    L6:
        com.google.android.gms.common.internal.I.g(r32);
        com.google.android.gms.common.internal.I.g(r42);
        ((j3.e) r42).f12732a = r32;
        FirebaseAuth r03 = this.f12589b;
        r03.getClass();
        FirebaseAuth.h(r03, r42, r32, true, true);
    }

    @Override // j3.i
    public final void zza(Status r22) {
        switch(this.f12588a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        int r23 = r22.f10163a;
        if (r23 != 17011) goto L7;
    L10:
        this.f12589b.f();
        return;
    L7:
        if (r23 == 17021) goto L10;
        if (r23 == 17005) goto L10;
        return;
    L12:
        int r24 = r22.f10163a;
        if (r24 != 17011) goto L15;
    L20:
        this.f12589b.f();
        return;
    L15:
        if (r24 == 17021) goto L20;
        if (r24 == 17005) goto L20;
        if (r24 == 17091) goto L20;
    }
}
