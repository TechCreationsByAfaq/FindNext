package a2;

import android.content.Context;
import android.content.Intent;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7903b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f7904c;

    public /* synthetic */ N(Context r12, int r22, String r32) {
        this.f7902a = r22;
        this.f7903b = r32;
        this.f7904c = r12;
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f7902a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        Intent r02 = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", "Join my family in FindNext. Open Join Family and enter this code:\n" + this.f7903b);
        kotlin.jvm.internal.l.f(r02, "putExtra(...)");
        this.f7904c.startActivity(Intent.createChooser(r02, "Share invitation"));
        return C1514n.f14137a;
    L6:
        String r03 = this.f7903b;
        if (r03 == null) goto L11;
        Intent r04 = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", r03);
        kotlin.jvm.internal.l.f(r04, "putExtra(...)");
        this.f7904c.startActivity(Intent.createChooser(r04, "Share location"));
    L11:
        return C1514n.f14137a;
    }
}
