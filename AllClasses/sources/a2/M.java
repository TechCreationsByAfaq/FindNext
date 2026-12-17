package a2;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7886a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7887b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7888c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7890e;

    public /* synthetic */ M(Q5.c r22, S.X r32, S.X r42, B5.c r52) {
        this.f7886a = 2;
        this.f7889d = r22;
        this.f7887b = r32;
        this.f7888c = r42;
        this.f7890e = r52;
    }

    @Override // B5.a
    public final Object invoke() {
        C1514n r22 = C1514n.f14137a;
        Object r32 = this.f7890e;
        Object r42 = this.f7889d;
        Object r52 = this.f7888c;
        Object r6 = this.f7887b;
        switch(this.f7886a) {
            case 0: goto L23;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        ((S.X) r52).setValue(((C0598l) r6).f8398a);
        T3.A.e((S.X) r42, (S.X) r32, P1.f7948p);
        return r22;
    L6:
        T3.A.f((P1) r6, (B5.c) r52, (S.X) r42, (S.X) r32, c3.f8215b);
        return r22;
    L8:
        S.X r43 = (S.X) r42;
        r43.setValue((String) ((S.X) r52).getValue());
        SharedPreferences r62 = (SharedPreferences) r6;
        r62.edit().putString("language", (String) r43.getValue()).apply();
        if (r62.contains("name") == false) goto L11;
        EnumC0643w1 r02 = EnumC0643w1.f8655e;
    L12:
        ((S.X) r32).setValue(r02);
        return r22;
    L11:
        r02 = EnumC0643w1.f8653c;
        goto L12
    L14:
        O5.S r7 = AbstractC0619q0.f8512a;
        S.X r63 = (S.X) r6;
        r63.setValue(Boolean.TRUE);
        S.X r53 = (S.X) r52;
        r53.setValue(null);
        L5.F.x((Q5.c) r42, null, new C0595k0((B5.c) r32, r53, r63, null), 3);
        return r22;
    L16:
        Context r54 = (Context) r52;
        String r44 = (String) r42;
        S.X r33 = (S.X) r32;
        r33.setValue(null);
        Intent r03 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + ((String) r6))).setPackage(com.google.android.gms.common.d.GOOGLE_PLAY_STORE_PACKAGE);
        kotlin.jvm.internal.l.f(r03, "setPackage(...)");
        r54.startActivity(r03);     // Catch: ActivityNotFoundException -> L19
    L22:
        return r22;
    L19:
        r54.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(r44)));     // Catch: ActivityNotFoundException -> L21
    L21:
        r33.setValue("Google Play could not be opened.");
        goto L22
    L23:
        String r64 = (String) r6;
        if (r64 == null) goto L29;
        ((ClipboardManager) ((Context) r52).getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("FindNext location", r64));
        if (Build.VERSION.SDK_INT >= 33) goto L29;
        L5.F.x((Q5.c) r42, null, new P((P.W0) r32, null), 3);
    L29:
        return r22;
    }

    public /* synthetic */ M(Object r12, Object r22, Object r32, Object r42, int r52) {
        this.f7886a = r52;
        this.f7887b = r12;
        this.f7888c = r22;
        this.f7889d = r32;
        this.f7890e = r42;
    }
}
