package M1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import f.C1100a;
import g1.AbstractC1126h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import o5.C1507g;
import p5.AbstractC1544j;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import p5.C1554t;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class v extends AbstractC1693g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4006f;

    public /* synthetic */ v(int r12) {
        this.f4006f = r12;
    }

    @Override // s5.AbstractC1693g
    public x2.i F(Context r52, Object r6) {
        switch(this.f4006f) {
            case 1: goto L28;
            case 2: goto L11;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        String r62 = (String) r6;
        kotlin.jvm.internal.l.g(r62, "input");
        if (AbstractC1126h.checkSelfPermission(r52, r62) == 0) goto L33;
        return null;
    L33:
        return new x2.i(Boolean.TRUE, 16);
    L11:
        String[] r63 = (String[]) r6;
        kotlin.jvm.internal.l.g(r63, "input");
        if (r63.length == 0) goto L34;
        int r02 = r63.length;
        int r12 = 0;
        int r22 = 0;
    L15:
        if (r22 >= r02) goto L20;
        if (AbstractC1126h.checkSelfPermission(r52, r63[r22]) != 0) goto L19;
        r22 = r22 + 1;
        goto L15
    L19:
        return null;
    L20:
        int r53 = AbstractC1557w.X(r63.length);
        if (r53 >= 16) goto L23;
        r53 = 16;
    L23:
        LinkedHashMap r03 = new LinkedHashMap(r53);
        int r54 = r63.length;
    L24:
        if (r12 >= r54) goto L27;
        r03.put(r63[r12], Boolean.TRUE);
        r12 = r12 + 1;
        goto L24
    L27:
        return new x2.i(r03, 16);
    L34:
        return new x2.i(C1554t.f14915a, 16);
    L28:
        kotlin.jvm.internal.l.g((String[]) r6, "input");
        return null;
    L5:
        return super.F(r52, r6);
    }

    @Override // s5.AbstractC1693g
    public final Object N(Intent r6, int r7) {
        switch(this.f4006f) {
            case 0: goto L53;
            case 1: goto L46;
            case 2: goto L21;
            case 3: goto L6;
            default: goto L5;
        };
    L6:
        if (r6 == null) goto L20;
        if (r7 != (-1)) goto L20;
        int[] r62 = r6.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean r72 = false;
        if (r62 == null) goto L61;
        int r02 = r62.length;
        int r12 = 0;
    L13:
        if (r12 >= r02) goto L61;
        if (r62[r12] == 0) goto L16;
        r12 = r12 + 1;
        goto L13
    L16:
        r72 = true;
    L61:
        return Boolean.valueOf(r72);
    L20:
        return Boolean.FALSE;
    L21:
        C1554t r03 = C1554t.f14915a;
        if (r7 != (-1)) goto L63;
        if (r6 == null) goto L64;
        String[] r73 = r6.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] r63 = r6.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (r63 == null) goto L62;
        if (r73 == null) goto L65;
        ArrayList r04 = new ArrayList(r63.length);
        int r13 = r63.length;
        int r32 = 0;
    L31:
        if (r32 >= r13) goto L37;
        if (r63[r32] != 0) goto L35;
        boolean r42 = true;
    L36:
        r04.add(Boolean.valueOf(r42));
        r32 = r32 + 1;
        goto L31
    L35:
        r42 = false;
        goto L36
    L37:
        ArrayList r64 = AbstractC1544j.f0(r73);
        Iterator r74 = r64.iterator();
        Iterator r14 = r04.iterator();
        ArrayList r22 = new ArrayList(Math.min(AbstractC1547m.i0(r64), AbstractC1547m.i0(r04)));
    L39:
        if (r74.hasNext() == false) goto L44;
        if (r14.hasNext() == false) goto L44;
        r22.add(new C1507g(r74.next(), r14.next()));
    L44:
        return AbstractC1557w.c0(r22);
    L65:
        return r03;
    L62:
        return r03;
    L64:
        return r03;
    L63:
        return r03;
    L5:
        return new C1100a(r6, r7);
    L46:
        if (r7 == (-1)) goto L49;
        r6 = null;
    L49:
        if (r6 != null) goto L51;
        return null;
    L51:
        return r6.getData();
    L53:
        return new C1100a(r6, r7);
    }

    @Override // s5.AbstractC1693g
    public final Intent v(Context r52, Object r6) {
        switch(this.f4006f) {
            case 0: goto L12;
            case 1: goto L10;
            case 2: goto L8;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        Intent r62 = (Intent) r6;
        kotlin.jvm.internal.l.g(r62, "input");
        return r62;
    L6:
        String r63 = (String) r6;
        kotlin.jvm.internal.l.g(r63, "input");
        Intent r53 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{r63});
        kotlin.jvm.internal.l.f(r53, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return r53;
    L8:
        String[] r64 = (String[]) r6;
        kotlin.jvm.internal.l.g(r64, "input");
        Intent r54 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", r64);
        kotlin.jvm.internal.l.f(r54, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
        return r54;
    L10:
        String[] r65 = (String[]) r6;
        kotlin.jvm.internal.l.g(r65, "input");
        Intent r55 = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", r65).setType("*/*");
        kotlin.jvm.internal.l.f(r55, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
        return r55;
    L12:
        f.j r66 = (f.j) r6;
        Intent r56 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
        Intent r02 = r66.f11883b;
        if (r02 == null) goto L19;
        Bundle r22 = r02.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        if (r22 == null) goto L19;
        r56.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", r22);
        r02.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        if (r02.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false) == false) goto L19;
        r66 = new f.j(r66.f11882a, null, r66.f11884c, r66.f11885d);
    L19:
        r56.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", r66);
        if (Log.isLoggable("FragmentManager", 2) == false) goto L22;
        Log.v("FragmentManager", "CreateIntent created the following intent: " + r56);
    L22:
        return r56;
    }
}
