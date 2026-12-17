package f;

import c.C0755k;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class h extends AbstractC1102c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0755k f11879a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11880b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1693g f11881c;

    public h(C0755k r12, String r22, AbstractC1693g r32) {
        this.f11879a = r12;
        this.f11880b = r22;
        this.f11881c = r32;
    }

    @Override // f.AbstractC1102c
    public final void a(Object r6) {
        C0755k r02 = this.f11879a;
        LinkedHashMap r12 = r02.f9591b;
        String r22 = this.f11880b;
        Object r13 = r12.get(r22);
        AbstractC1693g r32 = this.f11881c;
        if (r13 == null) goto L11;
        int r14 = ((Number) r13).intValue();
        ArrayList r42 = r02.f9593d;
        r42.add(r22);
        r02.b(r14, r32, r6);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        r42.remove(r22);
        throw e;
    L11:
        throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + r32 + " and input " + r6 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
    }

    public final void b() {
        this.f11879a.e(this.f11880b);
    }
}
