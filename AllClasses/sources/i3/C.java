package i3;

import a.AbstractC0552a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzacq;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* loaded from: classes.dex */
public final class C extends AbstractC0552a {

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f12541w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ l f12542x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ C1203d f12543y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f12544z;

    public C(FirebaseAuth r12, boolean r22, l r32, C1203d r42) {
        this.f12541w = r22;
        this.f12542x = r32;
        this.f12543y = r42;
        Objects.requireNonNull(r12);
        this.f12544z = r12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [i3.g, j3.s] */
    @Override // a.AbstractC0552a
    public final Task Z(String r9) {
        if (TextUtils.isEmpty(r9) == false) goto L5;
        Log.i("FirebaseAuth", "Email link login/reauth with empty reCAPTCHA token");
    L6:
        C1203d r52 = this.f12543y;
        boolean r02 = this.f12541w;
        FirebaseAuth r12 = this.f12544z;
        if (r02 == false) goto L10;
        zzacq r22 = r12.f10656e;
        l r42 = this.f12542x;
        com.google.android.gms.common.internal.I.g(r42);
        ?? r7 = new C1206g(r12, 0);
        return r22.zzb(r12.f10652a, r42, r52, r9, r7);
    L10:
        zzacq r03 = r12.f10656e;
        C1205f r23 = new C1205f(r12);
        return r03.zza(r12.f10652a, r52, r9, r23);
    L5:
        Log.i("FirebaseAuth", "Got reCAPTCHA token for login/reauth with email link");
        goto L6
    }
}
