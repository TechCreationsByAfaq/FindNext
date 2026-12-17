package y1;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import t2.g;

/* renamed from: y1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1959d extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17049a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f17050b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17051c;

    public /* synthetic */ C1959d(HiddenActivity r12, int r22, int r32) {
        this.f17049a = r32;
        this.f17050b = r12;
        this.f17051c = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        switch(this.f17049a) {
            case 0: goto L25;
            case 1: goto L18;
            case 2: goto L11;
            default: goto L4;
        };
    L4:
        HiddenActivity r02 = this.f17050b;
        PendingIntent r102 = (PendingIntent) r10;
        r02.f9150b = true;     // Catch: IntentSender.SendIntentException -> L7
        r02.startIntentSenderForResult(r102.getIntentSender(), this.f17051c, null, 0, 0, 0, null);     // Catch: IntentSender.SendIntentException -> L7
    L10:
        return C1514n.f14137a;
    L7:
        e = move-exception;
        ResultReceiver r12 = r02.f9149a;
        l.d(r12);
        r02.a(r12, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e.getMessage());
        goto L10
    L11:
        HiddenActivity r8 = this.f17050b;
        PendingIntent r103 = (PendingIntent) r10;
        l.g(r103, "result");
        r8.f9150b = true;     // Catch: IntentSender.SendIntentException -> L14
        r8.startIntentSenderForResult(r103.getIntentSender(), this.f17051c, null, 0, 0, 0, null);     // Catch: IntentSender.SendIntentException -> L14
    L17:
        return C1514n.f14137a;
    L14:
        e = move-exception;
        ResultReceiver r03 = r8.f9149a;
        l.d(r03);
        r8.a(r03, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e.getMessage());
        goto L17
    L18:
        HiddenActivity r82 = this.f17050b;
        t2.m r104 = (t2.m) r10;
        r82.f9150b = true;     // Catch: IntentSender.SendIntentException -> L21
        r82.startIntentSenderForResult(r104.f15522a.getIntentSender(), this.f17051c, null, 0, 0, 0, null);     // Catch: IntentSender.SendIntentException -> L21
    L24:
        return C1514n.f14137a;
    L21:
        e = move-exception;
        ResultReceiver r04 = r82.f9149a;
        l.d(r04);
        r82.a(r04, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e.getMessage());
        goto L24
    L25:
        HiddenActivity r83 = this.f17050b;
        g r105 = (g) r10;
        r83.f9150b = true;     // Catch: IntentSender.SendIntentException -> L28
        r83.startIntentSenderForResult(r105.f15510a.getIntentSender(), this.f17051c, null, 0, 0, 0, null);     // Catch: IntentSender.SendIntentException -> L28
    L31:
        return C1514n.f14137a;
    L28:
        e = move-exception;
        ResultReceiver r05 = r83.f9149a;
        l.d(r05);
        r83.a(r05, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e.getMessage());
        goto L31
    }
}
