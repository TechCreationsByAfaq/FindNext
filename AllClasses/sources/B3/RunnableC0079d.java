package B3;

import E0.C0177c1;
import E0.C0180d1;
import L5.C0;
import M0.C0327f;
import a2.Y;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0698n;
import c.AbstractDialogC0757m;
import c.ViewTreeObserverOnDrawListenerC0754j;
import c5.o0;
import c5.p0;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import com.mapbox.maps.NativeMapImpl;
import com.mapbox.maps.renderer.FpsManager;
import d4.AbstractC0984a;
import e5.C1047i;
import e5.C1055k1;
import e5.P1;
import e5.Q1;
import f1.AbstractC1108d;
import f1.C1107c;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import m1.C1360h;
import m5.C1380c;
import o1.C1494f;
import p5.AbstractC1545k;
import r.C1609r;
import x3.C1941b;

/* renamed from: B3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0079d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f604a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f605b;

    public /* synthetic */ RunnableC0079d(C0089n r12, int r22) {
        this.f604a = 25;
        this.f605b = r12;
    }

    /* JADX WARN: Type inference failed for: r0v55, types: [java.lang.Object, o5.e] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.lang.Object, o5.e] */
    @Override // java.lang.Runnable
    public final void run() {
        int r02 = 27;
        char r22 = 7;
        int r52 = 8;
        K0.o r6 = null;
        int r7 = 0;
        int r8 = 1;
        switch(this.f604a) {
            case 0: goto L329;
            case 1: goto L323;
            case 2: goto L317;
            case 3: goto L313;
            case 4: goto L307;
            case 5: goto L295;
            case 6: goto L233;
            case 7: goto L228;
            case 8: goto L226;
            case 9: goto L224;
            case 10: goto L186;
            case 11: goto L184;
            case 12: goto L182;
            case 13: goto L172;
            case 14: goto L170;
            case 15: goto L168;
            case 16: goto L164;
            case 17: goto L162;
            case 18: goto L160;
            case 19: goto L158;
            case 20: goto L149;
            case 21: goto L147;
            case 22: goto L145;
            case 23: goto L100;
            case 24: goto L14;
            case 25: goto L12;
            case 26: goto L10;
            case 27: goto L8;
            case 28: goto L6;
            default: goto L4;
        };
    L4:
        p0 r23 = (p0) this.f605b;
        C1941b r32 = (C1941b) r23.f10033c;
        r32.getClass();
        Integer r03 = (Integer) r32.f16887b.h("Backfill Indexes", new C0091p(r32, r02));
        r03.getClass();
        I2.b.z(1, "IndexBackfiller", "Documents written: %s", new Object[]{r03});
        ((C3.g) r23.f10032b).a(C3.f.f924o, C1941b.g, new RunnableC0079d(r23, 29));
        return;
    L6:
        v3.C r04 = (v3.C) this.f605b;
        L r24 = (L) r04.f16156c;
        r24.getClass();
        v3.B r33 = new v3.B((r) r24.f554e);
        C0095u r25 = (C0095u) r04.f16157d;
        r25.getClass();
        FirebaseFirestore r42 = (FirebaseFirestore) r25.f666b;
        r42.getClass();
        Tasks.call((ThreadPoolExecutor) r25.f667c, new l3.f(r42, (Y) r25.f668d, r33, r8)).addOnCompleteListener(((C3.g) r04.f16155b).f926a, new D(r52, r04, r33));
        return;
    L8:
        View r05 = (View) this.f605b;
        ((InputMethodManager) r05.getContext().getSystemService("input_method")).showSoftInput(r05, 0);
        return;
    L10:
        C1360h r06 = (C1360h) this.f605b;
        r06.f13405f = null;
        r06.onLocationChanged(null);
        return;
    L12:
        ((C0089n) this.f605b).getClass();
        return;
    L14:
        g0.c r07 = (g0.c) this.f605b;
        if (r07.i() == false) goto L373;
        E0.B r9 = r07.f12116a;
        r9.w(true);
        r07.n(r9.getSemanticsOwner().a(), r07.f12130t);
        r07.l(r9.getSemanticsOwner().a(), r07.f12130t);
        C1609r r10 = r07.g();
        int[] r11 = r10.f15050b;
        long[] r12 = r10.f15049a;
        int r13 = r12.length - 2;
        C1609r r14 = r07.f12129s;
        long r15 = 128;
        if (r13 < 0) goto L81;
    L19:
        long r82 = r12[r7];
        if (((((~r82) << r22) & r82) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L78;
        int r34 = 8 - ((~(r7 - r13)) >>> 31);
        int r43 = 0;
    L22:
        if (r43 >= r34) goto L75;
        if ((r82 & 255) >= r15) goto L73;
        int r152 = r11[(r7 << 3) + r43];
        C0177c1 r26 = (C0177c1) r14.f(r152);
        C0180d1 r153 = (C0180d1) r10.f(r152);
        if (r153 == null) goto L28;
        K0.o r154 = r153.f2032a;
    L29:
        if (r154 == null) goto L71;
        K0.j r53 = r154.f3377d;
        int r155 = r154.g;
        LinkedHashMap r62 = r53.f3366a;
        if (r26 != null) goto L47;
        Iterator r27 = r53.iterator();
    L34:
        if (r27.hasNext() == false) goto L46;
        Object r54 = ((Map.Entry) r27.next()).getKey();
        Iterator r272 = r27;
        K0.u r28 = K0.r.f3420u;
        if (kotlin.jvm.internal.l.c(r54, r28) == false) goto L45;
        Object r29 = r62.get(r28);
        if (r29 != null) goto L40;
        r29 = null;
    L40:
        List r210 = (List) r29;
        if (r210 == null) goto L43;
        C0327f r211 = (C0327f) AbstractC1545k.v0(r210);
    L44:
        r07.m(r155, String.valueOf(r211));
        goto L45
    L43:
        r211 = null;
    L45:
        r27 = r272;
    L46:
        C1609r r273 = r10;
        int r212 = 8;
    L74:
        r82 = r82 >> r212;
        r43 = r43 + 1;
        r52 = r212;
        r10 = r273;
        r6 = null;
        r15 = 128;
        goto L22
    L47:
        Iterator r55 = r53.iterator();
    L49:
        if (r55.hasNext() == false) goto L46;
        Iterator r282 = r55;
        K0.u r56 = (K0.u) ((Map.Entry) r55.next()).getKey();
        C1609r r274 = r10;
        K0.u r102 = K0.r.f3420u;
        if (kotlin.jvm.internal.l.c(r56, r102) == false) goto L69;
        Object r57 = r26.f2026a.f3366a.get(r102);
        if (r57 != null) goto L55;
        r57 = null;
    L55:
        List r58 = (List) r57;
        if (r58 == null) goto L58;
        C0327f r59 = (C0327f) AbstractC1545k.v0(r58);
    L59:
        Object r103 = r62.get(r102);
        if (r103 != null) goto L62;
        r103 = null;
    L62:
        List r104 = (List) r103;
        if (r104 == null) goto L65;
        C0327f r105 = (C0327f) AbstractC1545k.v0(r104);
    L67:
        if (kotlin.jvm.internal.l.c(r59, r105) == true) goto L69;
        r07.m(r155, String.valueOf(r105));
        goto L69
    L65:
        r105 = null;
        goto L67
    L58:
        r59 = null;
    L69:
        r10 = r274;
        r55 = r282;
        goto L49
    L71:
        D5.b.Q("no value for specified key");
        throw null;
    L28:
        r154 = r6;
        goto L29
    L73:
        r273 = r10;
        r212 = r52;
        goto L74
    L75:
        int r213 = r52;
        C1609r r275 = r10;
        int r510 = 1;
        if (r34 != r213) goto L81;
    L79:
        if (r7 == r13) goto L81;
        r7 = r7 + r510;
        r10 = r275;
        r22 = 7;
        r52 = 8;
        r6 = null;
        r15 = 128;
        goto L19
    L78:
        r275 = r10;
        r510 = 1;
    L81:
        r14.a();
        C1609r r214 = r07.g();
        int[] r35 = r214.f15050b;
        Object[] r44 = r214.f15051c;
        long[] r215 = r214.f15049a;
        int r511 = r215.length - 2;
        if (r511 < 0) goto L98;
        int r63 = 0;
    L84:
        long r72 = r215[r63];
        if (((((~r72) << 7) & r72) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L95;
        int r92 = 8 - ((~(r63 - r511)) >>> 31);
        int r106 = 0;
    L87:
        if (r106 >= r92) goto L92;
        if ((r72 & 255) >= 128) goto L91;
        int r122 = (r63 << 3) + r106;
        r14.i(r35[r122], new C0177c1(((C0180d1) r44[r122]).f2032a, r07.g()));
    L91:
        r72 = r72 >> 8;
        r106 = r106 + 1;
        goto L87
    L92:
        int r123 = 1;
        if (r92 != 8) goto L98;
    L96:
        if (r63 == r511) goto L98;
        r63 = r63 + r123;
        goto L84
    L95:
        r123 = 1;
    L98:
        r07.f12130t = new C0177c1(r9.getSemanticsOwner().a(), r07.g());
        r07.f12131u = false;
        return;
    L373:
        return;
    L100:
        Activity r216 = (Activity) this.f605b;
        if (r216.isFinishing() == true) goto L374;
        int r36 = Build.VERSION.SDK_INT;
        if (r36 < 28) goto L105;
        Class r08 = AbstractC1108d.f11899a;
        r216.recreate();
        return;
    L105:
        Class r45 = AbstractC1108d.f11899a;
        if (r36 == 26) goto L110;
        if (r36 == 27) goto L110;
        boolean r512 = false;
    L111:
        Method r64 = AbstractC1108d.f11904f;
        if (r512 == false) goto L116;
        if (r64 != null) goto L116;
    L143:
        r216.recreate();
        return;
    L116:
        if (AbstractC1108d.f11903e == null) goto L118;
    L347:
        Object r513 = AbstractC1108d.f11901c.get(r216);     // Catch: Throwable -> L333
        if (r513 == null) goto L143;
        Object r73 = AbstractC1108d.f11900b.get(r216);     // Catch: Throwable -> L333
        if (r73 == null) goto L143;
        Application r83 = r216.getApplication();     // Catch: Throwable -> L333
        C1107c r93 = new C1107c(r216);     // Catch: Throwable -> L333
        r83.registerActivityLifecycleCallbacks(r93);     // Catch: Throwable -> L333
        Handler r107 = AbstractC1108d.g;
        r107.post(new C0(7, r93, r513));     // Catch: Throwable -> L333
        if (r36 == 26) goto L133;
        if (r36 == 27) goto L133;
        boolean r09 = false;
    L335:
        if (r09 == true) goto L136;
        r216.recreate();     // Catch: Throwable -> L137
    L140:
        r107.post(new C0(8, r83, r93));     // Catch: Throwable -> L333
        goto L143
    L376:
        return;
    L136:
        Boolean r010 = Boolean.FALSE;     // Catch: Throwable -> L137
        r64.invoke(r73, new Object[]{r513, null, null, 0, r010, null, null, r010, r010});     // Catch: Throwable -> L137
    L137:
        th = move-exception;
        r107.post(new C0(8, r83, r93));     // Catch: Throwable -> L333
        throw th;     // Catch: Throwable -> L333
    L133:
        r09 = true;
        goto L335
    L118:
        if (AbstractC1108d.f11902d != null) goto L347;
    L110:
        r512 = true;
        goto L111
    L374:
        return;
    L145:
        Q1 r011 = ((P1) this.f605b).f11384b;
        r011.f11396e.a(new RunnableC0078c(r011, 19));
        return;
    L147:
        ((C1055k1) this.f605b).e();
        return;
    L149:
        C1047i r012 = (C1047i) this.f605b;
        p0 r217 = r012.f11690d;
        if (r217 == null) goto L156;
        o0 r37 = (o0) r217.f10032b;
        if (r37.f10023c == true) goto L156;
        if (r37.f10022b == true) goto L156;
        r217.c();
    L156:
        r012.f11689c = null;
        return;
    L158:
        FpsManager.a((FpsManager) this.f605b);
        return;
    L160:
        NativeMapImpl.a((NativeMapImpl) this.f605b);
        return;
    L162:
        AbstractDialogC0757m.c((AbstractDialogC0757m) this.f605b);
        return;
    L164:
        ViewTreeObserverOnDrawListenerC0754j r013 = (ViewTreeObserverOnDrawListenerC0754j) this.f605b;
        Runnable r218 = r013.f9587b;
        if (r218 == null) goto L377;
        r218.run();
        r013.f9587b = null;
        return;
    L377:
        return;
    L168:
        ((b1.h) this.f605b).invoke();
        return;
    L170:
        ((b1.h) this.f605b).invoke();
        return;
    L172:
        androidx.lifecycle.F r014 = (androidx.lifecycle.F) this.f605b;
        kotlin.jvm.internal.l.g(r014, "this$0");
        int r219 = r014.f9319b;
        C0705v r38 = r014.f9323f;
        if (r219 != 0) goto L175;
        boolean r220 = true;
        r014.f9320c = true;
        r38.d(EnumC0698n.ON_PAUSE);
    L177:
        if (r014.f9318a == 0) goto L179;
        return;
    L179:
        if (r014.f9320c == false) goto L379;
        r38.d(EnumC0698n.ON_STOP);
        r014.f9321d = r220;
        return;
    L379:
        return;
    L175:
        r220 = true;
        goto L177
    L182:
        kotlin.jvm.internal.l.g((Y4.c) this.f605b, "$previousStatus");
        throw null;
    L184:
        ((W4.g) this.f605b).requestLayout();
        return;
    L186:
        S0.F r221 = (S0.F) this.f605b;
        r221.f6648n = null;
        U.d r015 = r221.f6647m;
        int r39 = r015.f6956c;
        if (r39 <= 0) goto L211;
        Object[] r46 = r015.f6954a;
        int r514 = 0;
        Boolean r65 = null;
        Boolean r262 = null;
    L189:
        S0.D r74 = (S0.D) r46[r514];
        int r84 = r74.ordinal();
        if (r84 != 0) goto L192;
        r65 = Boolean.TRUE;
    L206:
        r262 = r65;
    L208:
        r514 = r514 + 1;
        if (r514 < r39) goto L189;
    L212:
        r015.h();
        boolean r016 = kotlin.jvm.internal.l.c(r65, Boolean.TRUE);
        B.O r222 = r221.f6638b;
        if (r016 == false) goto L215;
        ((InputMethodManager) r222.f319c.getValue()).restartInput((View) r222.f318b);
    L215:
        if (r262 == null) goto L221;
        if (r262.booleanValue() == false) goto L219;
        ((C2.f) ((x2.i) r222.f320d).f16851b).v();
        goto L221
    L219:
        ((C2.f) ((x2.i) r222.f320d).f16851b).r();
    L221:
        if (kotlin.jvm.internal.l.c(r65, Boolean.FALSE) == false) goto L380;
        ((InputMethodManager) r222.f319c.getValue()).restartInput((View) r222.f318b);
        return;
    L380:
        return;
    L192:
        if (r84 != 1) goto L194;
        r65 = Boolean.FALSE;
        goto L206
    L194:
        if (r84 == 2) goto L199;
        if (r84 != 3) goto L208;
    L199:
        if (kotlin.jvm.internal.l.c(r65, Boolean.FALSE) == true) goto L208;
        if (r74 != S0.D.f6632c) goto L203;
        boolean r75 = true;
    L204:
        r262 = Boolean.valueOf(r75);
        goto L208
    L203:
        r75 = false;
        goto L204
    L211:
        r65 = null;
        r262 = null;
        goto L212
    L224:
        O.t.a((O.t) this.f605b);
        return;
    L226:
        N4.o r017 = (N4.o) this.f605b;
        kotlin.jvm.internal.l.g(r017, "this$0");
        r017.f4270X.removeCallbacksAndMessages(null);
        r017.f4267U.clear();
        r017.o(r017.f4265S);
        r017.o(r017.f4266T);
        return;
    L228:
        M3.g r018 = (M3.g) this.f605b;
        r018.getClass();
        if (((E3.b) r018.f4051a.f898b).get() != null) goto L232;
        return;
    L232:
        throw new ClassCastException();
    L233:
        I1.r r223 = (I1.r) this.f605b;
        Object r310 = r223.f2969d;
        monitor-enter(r310);
    L239:
        th = move-exception;
        throw th;
    L236:
        if (r223.f2973m != null) goto L241;
        monitor-exit(r310);     // Catch: Throwable -> L239
        return;
    L241:
        monitor-exit(r310);     // Catch: Throwable -> L239
        C1494f r311 = r223.d();     // Catch: Throwable -> L251
        int r47 = r311.f14101e;     // Catch: Throwable -> L251
        if (r47 != 2) goto L253;
        Object r515 = r223.f2969d;     // Catch: Throwable -> L251
        monitor-enter(r515);     // Catch: Throwable -> L251
        monitor-exit(r515);     // Catch: Throwable -> L248
    L248:
        th = move-exception;
        throw th;     // Catch: Throwable -> L251
    L253:
        if (r47 != 0) goto L280;
        int r48 = n1.m.f13615a;     // Catch: Throwable -> L276
        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");     // Catch: Throwable -> L276
        C1380c r019 = r223.f2968c;     // Catch: Throwable -> L276
        Context r49 = r223.f2966a;     // Catch: Throwable -> L276
        r019.getClass();     // Catch: Throwable -> L276
        Typeface r020 = j1.g.f12675a.m(r49, new C1494f[]{r311}, 0);     // Catch: Throwable -> L276
        MappedByteBuffer r312 = I2.b.M(r223.f2966a, r311.f14097a);     // Catch: Throwable -> L276
        if (r312 == null) goto L275;
        if (r020 == null) goto L275;
        Trace.beginSection("EmojiCompat.MetadataRepo.create");     // Catch: Throwable -> L271
        C0092q r410 = new C0092q(r020, AbstractC0984a.P(r312));     // Catch: Throwable -> L271
        Trace.endSection();     // Catch: Throwable -> L276
        Trace.endSection();     // Catch: Throwable -> L251
        Object r313 = r223.f2969d;     // Catch: Throwable -> L251
        monitor-enter(r313);     // Catch: Throwable -> L251
        T3.A r021 = r223.f2973m;     // Catch: Throwable -> L264
        if (r021 == null) goto L266;
        r021.F(r410);     // Catch: Throwable -> L264
    L266:
        monitor-exit(r313);     // Catch: Throwable -> L264
        r223.b();     // Catch: Throwable -> L251
        return;
    L264:
        th = move-exception;
        throw th;     // Catch: Throwable -> L251
    L271:
        th = move-exception;
        int r314 = n1.m.f13615a;     // Catch: Throwable -> L276
        Trace.endSection();     // Catch: Throwable -> L276
        throw th;     // Catch: Throwable -> L276
    L275:
        throw new RuntimeException("Unable to open file.");     // Catch: Throwable -> L276
    L276:
        th = move-exception;
        int r315 = n1.m.f13615a;     // Catch: Throwable -> L251
        Trace.endSection();     // Catch: Throwable -> L251
        throw th;     // Catch: Throwable -> L251
    L280:
        throw new RuntimeException("fetchFonts result is not OK. (" + r47 + ")");     // Catch: Throwable -> L251
    L251:
        th = move-exception;
        monitor-enter(r223.f2969d);
        T3.A r316 = r223.f2973m;     // Catch: Throwable -> L286
        if (r316 == null) goto L288;
        r316.E(th);     // Catch: Throwable -> L286
    L288:
        r223.b();
        return;
    L286:
        th = move-exception;
        throw th;
    L295:
        E0.O r022 = (E0.O) this.f605b;
        Trace.beginSection("measureAndLayout");
        r022.f1896d.w(true);     // Catch: Throwable -> L304
        Trace.endSection();
        Trace.beginSection("checkForSemanticsChanges");
        r022.i();     // Catch: Throwable -> L301
        Trace.endSection();
        r022.f1894J = false;
        return;
    L301:
        th = move-exception;
        Trace.endSection();
        throw th;
    L304:
        th = move-exception;
        Trace.endSection();
        throw th;
    L307:
        E0.B r023 = (E0.B) this.f605b;
        r023.f1788y0 = false;
        MotionEvent r224 = r023.f1776s0;
        kotlin.jvm.internal.l.d(r224);
        if (r224.getActionMasked() != 10) goto L312;
        r023.J(r224);
        return;
    L312:
        throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
    L313:
        B.O r024 = (B.O) this.f605b;
        ((C3.g) r024.f320d).d();
        if (((ScheduledFuture) r024.f319c) == null) goto L383;
        r024.G();
        ((Runnable) r024.f318b).run();
        return;
    L383:
        return;
    L317:
        Throwable r025 = (Throwable) this.f605b;
        if ((r025 instanceof OutOfMemoryError) == false) goto L322;
        OutOfMemoryError r225 = new OutOfMemoryError("Firestore (26.0.2) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
        r225.initCause(r025);
        throw r225;
    L322:
        throw new RuntimeException("Internal error in Cloud Firestore (26.0.2).", r025);
    L323:
        F r026 = (F) this.f605b;
        r026.f532c = null;
        if (r026.f530a != 1) goto L326;
        boolean r85 = true;
    L327:
        D5.b.B(r85, "Timer should be canceled if we transitioned to a different state.", new Object[0]);
        Locale r226 = Locale.ENGLISH;
        r026.a("Backend didn't respond within 10 seconds\n");
        r026.b(3);
        return;
    L326:
        r85 = false;
        goto L327
    L329:
        AbstractC0082g r027 = (AbstractC0082g) ((B.K) this.f605b).f296d;
        int r411 = 1;
        I2.b.z(1, r027.getClass().getSimpleName(), "(%x) Stream is open", new Object[]{Integer.valueOf(System.identityHashCode(r027))});
        r027.f624h = M.f561c;
        r027.f627l.a();
        if (r027.f618a != null) goto L384;
        RunnableC0076a r227 = new RunnableC0076a(r027, r411);
        r027.f618a = r027.f623f.a(C3.f.f919e, AbstractC0082g.f616p, r227);
        return;
    }

    public /* synthetic */ RunnableC0079d(M3.g r12, String r22, N3.g r32) {
        this.f604a = 7;
        this.f605b = r12;
    }

    public /* synthetic */ RunnableC0079d(Object r12, int r22) {
        this.f604a = r22;
        this.f605b = r12;
    }
}
