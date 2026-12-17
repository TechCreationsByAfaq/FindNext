package i3;

import a.AbstractC0552a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzacq;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* loaded from: classes.dex */
public final class I extends AbstractC0552a {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ String f12561A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f12562B;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ String f12563w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f12564x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ l f12565y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ String f12566z;

    public I(FirebaseAuth r12, String r22, boolean r32, l r42, String r52, String r6) {
        this.f12563w = r22;
        this.f12564x = r32;
        this.f12565y = r42;
        this.f12566z = r52;
        this.f12561A = r6;
        Objects.requireNonNull(r12);
        this.f12562B = r12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [i3.g, j3.s] */
    @Override // a.AbstractC0552a
    public final Task Z(String r11) {
        boolean r02 = TextUtils.isEmpty(r11);
        String r12 = this.f12563w;
        if (r02 == false) goto L5;
        Log.i("FirebaseAuth", "Logging in as " + r12 + " with empty reCAPTCHA token");
    L6:
        boolean r03 = this.f12564x;
        FirebaseAuth r13 = this.f12562B;
        if (r03 == false) goto L10;
        zzacq r22 = r13.f10656e;
        l r42 = this.f12565y;
        com.google.android.gms.common.internal.I.g(r42);
        ?? r9 = new C1206g(r13, 0);
        return r22.zzb(r13.f10652a, r42, this.f12563w, this.f12566z, this.f12561A, r11, r9);
    L10:
        zzacq r04 = r13.f10656e;
        C1205f r6 = new C1205f(r13);
        return r04.zzb(r13.f10652a, this.f12563w, this.f12566z, this.f12561A, r11, r6);
    L5:
        Log.i("FirebaseAuth", "Got reCAPTCHA token for login with email " + r12);
        goto L6
    }
}
