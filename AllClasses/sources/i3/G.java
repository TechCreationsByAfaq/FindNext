package i3;

import a.AbstractC0552a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzacq;
import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public final class G extends AbstractC0552a {

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ l f12556w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ C1203d f12557x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ j3.d f12558y;

    public G(j3.d r12, l r22, C1203d r32) {
        this.f12556w = r22;
        this.f12557x = r32;
        this.f12558y = r12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [i3.g, j3.s] */
    @Override // a.AbstractC0552a
    public final Task Z(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        Log.i("FirebaseAuth", "Linking email account with empty reCAPTCHA token");
    L6:
        j3.d r02 = this.f12558y;
        zzacq r12 = r02.f10656e;
        ?? r6 = new C1206g(r02, 0);
        l r32 = this.f12556w;
        C1203d r42 = this.f12557x;
        return r12.zza(r02.f10652a, r32, r42, r8, r6);
    L5:
        Log.i("FirebaseAuth", "Got reCAPTCHA token for linking email account");
        goto L6
    }
}
