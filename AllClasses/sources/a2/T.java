package a2;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class T implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8041a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8042b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8043c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8044d;

    public /* synthetic */ T(Context r22, String r32, S.X r42) {
        this.f8041a = 1;
        this.f8042b = r22;
        this.f8043c = r32;
        this.f8044d = r42;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f8041a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((ClipboardManager) this.f8042b.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("FindNext invite", this.f8043c));
        this.f8044d.setValue("Invite code copied.");
        return C1514n.f14137a;
    L6:
        Context r02 = this.f8042b;
        S.X r22 = this.f8044d;
        r22.setValue(null);
        Intent r12 = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", "FindNext\n" + this.f8043c);
        kotlin.jvm.internal.l.f(r12, "putExtra(...)");
        r02.startActivity(Intent.createChooser(r12, "Share FindNext"));     // Catch: ActivityNotFoundException -> L9
    L11:
        return C1514n.f14137a;
    L9:
        r22.setValue("No sharing app is available.");
        goto L11
    }

    public /* synthetic */ T(String r22, Context r32, S.X r42) {
        this.f8041a = 0;
        this.f8043c = r22;
        this.f8042b = r32;
        this.f8044d = r42;
    }
}
