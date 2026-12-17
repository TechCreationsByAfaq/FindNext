package C;

import A.AbstractC0028w;
import B3.C0092q;
import D1.C0162t;
import L5.C0309n;
import L5.InterfaceC0305l;
import O5.InterfaceC0382h;
import O5.InterfaceC0383i;
import a.AbstractC0552a;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.widget.EditText;
import c5.p0;
import com.google.android.gms.common.internal.InterfaceC0870e;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import f.C1100a;
import f.InterfaceC1101b;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import k0.C1243c;
import k0.C1246f;
import l0.C1278f;
import o.InterfaceC1454l;
import o.InterfaceC1457m0;
import o5.C1514n;
import r.AbstractC1588F;
import r.C1585C;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1766t;
import u.o0;
import x.C1881h;
import x3.C1937B;
import x3.EnumC1936A;

/* loaded from: classes.dex */
public class y implements InterfaceC0382h, I1.i, InterfaceC1101b, OnSuccessListener, OnFailureListener, OnCanceledListener, OnCompleteListener, a6.b, InterfaceC0870e, InterfaceC1457m0, InterfaceC1454l, o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f876a;

    /* renamed from: b, reason: collision with root package name */
    public Object f877b;

    public /* synthetic */ y(Object r12, int r22) {
        this.f876a = r22;
        this.f877b = r12;
    }

    public void A(float r22, float r32) {
        ((C1278f) this.f877b).o().i(r22, r32);
    }

    @Override // I1.i
    public void a(T3.A r10) {
        I1.a r7 = new I1.a("EmojiCompatInitializer");
        ThreadPoolExecutor r8 = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), r7);
        r8.allowCoreThreadTimeOut(true);
        r8.execute(new C3.a(this, r10, r8, 1));
    }

    @Override // u.o0
    public boolean b() {
        ((C0092q) this.f877b).getClass();
        return false;
    }

    public void c(Object r6, Object r7) {
        r.z r02 = (r.z) this.f877b;
        int r12 = r02.d(r6);
        if (r12 >= 0) goto L5;
        boolean r22 = true;
    L6:
        if (r22 == false) goto L8;
        Object r32 = null;
    L9:
        if (r32 != null) goto L12;
    L17:
        if (r22 == false) goto L19;
        int r13 = ~r12;
        r02.f15090b[r13] = r6;
        r02.f15091c[r13] = r7;
        return;
    L19:
        r02.f15091c[r12] = r7;
        return;
    L12:
        if ((r32 instanceof C1585C) == false) goto L14;
        ((C1585C) r32).a(r7);
    L16:
        r7 = r32;
        goto L17
    L14:
        if (r32 == r7) goto L16;
        C1585C r42 = new C1585C();
        r42.a(r32);
        r42.a(r7);
        r7 = r42;
        goto L17
    L8:
        r32 = r02.f15091c[r12];
        goto L9
    L5:
        r22 = false;
        goto L6
    }

    public void e(x3.y r15) {
    L2:
        ConcurrentHashMap r02 = (ConcurrentHashMap) this.f877b;
        p0 r22 = null;
        if (r02.isEmpty() == true) goto L20;
        ArrayList r12 = new ArrayList();
        StringBuilder r32 = new StringBuilder();
        StringBuilder r42 = new StringBuilder();
        Iterator r52 = r02.keySet().iterator();
        int r6 = 0;
    L7:
        if (r52.hasNext() == false) goto L17;
        if (r12.size() >= 900) goto L17;
        C1937B r7 = (C1937B) r52.next();
        EnumC1936A r8 = (EnumC1936A) r02.remove(r7);
        if (r8 == null) goto L7;
        r6 = r6 + 1;
        r12.add(r7.f16859a);
        int r9 = r12.size();
        r12.add(Integer.valueOf(r7.f16860b));
        int r10 = r12.size();
        r12.add(Integer.valueOf(r7.f16861c));
        int r72 = r12.size();
        r12.add(Integer.valueOf(r8.f16858a));
        int r82 = r12.size();
        r32.append(" WHEN path=?");
        r32.append(r9);
        r32.append(" AND read_time_seconds=?");
        r32.append(r10);
        r32.append(" AND read_time_nanos=?");
        r32.append(r72);
        r32.append(" THEN ?");
        r32.append(r82);
        if (r42.length() <= 0) goto L16;
        r42.append(" OR");
    L16:
        r42.append(" (path=?");
        r42.append(r9);
        r42.append(" AND read_time_seconds=?");
        r42.append(r10);
        r42.append(" AND read_time_nanos=?");
        r42.append(r72);
        r42.append(')');
    L17:
        if (r6 == 0) goto L20;
        r22 = new p0(29, "UPDATE remote_documents SET document_type = CASE" + r32 + " ELSE NULL END WHERE" + r42, r12.toArray());
    L20:
        if (r22 == null) goto L21;
        r15.b((String) r22.f10032b, (Object[]) r22.f10033c);
        goto L2
    }

    @Override // f.InterfaceC1101b
    public void f(Object r52) {
        C1100a r53 = (C1100a) r52;
        M1.z r02 = (M1.z) this.f877b;
        M1.w r12 = (M1.w) r02.f4038w.pollFirst();
        if (r12 != null) goto L5;
        Log.w("FragmentManager", "No IntentSenders were started for " + this);
        return;
    L5:
        B.O r03 = r02.f4020c;
        String r32 = r12.f4007a;
        M1.l r04 = r03.q(r32);
        if (r04 != null) goto L8;
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + r32);
        return;
    L8:
        r04.o(r12.f4008b, r53.f11868a, r53.f11869b);
    }

    @Override // u.o0
    public u.r g(long r8, u.r r10, u.r r11, u.r r12) {
        return ((C0092q) this.f877b).g(r8, r10, r11, r12);
    }

    public void i(CancellationException r7) {
        U.d r02 = (U.d) this.f877b;
        int r12 = r02.f6956c;
        InterfaceC0305l[] r22 = new InterfaceC0305l[r12];
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r42 >= r12) goto L5;
        r22[r42] = ((C1881h) r02.f6954a[r42]).f16546b;
        r42 = r42 + 1;
    L5:
        if (r32 >= r12) goto L8;
        r22[r32].f(r7);
        r32 = r32 + 1;
        goto L5
    L8:
        if (r02.l() == false) goto L11;
        return;
    L11:
        throw new IllegalStateException("uncancelled requests present");
    }

    @Override // O5.InterfaceC0382h
    public Object k(InterfaceC0383i r32, InterfaceC1690d r42) {
        C0162t r02 = new C0162t(r32, 0);
        Object r33 = ((I.v) this.f877b).k(r02, r42);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }

    @Override // u.o0
    public long m(u.r r22, u.r r32, u.r r42) {
        return ((C0092q) this.f877b).m(r22, r32, r42);
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public void onCanceled() {
        ((CountDownLatch) this.f877b).countDown();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r32) {
        Exception r02 = r32.getException();
        C0309n r12 = (C0309n) this.f877b;
        if (r02 == null) goto L5;
        r12.resumeWith(K2.h.s(r02));
        return;
    L5:
        if (r32.isCanceled() == false) goto L7;
        r12.f(null);
        return;
    L7:
        r12.resumeWith(r32.getResult());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r12) {
        ((CountDownLatch) this.f877b).countDown();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object r12) {
        ((CountDownLatch) this.f877b).countDown();
    }

    @Override // u.o0
    public u.r p(long r8, u.r r10, u.r r11, u.r r12) {
        return ((C0092q) this.f877b).p(r8, r10, r11, r12);
    }

    @Override // a6.b
    public FileChannel q() {
        ParcelFileDescriptor r02 = (ParcelFileDescriptor) this.f877b;
        if (r02.getStatSize() != (-1)) goto L5;
        r02.close();
        throw new IllegalArgumentException("Not a file: " + r02);
    L5:
        return new ParcelFileDescriptor.AutoCloseInputStream(r02).getChannel();
    }

    @Override // u.o0
    public u.r r(u.r r22, u.r r32, u.r r42) {
        return ((C0092q) this.f877b).r(r22, r32, r42);
    }

    public s1.i s(int r12) {
        return null;
    }

    public s1.i t() {
        return null;
    }

    public String toString() {
        switch(this.f876a) {
            case 7: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return AbstractC0028w.q(new StringBuilder("<"), (String) this.f877b, '>');
    }

    public void u(float r6, float r7, float r8, float r9) {
        C1278f r02 = (C1278f) this.f877b;
        l0.r r12 = r02.o();
        long r82 = AbstractC0552a.r(C1246f.d(r02.z()) - (r8 + r6), C1246f.b(r02.z()) - (r9 + r7));
        if (C1246f.d(r82) < 0.0f) goto L9;
        if (C1246f.b(r82) < 0.0f) goto L9;
        r02.N(r82);
        r12.i(r6, r7);
        return;
    L9:
        throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
    }

    public boolean v(int r12, int r22, Bundle r32) {
        return false;
    }

    public boolean w(Object r52, Object r6) {
        r.z r02 = (r.z) this.f877b;
        Object r12 = r02.e(r52);
        if (r12 != null) goto L6;
        return false;
    L6:
        if ((r12 instanceof C1585C) == false) goto L14;
        C1585C r13 = (C1585C) r12;
        boolean r62 = r13.j(r6);
        if (r62 == true) goto L10;
    L12:
        return r62;
    L10:
        if (r13.g() == false) goto L12;
        r02.g(r52);
        goto L12
    L14:
        if (r12.equals(r6) == false) goto L17;
        r02.g(r52);
        return true;
    L17:
        return false;
    }

    public void x(Object r15) {
        r.z r02 = (r.z) this.f877b;
        long[] r12 = r02.f15089a;
        int r22 = r12.length - 2;
        if (r22 < 0) goto L23;
        int r42 = 0;
    L5:
        long r52 = r12[r42];
        if (((((~r52) << 7) & r52) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L21;
        int r7 = 8 - ((~(r42 - r22)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L20;
        if ((255 & r52) >= 128) goto L19;
        int r10 = (r42 << 3) + r9;
        Object r11 = r02.f15090b[r10];
        Object r112 = r02.f15091c[r10];
        if ((r112 instanceof C1585C) == false) goto L14;
        kotlin.jvm.internal.l.e(r112, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
        C1585C r113 = (C1585C) r112;
        r113.j(r15);
        boolean r114 = r113.g();
    L17:
        if (r114 == false) goto L19;
        r02.h(r10);
        goto L19
    L14:
        if (r112 != r15) goto L16;
        r114 = true;
        goto L17
    L16:
        r114 = false;
    L19:
        r52 = r52 >> 8;
        r9 = r9 + 1;
        goto L8
    L20:
        if (r7 == 8) goto L21;
        return;
    L21:
        if (r42 == r22) goto L31;
        r42 = r42 + 1;
        goto L5
    L31:
        return;
    }

    public void y() {
        U.d r12 = (U.d) this.f877b;
        int r42 = 0;
        int r02 = new H5.g(0, r12.f6956c - 1, 1).f2832b;
        if (r02 < 0) goto L7;
    L4:
        ((C1881h) r12.f6954a[r42]).f16546b.resumeWith(C1514n.f14137a);
        if (r42 == r02) goto L7;
        r42 = r42 + 1;
    L7:
        r12.h();
    }

    public void z(float r42, float r52, long r6) {
        l0.r r02 = ((C1278f) this.f877b).o();
        r02.i(C1243c.d(r6), C1243c.e(r6));
        r02.b(r42, r52);
        r02.i(-C1243c.d(r6), -C1243c.e(r6));
    }

    public y(int[] r23, float[] r24, float[][] r25) {
        this.f876a = 22;
        int r22 = r24.length - 1;
        C1766t[][] r42 = new C1766t[r22][];
        int r7 = 1;
        int r8 = 1;
        int r6 = 0;
    L3:
        if (r6 >= r22) goto L24;
        int r9 = r23[r6];
        int r11 = 3;
        if (r9 == 0) goto L14;
        if (r9 == 1) goto L19;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L15;
        r11 = 4;
        if (r9 == 4) goto L14;
        r11 = 5;
        if (r9 == 5) goto L14;
    L20:
        float[] r92 = r25[r6];
        int r93 = (r92.length % 2) + (r92.length / 2);
        C1766t[] r10 = new C1766t[r93];
        int r15 = 0;
    L21:
        if (r15 >= r93) goto L23;
        int r112 = r15 * 2;
        float r13 = r24[r6];
        int r12 = r6 + 1;
        float r14 = r24[r12];
        float[] r16 = r25[r6];
        float r17 = r16[r112];
        int r18 = r112 + 1;
        float r162 = r16[r18];
        float[] r122 = r25[r12];
        int r21 = r15;
        r10[r21] = new C1766t(r8, r13, r14, r17, r162, r122[r112], r122[r18]);
        r15 = r21 + 1;
        goto L21
    L23:
        r42[r6] = r10;
        r6 = r6 + 1;
        goto L3
    L15:
        if (r7 != 1) goto L19;
    L18:
        r7 = 2;
    L17:
        r8 = r7;
    L19:
        r7 = 1;
    L14:
        r8 = r11;
        goto L20
    L24:
        this.f877b = r42;
    }

    public y(Runnable r12) {
        this.f876a = 20;
        this.f877b = new CopyOnWriteArrayList();
        new HashMap();
    }

    public y(EditText r22) {
        this.f876a = 4;
        this.f877b = new I.v(r22);
    }

    public y(Context r22) {
        this.f876a = 3;
        this.f877b = r22.getApplicationContext();
    }

    public y(int r22) {
        this.f876a = r22;
        switch(r22) {
            case 8: goto L19;
            case 13: goto L17;
            case 16: goto L16;
            case 21: goto L11;
            case 24: goto L8;
            case 26: goto L6;
            default: goto L4;
        };
    L4:
        this.f877b = new CountDownLatch(1);
        return;
    L6:
        this.f877b = new ConcurrentHashMap();
        return;
    L8:
        this.f877b = new U.d(new C1881h[16]);
        return;
    L17:
        this.f877b = new AtomicLong();
        return;
    L19:
        long[] r23 = AbstractC1588F.f15003a;
        this.f877b = new r.z();
        return;
    L11:
        if (Build.VERSION.SDK_INT < 26) goto L13;
        this.f877b = new s1.k(this);
        return;
    L13:
        this.f877b = new s1.j(this);
        return;
    }

    public y(float r22, float r32, u.r r42) {
        this.f876a = 23;
        if (r42 == null) goto L5;
        Object r02 = new C2.f(r22, r32, r42);
    L6:
        this.f877b = new C0092q(r02, 15);
        return;
    L5:
        r02 = new x2.i(r22, r32);
        goto L6
    }

    public void d(int r12, s1.i r22, String r32, Bundle r42) {
    }
}
