package i3;

import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* renamed from: i3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1205f implements j3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f12587a;

    public C1205f(FirebaseAuth r12) {
        Objects.requireNonNull(r12);
        this.f12587a = r12;
    }

    @Override // j3.u
    public final void a(zzahv r42, l r52) {
        com.google.android.gms.common.internal.I.g(r42);
        com.google.android.gms.common.internal.I.g(r52);
        ((j3.e) r52).f12732a = r42;
        FirebaseAuth r02 = this.f12587a;
        r02.getClass();
        FirebaseAuth.h(r02, r52, r42, true, false);
    }
}
