package c;

import B3.RunnableC0080e;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import f.C1100a;
import f.C1104e;
import f.InterfaceC1101b;
import f1.AbstractC1105a;
import f1.InterfaceC1106b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import s5.AbstractC1693g;

/* renamed from: c.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0755k {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f9590a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f9591b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f9592c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f9593d;

    /* renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f9594e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f9595f;
    public final Bundle g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0756l f9596h;

    public C0755k(AbstractActivityC0756l r12) {
        this.f9596h = r12;
        this.f9590a = new LinkedHashMap();
        this.f9591b = new LinkedHashMap();
        this.f9592c = new LinkedHashMap();
        this.f9593d = new ArrayList();
        this.f9594e = new LinkedHashMap();
        this.f9595f = new LinkedHashMap();
        this.g = new Bundle();
    }

    public final boolean a(int r42, int r52, Intent r6) {
        String r43 = (String) this.f9590a.get(Integer.valueOf(r42));
        if (r43 != null) goto L6;
        return false;
    L6:
        C1104e r02 = (C1104e) this.f9594e.get(r43);
        if (r02 == null) goto L9;
        InterfaceC1101b r12 = r02.f11874a;
    L10:
        if (r12 == null) goto L14;
        ArrayList r13 = this.f9593d;
        if (r13.contains(r43) == false) goto L14;
        r02.f11874a.f(r02.f11875b.N(r6, r52));
        r13.remove(r43);
        return true;
    L14:
        this.f9595f.remove(r43);
        C1100a r03 = new C1100a(r6, r52);
        this.g.putParcelable(r43, r03);
        return true;
    L9:
        r12 = null;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int r9, AbstractC1693g r10, Object r11) {
        AbstractActivityC0756l r02 = this.f9596h;
        x2.i r12 = r10.F(r02, r11);
        if (r12 == null) goto L6;
        new Handler(Looper.getMainLooper()).post(new RunnableC0080e(this, r9, 2, r12));
        return;
    L6:
        Intent r102 = r10.v(r02, r11);
        if (r102.getExtras() == null) goto L12;
        Bundle r112 = r102.getExtras();
        kotlin.jvm.internal.l.d(r112);
        if (r112.getClassLoader() != null) goto L12;
        r102.setExtrasClassLoader(r02.getClassLoader());
    L12:
        if (r102.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE") == false) goto L14;
        Bundle r13 = r102.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        r102.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        Bundle r7 = r13;
    L16:
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(r102.getAction()) == false) goto L53;
        String[] r103 = r102.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int r113 = 0;
        if (r103 != null) goto L20;
        r103 = new String[0];
    L20:
        HashSet r14 = new HashSet();
        int r22 = 0;
    L22:
        if (r22 >= r103.length) goto L33;
        if (TextUtils.isEmpty(r103[r22]) == true) goto L32;
        if (Build.VERSION.SDK_INT >= 33) goto L30;
        if (TextUtils.equals(r103[r22], "android.permission.POST_NOTIFICATIONS") == false) goto L30;
        r14.add(Integer.valueOf(r22));
    L30:
        r22 = r22 + 1;
        goto L22
    L32:
        throw new IllegalArgumentException(S0.r.u(new StringBuilder("Permission request for permissions "), Arrays.toString(r103), " must not contain null or empty values"));
    L33:
        int r23 = r14.size();
        if (r23 <= 0) goto L36;
        String[] r32 = new String[r103.length - r23];
    L37:
        if (r23 <= 0) goto L49;
        if (r23 == r103.length) goto L73;
        int r24 = 0;
    L43:
        if (r113 >= r103.length) goto L49;
        if (r14.contains(Integer.valueOf(r113)) == true) goto L47;
        r32[r24] = r103[r113];
        r24 = r24 + 1;
    L47:
        r113 = r113 + 1;
        goto L43
    L73:
        return;
    L49:
        if ((r02 instanceof InterfaceC1106b) == false) goto L51;
        InterfaceC1106b r114 = (InterfaceC1106b) r02;
    L51:
        AbstractC1105a.b(r02, r103, r9);
        return;
    L36:
        r32 = r103;
        goto L37
    L53:
        if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(r102.getAction()) == false) goto L59;
        f.j r104 = (f.j) r102.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        kotlin.jvm.internal.l.d(r104);     // Catch: IntentSender.SendIntentException -> L57
        r02.startIntentSenderForResult(r104.f11882a, r9, r104.f11883b, r104.f11884c, r104.f11885d, 0, r7);     // Catch: IntentSender.SendIntentException -> L57
        return;
    L57:
        e = move-exception;
        new Handler(Looper.getMainLooper()).post(new RunnableC0080e(this, r9, 3, e));
        return;
    L59:
        r02.startActivityForResult(r102, r9, r7);
        return;
    L14:
        r7 = null;
        goto L16
    }

    public final f.h c(String r32, AbstractC1693g r42, InterfaceC1101b r52) {
        kotlin.jvm.internal.l.g(r32, "key");
        d(r32);
        this.f9594e.put(r32, new C1104e(r52, r42));
        LinkedHashMap r02 = this.f9595f;
        if (r02.containsKey(r32) == false) goto L5;
        Object r12 = r02.get(r32);
        r02.remove(r32);
        r52.f(r12);
    L5:
        Bundle r03 = this.g;
        C1100a r13 = (C1100a) I2.b.D(r32, r03);
        if (r13 == null) goto L9;
        r03.remove(r32);
        int r04 = r13.f11868a;
        r52.f(r42.N(r13.f11869b, r04));
    L9:
        return new f.h(this, r32, r42);
    }

    public final void d(String r6) {
        LinkedHashMap r02 = this.f9591b;
        if (((Integer) r02.get(r6)) == null) goto L5;
        return;
    L5:
        Iterator r12 = new J5.a(new J5.g(f.g.f11878a, new J5.o(0), 1)).iterator();
    L7:
        if (r12.hasNext() == false) goto L13;
        Number r22 = (Number) r12.next();
        int r32 = r22.intValue();
        LinkedHashMap r42 = this.f9590a;
        if (r42.containsKey(Integer.valueOf(r32)) == true) goto L7;
        int r13 = r22.intValue();
        r42.put(Integer.valueOf(r13), r6);
        r02.put(r6, Integer.valueOf(r13));
        return;
    L13:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void e(String r7) {
        kotlin.jvm.internal.l.g(r7, "key");
        if (this.f9593d.contains(r7) == true) goto L7;
        Integer r02 = (Integer) this.f9591b.remove(r7);
        if (r02 == null) goto L7;
        this.f9590a.remove(r02);
    L7:
        this.f9594e.remove(r7);
        LinkedHashMap r03 = this.f9595f;
        if (r03.containsKey(r7) == false) goto L10;
        StringBuilder r12 = S0.r.v("Dropping pending result for request ", r7, ": ");
        r12.append(r03.get(r7));
        Log.w("ActivityResultRegistry", r12.toString());
        r03.remove(r7);
    L10:
        Bundle r04 = this.g;
        if (r04.containsKey(r7) == false) goto L13;
        Log.w("ActivityResultRegistry", "Dropping pending result for request " + r7 + ": " + ((C1100a) I2.b.D(r7, r04)));
        r04.remove(r7);
    L13:
        LinkedHashMap r05 = this.f9592c;
        f.f r13 = (f.f) r05.get(r7);
        if (r13 == null) goto L22;
        ArrayList r22 = r13.f11877b;
        Iterator r32 = r22.iterator();
    L17:
        if (r32.hasNext() == false) goto L19;
        r13.f11876a.f((androidx.lifecycle.r) r32.next());
        goto L17
    L19:
        r22.clear();
        r05.remove(r7);
        return;
    }
}
