package B3;

import T3.C0531k;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.credentials.playservices.HiddenActivity;
import c5.p0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.mapbox.common.OfflineSwitchObserver;
import com.mapbox.common.location.GetLocationCallback;
import com.mapbox.common.location.GoogleDeviceLocationProvider;
import com.mapbox.common.location.Location;
import com.mapbox.common.module.MapboxHttpClient;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraChangedCoalescedCallback;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapController;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorDelegate;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxMapRecorder;
import com.mapbox.maps.NativeObserver;
import com.mapbox.maps.PlaybackFinished;
import com.mapbox.maps.RenderFrameFinished;
import com.mapbox.maps.RenderFrameFinishedCallback;
import com.mapbox.maps.debugoptions.DebugOptionsController;
import com.mapbox.maps.renderer.MapboxRenderer;
import f.InterfaceC1101b;
import j3.InterfaceC1230a;
import java.lang.reflect.Constructor;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import l0.C1278f;
import m3.AbstractC1368c;
import o.C1470t;
import okhttp3.EventListener;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import p5.AbstractC1547m;
import r1.C1646d;
import r1.C1649g;
import r1.InterfaceC1645c;
import t3.C1719g;
import t3.C1727o;
import t3.C1728p;
import t3.EnumC1726n;
import u.q0;
import u3.C1778a;
import x3.C1941b;
import x3.C1942c;
import x3.C1944e;
import y1.C1959d;
import y3.C1962a;
import y3.C1963b;
import y3.C1964c;
import y3.C1967f;
import y3.C1969h;
import y3.C1972k;
import y3.C1974m;
import y3.C1975n;

/* renamed from: B3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0091p implements Continuation, SuccessContinuation, GetLocationCallback, CameraChangedCoalescedCallback, EventListener.Factory, ObjectConstructor, OnFailureListener, OfflineSwitchObserver, MapLoadingErrorDelegate, PlaybackFinished, RenderFrameFinishedCallback, InterfaceC1101b, k3.d, E3.a, C3.r, OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f645a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f646b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0091p(B5.e r22) {
        this.f645a = 7;
        this.f646b = (kotlin.jvm.internal.m) r22;
    }

    private final void g(E3.b r22) {
        C1778a r02 = (C1778a) this.f646b;
        monitor-enter(r02);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (r22.get() != null) goto L11;
        monitor-exit(r02);     // Catch: Throwable -> L8
        return;
    L11:
        throw new ClassCastException();     // Catch: Throwable -> L8
    }

    @Override // E3.a
    public void a(E3.b r32) {
        switch(this.f645a) {
            case 22: goto L12;
            default: goto L4;
        };
    L4:
        u3.d r02 = (u3.d) this.f646b;
        monitor-enter(r02);
        r02.f15870f = (InterfaceC1230a) r32.get();     // Catch: Throwable -> L9
        r02.e0();     // Catch: Throwable -> L9
        InterfaceC1230a r33 = r02.f15870f;     // Catch: Throwable -> L9
        FirebaseAuth r34 = (FirebaseAuth) r33;     // Catch: Throwable -> L9
        r34.a(r02.f15869e);     // Catch: Throwable -> L9
        monitor-exit(r02);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        g(r32);
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener b(RealCall r22) {
        byte[] r23 = Util.f14379a;
        EventListener r24 = (EventListener) this.f646b;
        kotlin.jvm.internal.l.g(r24, "$this_asFactory");
        return r24;
    }

    public Object c(Object r11) {
        FirebaseFirestore r02 = (FirebaseFirestore) this.f646b;
        C3.g r6 = (C3.g) r11;
        C1278f r112 = r02.f10688i;
        monitor-enter(r112);
        C1967f r12 = r02.f10683c;     // Catch: Throwable -> L7
        String r22 = r02.f10684d;     // Catch: Throwable -> L7
        r02.f10687h.getClass();     // Catch: Throwable -> L7
        r02.f10687h.getClass();     // Catch: Throwable -> L7
        H r32 = new H(r12, r22);     // Catch: Throwable -> L7
        Context r23 = r02.f10682b;     // Catch: Throwable -> L7
        u3.d r42 = r02.f10685e;     // Catch: Throwable -> L7
        C1778a r52 = r02.f10686f;     // Catch: Throwable -> L7
        C0094t r7 = r02.j;     // Catch: Throwable -> L7
        k3.o r13 = r02.f10681a;     // Catch: Throwable -> L7
        C1728p r03 = r02.f10687h;     // Catch: Throwable -> L7
        r13.getClass();     // Catch: Throwable -> L7
        r03.getClass();     // Catch: Throwable -> L7
        v3.o r9 = new v3.o(r23, r32, r42, r52, r6, r7, new v3.x(r03));     // Catch: Throwable -> L7
        monitor-exit(r112);     // Catch: Throwable -> L7
        return r9;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch(this.f645a) {
            case 8: goto L7;
            default: goto L5;
        };
    L5:
        return ConstructorConstructor.e((Class) this.f646b);
    L7:
        return ConstructorConstructor.s((Constructor) this.f646b);
    }

    public void d() {
        kotlin.jvm.internal.m r02 = (kotlin.jvm.internal.m) this.f646b;
        Object r12 = c0.m.f9689b;
        monitor-enter(r12);
        List r22 = (List) c0.m.g;     // Catch: Throwable -> L14
        kotlin.jvm.internal.l.g(r22, "<this>");     // Catch: Throwable -> L14
        ArrayList r32 = new ArrayList(AbstractC1547m.i0(r22));     // Catch: Throwable -> L14
        Iterator r23 = r22.iterator();     // Catch: Throwable -> L14
        boolean r52 = false;
    L6:
        if (r23.hasNext() == false) goto L16;
        Object r6 = r23.next();     // Catch: Throwable -> L14
        boolean r7 = true;
        if (r52 == false) goto L10;
    L12:
        if (r7 == false) goto L6;
        r32.add(r6);     // Catch: Throwable -> L14
        goto L6
    L10:
        if (kotlin.jvm.internal.l.c(r6, r02) == false) goto L12;
        r52 = true;
        r7 = false;
        goto L12
    L16:
        c0.m.g = r32;     // Catch: Throwable -> L14
        monitor-exit(r12);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // k3.d
    public Object e(G r12) {
        return this.f646b;
    }

    @Override // f.InterfaceC1101b
    public void f(Object r22) {
        ((B5.c) ((S.X) this.f646b).getValue()).invoke(r22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [l0.f] */
    @Override // C3.r
    public Object get() {
        String r52 = "IndexManager not started";
        int r6 = 1;
        int r7 = 0;
        C1941b r9 = (C1941b) this.f646b;
        C0091p r10 = r9.f16888c;
        x3.r r11 = ((C1944e) r10.f646b).f16897b;
        HashSet r12 = new HashSet();
        int r13 = r9.f16890e;
        int r15 = r13;
    L3:
        if (r15 <= 0) goto L90;
        D5.b.B(r11.f16948h, r52, new Object[r7]);
        C1962a r02 = (C1962a) r11.g.peek();
        if (r02 == null) goto L7;
        String r03 = r02.f17054b;
    L8:
        if (r03 == null) goto L90;
        if (r12.contains(r03) == true) goto L90;
        Object[] r14 = new Object[r6];
        r14[r7] = r03;
        I2.b.z(r6, "IndexBackfiller", "Processing collection: %s", r14);
        x3.r r22 = ((C1944e) r10.f646b).f16897b;
        C1278f r142 = ((C1944e) r9.f16889d.f646b).f16901f;
        Collection r16 = r22.d(r03);
        D5.b.B(!r16.isEmpty(), "minOffset was called for collection without indexes", new Object[r7]);
        C1963b r32 = x3.r.e(r16);
        C0092q r42 = (C0092q) r142.f13045a;
        x3.r r62 = (x3.r) r42.f650d;
        C1941b r21 = r9;
        D5.b.B(r62.f16948h, r52, new Object[r7]);
        ArrayList r8 = new ArrayList();
        C1278f r63 = r62.f16942a.g("SELECT parent FROM collection_parents WHERE collection_id = ?");
        C0091p r222 = r10;
        Object[] r102 = new Object[1];
        r102[r7] = r03;
        r63.i(r102);
        Cursor r64 = r63.O();
    L95:
        if (r64.moveToNext() == false) goto L18;
        r8.add(v.U.d(r64.getString(r7)));     // Catch: Throwable -> L81
        goto L95
    L18:
        r64.close();
        ArrayList r65 = new ArrayList(r8.size());
        Iterator r82 = r8.iterator();
    L20:
        if (r82.hasNext() == false) goto L23;
        r65.add((C1974m) ((C1974m) r82.next()).a(r03));
        goto L20
    L23:
        if (r65.isEmpty() == false) goto L26;
        ?? r43 = Collections.emptyMap();
        ?? r83 = r142;
        int r92 = r15;
    L39:
        if ((r92 - r43.size()) <= 0) goto L58;
        int r66 = r32.f17061c;
        int r152 = r92 - r43.size();
        final C1278f r72 = (C1278f) r83.f13047c;
        r72.getClass();
        final HashMap r103 = new HashMap();
        x3.r r162 = r11;
        final String[] r112 = new String[1];
        int r17 = r13;
        final String[] r132 = new String[1];
        HashSet r18 = r12;
        final int[] r122 = new int[1];
        final C3.k r143 = new C3.k();
        int r19 = r92;
        x3.y r93 = (x3.y) r72.f13045a;
        String r20 = r52;
        C1278f r53 = r93.g("SELECT overlay_mutation, largest_batch_id, collection_path, document_id  FROM document_overlays WHERE uid = ? AND collection_group = ? AND largest_batch_id > ? ORDER BY largest_batch_id, collection_path, document_id LIMIT ?");
        String r30 = "IndexBackfiller";
        x3.r r322 = r22;
        C1963b r31 = r32;
        r53.i(new Object[]{(String) r72.f13047c, r03, Integer.valueOf(r66), Integer.valueOf(r152)});
        r53.n(new x3.p(r72, r122, r112, r132, r143, r103));
        if (r112[0] == null) goto L59;
        C1278f r23 = r93.g("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_group = ? AND (collection_path > ? OR (collection_path = ? AND document_id > ?)) AND largest_batch_id = ?");
        String r33 = r112[0];
        r23.i(new Object[]{(String) r72.f13047c, r03, r33, r33, r132[0], Integer.valueOf(r122[0])});
        Cursor r110 = r23.O();
    L93:
        if (r110.moveToNext() == false) goto L49;
        r72.D(r143, r103, r110);     // Catch: Throwable -> L50
        goto L93
    L49:
        r110.close();
        r143.a();
    L50:
        th = move-exception;
        if (r110 == null) goto L116;
        r110.close();     // Catch: Throwable -> L55
        throw th;
    L55:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L116:
        throw th;
    L59:
        Iterator r111 = r103.values().iterator();
        int r24 = -1;
    L61:
        if (r111.hasNext() == false) goto L70;
        z3.d r34 = (z3.d) r111.next();
        if (r43.containsKey(r34.f17138b.f17143a) == true) goto L69;
        z3.h r54 = r34.f17138b;
        boolean r67 = r54 instanceof z3.l;
        C1969h r55 = r54.f17143a;
        if (r67 == false) goto L67;
        C1972k r68 = ((C0092q) r83.f13045a).z(r55);
    L68:
        r43.put(r55, r68);
        goto L69
    L67:
        r68 = C1972k.g(r55);
    L69:
        r24 = Math.max(r24, r34.f17137a);
        goto L61
    L70:
        r83.C(r103, r43.keySet());
        C1942c r113 = C1942c.a(r24, r83.j(r43, r103, Collections.emptySet()));
        AbstractC1368c r25 = r113.f16892b;
        x3.r r35 = r322;
        r35.h(r25);
        Iterator r44 = r25.iterator();
        C1963b r56 = r31;
    L72:
        if (r44.hasNext() == false) goto L76;
        C1963b r69 = C1963b.b((C1972k) ((Map.Entry) r44.next()).getValue());
        if (r69.a(r56) <= 0) goto L72;
        r56 = r69;
        goto L72
    L76:
        C1963b r610 = new C1963b(r56.f17059a, r56.f17060b, Math.max(r113.f16891a, r31.f17061c));
        I2.b.z(1, r30, "Updating offset: %s", new Object[]{r610});
        r52 = r20;
        D5.b.B(r35.f16948h, r52, new Object[0]);
        r35.j++;
        Iterator r114 = r35.d(r03).iterator();
    L78:
        if (r114.hasNext() == false) goto L80;
        C1962a r45 = (C1962a) r114.next();
        C1962a r84 = new C1962a(r45.f17053a, r45.f17054b, r45.f17055c, new C1964c(r35.j, r610));
        Integer r46 = Integer.valueOf(r45.f17053a);
        Long r73 = Long.valueOf(r35.j);
        C1975n r94 = r610.f17059a;
        r35.f16942a.b("REPLACE INTO index_state (index_id, uid,  sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id) VALUES(?, ?, ?, ?, ?, ?, ?)", new Object[]{r46, r35.f16944c, r73, Long.valueOf(r94.f17089a.f9858a), Integer.valueOf(r94.f17089a.f9859b), v.U.e(r610.f17060b.f17072a), Integer.valueOf(r610.f17061c)});
        r35.g(r84);
        goto L78
    L80:
        int r115 = r19 - r25.size();
        HashSet r26 = r18;
        r26.add(r03);
        r12 = r26;
        r7 = 0;
        r11 = r162;
        r13 = r17;
        r9 = r21;
        r10 = r222;
        r6 = 1;
        r15 = r115;
        goto L3
    L58:
        r30 = "IndexBackfiller";
        r322 = r22;
        r31 = r32;
        r20 = r52;
        r19 = r92;
        r162 = r11;
        r18 = r12;
        r17 = r13;
        r103 = new HashMap();
        goto L59
    L26:
        if ((r65.size() * 9) >= 900) goto L28;
        r83 = r142;
        r92 = r15;
        r43 = r42.C(r65, r32, r92, null, null, null);
        goto L39
    L28:
        r83 = r142;
        r92 = r15;
        HashMap r104 = new HashMap();
        int r144 = r7;
    L30:
        if (r144 >= r65.size()) goto L32;
        int r74 = r144 + 100;
        r104.putAll(r42.C(r65.subList(r144, Math.min(r65.size(), r74)), r32, r92, null, null, null));
        r144 = r74;
        goto L30
    L32:
        C3.t r47 = C1963b.f17058e;
        SecureRandom r611 = C3.v.f960a;
        if (r104.size() > r92) goto L35;
        r43 = r104;
        goto L39
    L35:
        ArrayList r612 = new ArrayList(r104.entrySet());
        Collections.sort(r612, new C3.u(r47, 0));
        r43 = new HashMap();
        int r75 = 0;
    L36:
        if (r75 >= r92) goto L39;
        r43.put(((Map.Entry) r612.get(r75)).getKey(), ((Map.Entry) r612.get(r75)).getValue());
        r75 = r75 + 1;
    L81:
        th = move-exception;
        if (r64 == null) goto L118;
        r64.close();     // Catch: Throwable -> L86
        throw th;
    L86:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    L118:
        throw th;
    L7:
        r03 = null;
    L90:
        return Integer.valueOf(r13 - r15);
    }

    public boolean h(q0 r7, int r8, Bundle r9) {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 >= 25) goto L5;
    L14:
        ClipDescription r12 = ((w1.g) r7.f15815a).a();
        w1.g r72 = (w1.g) r7.f15815a;
        ClipData r82 = new ClipData(r12, new ClipData.Item(r72.c()));
        if (r02 < 31) goto L17;
        InterfaceC1645c r03 = new x2.i(r82, 2);
    L18:
        r03.s(r72.e());
        r03.e(r9);
        C1649g r73 = r03.a();
        if (r1.N.f((C1470t) this.f646b, r73) == null) goto L21;
        return false;
    L21:
        return true;
    L17:
        C1646d r04 = new C1646d();
        r04.f15303b = r82;
        r04.f15304c = 2;
        r03 = r04;
        goto L18
    L5:
        if ((r8 & 1) == 0) goto L14;
        ((w1.g) r7.f15815a).d();     // Catch: Exception -> L12
        Parcelable r83 = (Parcelable) ((w1.g) r7.f15815a).b();
        if (r9 != null) goto L10;
        r9 = new Bundle();
    L11:
        r9.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", r83);
        goto L14
    L10:
        r9 = new Bundle(r9);
    L12:
        e = move-exception;
        Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
        return false;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r22) {
        GoogleDeviceLocationProvider.i((GoogleDeviceLocationProvider) this.f646b, r22);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object r32) {
        Object r02 = this.f646b;
        switch(this.f645a) {
            case 28: goto L6;
            default: goto L4;
        };
    L4:
        int r12 = HiddenActivity.f9148c;
        ((C1959d) r02).invoke(r32);
        return;
    L6:
        int r13 = HiddenActivity.f9148c;
        ((C1959d) r02).invoke(r32);
    }

    @Override // com.mapbox.maps.PlaybackFinished
    public void run() {
        MapboxMapRecorder.a((B5.a) this.f646b);
    }

    @Override // com.mapbox.maps.MapLoadingErrorDelegate
    public void sendMapLoadingError(MapLoadingError r22) {
        switch(this.f645a) {
            case 13: goto L6;
            default: goto L4;
        };
    L4:
        MapboxMap.v((MapboxMap) this.f646b, r22);
        return;
    L6:
        MapboxMap.s((NativeObserver) this.f646b, r22);
    }

    @Override // com.mapbox.common.OfflineSwitchObserver
    public void statusChanged(boolean r22) {
        MapboxHttpClient.a((MapboxHttpClient) this.f646b, r22);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r11) {
        switch(this.f645a) {
            case 0: goto L49;
            case 2: goto L43;
            case 21: goto L26;
            default: goto L4;
        };
    L4:
        v3.B r02 = (v3.B) this.f646b;
        r02.getClass();
        if (r11.isSuccessful() == false) goto L25;
        Iterator r12 = ((List) r11.getResult()).iterator();
    L8:
        if (r12.hasNext() == false) goto L25;
        C1972k r22 = (C1972k) r12.next();
        if (r22.d() == false) goto L13;
        C1975n r32 = r22.f17079c;
    L15:
        HashMap r42 = r02.f16150b;
        C1969h r52 = r22.f17077a;
        if (r42.containsKey(r52) == true) goto L18;
        r42.put(r52, r32);
        goto L8
    L18:
        if (((C1975n) r42.get(r52)).equals(r22.f17079c) == true) goto L8;
        throw new C1727o("Document version changed between two reads.", EnumC1726n.f15563n);
    L13:
        if (r22.e() == false) goto L23;
        r32 = C1975n.f17088b;
        goto L15
    L23:
        D5.b.r("Unexpected document type in transaction: " + r22, new Object[0]);
        throw null;
    L25:
        return r11;
    L26:
        p0 r03 = (p0) this.f646b;
        r03.getClass();
        if (r11.isSuccessful() == false) goto L42;
        List r112 = (List) r11.getResult();
        if (r112.size() != 1) goto L39;
        C1972k r7 = (C1972k) r112.get(0);
        boolean r113 = r7.d();
        FirebaseFirestore r53 = (FirebaseFirestore) r03.f10033c;
        if (r113 == false) goto L34;
        return new C1719g(r53, r7.f17077a, r7, false, false);
    L34:
        if (r7.e() == true) goto L36;
        D5.b.r("BatchGetDocumentsRequest returned unexpected document type: " + C1972k.class.getCanonicalName(), new Object[0]);
        throw null;
    L36:
        return new C1719g(r53, r7.f17077a, null, false, false);
    L39:
        D5.b.r("Mismatch in docs returned from document lookup.", new Object[0]);
        throw null;
    L42:
        throw r11.getException();
    L43:
        boolean r04 = r11.isSuccessful();
        TaskCompletionSource r13 = (TaskCompletionSource) this.f646b;
        if (r04 == false) goto L46;
        r13.setResult(r11.getResult());
        return null;
    L46:
        r13.setException(r11.getException());
        return null;
    L49:
        r r05 = (r) this.f646b;
        r05.getClass();
        if (r11.isSuccessful() == false) goto L52;
        C0531k r114 = (C0531k) r11.getResult();
        C1975n r06 = H.f(r114.v());
        int r14 = r114.y();
        ArrayList r23 = new ArrayList(r14);
        int r33 = 0;
    L61:
        if (r33 >= r14) goto L63;
        r23.add(H.d(r114.x(r33), r06));
        r33 = r33 + 1;
        goto L61
    L63:
        return r23;
    L52:
        if ((r11.getException() instanceof C1727o) == false) goto L59;
        if (((C1727o) r11.getException()).f15570a != EnumC1726n.f15566q) goto L59;
        A r07 = r05.f655c;
        r07.f511b.d0();
        C1778a r08 = r07.f512c;
        monitor-enter(r08);
        monitor-exit(r08);
    L59:
        throw r11.getException();
    }

    public /* synthetic */ C0091p(Object r12, int r22) {
        this.f645a = r22;
        this.f646b = r12;
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced r32) {
        switch(this.f645a) {
            case 5: goto L8;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        DebugOptionsController.a((DebugOptionsController) this.f646b, r32);
        return;
    L6:
        MapController.b((C4.m) this.f646b, r32);
        return;
    L8:
        W4.h r12 = (W4.h) this.f646b;
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r32, "it");
        CameraState r33 = r32.getCameraState();
        kotlin.jvm.internal.l.f(r33, "it.cameraState");
        r12.a(r33);
    }

    @Override // com.mapbox.maps.RenderFrameFinishedCallback
    public void run(RenderFrameFinished r22) {
        MapboxRenderer.c((MapboxRenderer) this.f646b, r22);
    }

    @Override // com.mapbox.common.location.GetLocationCallback
    public void run(Location r22) {
        if (r22 == null) goto L5;
        ((N5.r) ((N5.s) this.f646b)).g(r22);
        return;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object r12) {
        N3.g r13 = (N3.g) r12;
        return Tasks.forResult((N3.j) this.f646b);
    }
}
