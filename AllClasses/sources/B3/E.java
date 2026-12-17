package B3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.Menu;
import c5.EnumC0823k;
import c5.p0;
import com.google.android.gms.internal.p002firebaseauthapi.zzac;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import d5.C0986a;
import e2.C1010a;
import e2.C1014e;
import g1.AbstractC1126h;
import g2.InterfaceC1128b;
import j1.AbstractC1224a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import k2.InterfaceC1257c;
import m3.C1369d;
import m5.C1380c;
import n5.InterfaceC1406a;
import o.AbstractC1463p0;
import o.C1466r;
import o.Q0;
import o.h1;
import r4.InterfaceC1668a;
import u.AbstractC1756i;
import v3.EnumC1829e;
import y3.C1969h;
import y3.C1972k;

/* loaded from: classes.dex */
public final class E implements InterfaceC1128b, InterfaceC1668a {

    /* renamed from: a, reason: collision with root package name */
    public Object f524a;

    /* renamed from: b, reason: collision with root package name */
    public Object f525b;

    /* renamed from: c, reason: collision with root package name */
    public Object f526c;

    /* renamed from: d, reason: collision with root package name */
    public Object f527d;

    /* renamed from: e, reason: collision with root package name */
    public Object f528e;

    /* renamed from: f, reason: collision with root package name */
    public Object f529f;

    public static void a(int r42, Menu r52) {
        int r02 = AbstractC1756i.e(r42);
        int r12 = AbstractC1756i.e(r42);
        if (r12 == 0) goto L14;
        if (r12 != 1) goto L6;
        int r13 = R.string.paste;
    L15:
        r52.add(0, r02, AbstractC1756i.e(r42), r13).setShowAsAction(1);
        return;
    L6:
        if (r12 != 2) goto L8;
        r13 = R.string.cut;
        goto L15
    L8:
        if (r12 != 3) goto L11;
        r13 = R.string.selectAll;
        goto L15
    L11:
        throw new I0.f();
    L14:
        r13 = R.string.copy;
        goto L15
    }

    public static void c(Menu r12, int r22, B5.a r32) {
        if (r32 != null) goto L4;
    L6:
        if (r32 == null) goto L8;
        return;
    L8:
        if (r12.findItem(AbstractC1756i.e(r22)) == null) goto L13;
        r12.removeItem(AbstractC1756i.e(r22));
        return;
    L13:
        return;
    L4:
        if (r12.findItem(AbstractC1756i.e(r22)) != null) goto L6;
        a(r22, r12);
    }

    public static boolean d(int[] r42, int r52) {
        int r02 = r42.length;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L9;
        if (r42[r22] == r52) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static ColorStateList f(Context r52, int r6) {
        int r02 = h1.c(r52, com.neartrack.familygps.R.attr.colorControlHighlight);
        int r53 = h1.b(r52, com.neartrack.familygps.R.attr.colorButtonNormal);
        int r12 = AbstractC1224a.b(r02, r6);
        int r03 = AbstractC1224a.b(r02, r6);
        return new ColorStateList(new int[][]{h1.f13813b, h1.f13815d, h1.f13814c, h1.f13817f}, new int[]{r53, r12, r03, r6});
    }

    public static LayerDrawable h(Q0 r6, Context r7, int r8) {
        int r82 = r7.getResources().getDimensionPixelSize(r8);
        Drawable r22 = r6.f(r7, com.neartrack.familygps.R.drawable.abc_star_black_48dp);
        Drawable r62 = r6.f(r7, com.neartrack.familygps.R.drawable.abc_star_half_black_48dp);
        if ((r22 instanceof BitmapDrawable) == true) goto L5;
    L9:
        Bitmap r72 = Bitmap.createBitmap(r82, r82, Bitmap.Config.ARGB_8888);
        Canvas r42 = new Canvas(r72);
        r22.setBounds(0, 0, r82, r82);
        r22.draw(r42);
        BitmapDrawable r23 = new BitmapDrawable(r72);
        BitmapDrawable r73 = new BitmapDrawable(r72);
    L10:
        r73.setTileModeX(Shader.TileMode.REPEAT);
        if ((r62 instanceof BitmapDrawable) == true) goto L13;
    L17:
        Bitmap r43 = Bitmap.createBitmap(r82, r82, Bitmap.Config.ARGB_8888);
        Canvas r52 = new Canvas(r43);
        r62.setBounds(0, 0, r82, r82);
        r62.draw(r52);
        BitmapDrawable r63 = new BitmapDrawable(r43);
    L18:
        LayerDrawable r83 = new LayerDrawable(new Drawable[]{r23, r63, r73});
        r83.setId(0, R.id.background);
        r83.setId(1, R.id.secondaryProgress);
        r83.setId(2, R.id.progress);
        return r83;
    L13:
        if (r62.getIntrinsicWidth() != r82) goto L17;
        if (r62.getIntrinsicHeight() != r82) goto L17;
        r63 = (BitmapDrawable) r62;
        goto L18
    L5:
        if (r22.getIntrinsicWidth() != r82) goto L9;
        if (r22.getIntrinsicHeight() != r82) goto L9;
        r23 = (BitmapDrawable) r22;
        r73 = new BitmapDrawable(r23.getBitmap());
        goto L10
    }

    public static void o(Drawable r12, int r22, PorterDuff.Mode r32) {
        int[] r02 = AbstractC1463p0.f13886a;
        Drawable r13 = r12.mutate();
        if (r32 != null) goto L5;
        r32 = C1466r.f13896b;
    L5:
        PorterDuff.Mode r03 = C1466r.f13896b;
        monitor-enter(C1466r.class);
        PorterDuffColorFilter r23 = Q0.h(r22, r32);     // Catch: Throwable -> L11
        monitor-exit(C1466r.class);
        r13.setColorFilter(r23);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void b(String r22, String r32) {
        HashMap r02 = (HashMap) this.f529f;
        if (r02 == null) goto L7;
        r02.put(r22, r32);
        return;
    L7:
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }

    public C1010a e() {
        if (((String) this.f524a) != null) goto L5;
        String r02 = " transportName";
    L7:
        if (((C1014e) this.f526c) != null) goto L10;
        r02 = r02.concat(" encodedPayload");
    L10:
        if (((Long) this.f527d) != null) goto L13;
        r02 = S0.r.q(r02, " eventMillis");
    L13:
        if (((Long) this.f528e) != null) goto L16;
        r02 = S0.r.q(r02, " uptimeMillis");
    L16:
        if (((HashMap) this.f529f) != null) goto L19;
        r02 = S0.r.q(r02, " autoMetadata");
    L19:
        if (r02.isEmpty() == false) goto L23;
        return new C1010a((String) this.f524a, (Integer) this.f525b, (C1014e) this.f526c, ((Long) this.f527d).longValue(), ((Long) this.f528e).longValue(), (HashMap) this.f529f);
    L23:
        throw new IllegalStateException("Missing required properties:".concat(r02));
    L5:
        r02 = "";
        goto L7
    }

    public P g(int r32) {
        HashMap r02 = (HashMap) this.f525b;
        P r12 = (P) r02.get(Integer.valueOf(r32));
        if (r12 != null) goto L6;
        P r13 = new P();
        r02.put(Integer.valueOf(r32), r13);
        return r13;
    L6:
        return r12;
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        return new j2.h((Context) ((L3.c) this.f524a).f3528b, (f2.f) ((InterfaceC1406a) this.f525b).get(), (InterfaceC1257c) ((InterfaceC1406a) this.f526c).get(), (j2.d) ((B.O) this.f527d).get(), (Executor) ((InterfaceC1406a) this.f528e).get(), (l2.c) ((InterfaceC1406a) this.f529f).get(), new C1380c());
    }

    public ColorStateList i(Context r9, int r10) {
        if (r10 != com.neartrack.familygps.R.drawable.abc_edit_text_material) goto L7;
        return AbstractC1126h.getColorStateList(r9, com.neartrack.familygps.R.color.abc_tint_edittext);
    L7:
        if (r10 != com.neartrack.familygps.R.drawable.abc_switch_track_mtrl_alpha) goto L11;
        return AbstractC1126h.getColorStateList(r9, com.neartrack.familygps.R.color.abc_tint_switch_track);
    L11:
        if (r10 != com.neartrack.familygps.R.drawable.abc_switch_thumb_material) goto L21;
        int[][] r02 = new int[3][];
        int[] r102 = new int[3];
        ColorStateList r32 = h1.d(r9, com.neartrack.familygps.R.attr.colorSwitchThumbNormal);
        if (r32 != null) goto L15;
    L17:
        r02[0] = h1.f13813b;
        r102[0] = h1.b(r9, com.neartrack.familygps.R.attr.colorSwitchThumbNormal);
        r02[1] = h1.f13816e;
        r102[1] = h1.c(r9, com.neartrack.familygps.R.attr.colorControlActivated);
        r02[2] = h1.f13817f;
        r102[2] = h1.c(r9, com.neartrack.familygps.R.attr.colorSwitchThumbNormal);
    L19:
        return new ColorStateList(r02, r102);
    L15:
        if (r32.isStateful() == false) goto L17;
        int[] r22 = h1.f13813b;
        r02[0] = r22;
        r102[0] = r32.getColorForState(r22, 0);
        r02[1] = h1.f13816e;
        r102[1] = h1.c(r9, com.neartrack.familygps.R.attr.colorControlActivated);
        r02[2] = h1.f13817f;
        r102[2] = r32.getDefaultColor();
        goto L19
    L21:
        if (r10 != com.neartrack.familygps.R.drawable.abc_btn_default_mtrl_shape) goto L25;
        return f(r9, h1.c(r9, com.neartrack.familygps.R.attr.colorButtonNormal));
    L25:
        if (r10 != com.neartrack.familygps.R.drawable.abc_btn_borderless_material) goto L29;
        return f(r9, 0);
    L29:
        if (r10 != com.neartrack.familygps.R.drawable.abc_btn_colored_material) goto L33;
        return f(r9, h1.c(r9, com.neartrack.familygps.R.attr.colorAccent));
    L33:
        if (r10 == com.neartrack.familygps.R.drawable.abc_spinner_mtrl_am_alpha) goto L56;
        if (r10 == com.neartrack.familygps.R.drawable.abc_spinner_textfield_background_material) goto L56;
        if (d((int[]) this.f525b, r10) == false) goto L42;
        return h1.d(r9, com.neartrack.familygps.R.attr.colorControlNormal);
    L42:
        if (d((int[]) this.f528e, r10) == false) goto L46;
        return AbstractC1126h.getColorStateList(r9, com.neartrack.familygps.R.color.abc_tint_default);
    L46:
        if (d((int[]) this.f529f, r10) == false) goto L50;
        return AbstractC1126h.getColorStateList(r9, com.neartrack.familygps.R.color.abc_tint_btn_checkable);
    L50:
        if (r10 == com.neartrack.familygps.R.drawable.abc_seekbar_thumb_material) goto L52;
        return null;
    L52:
        return AbstractC1126h.getColorStateList(r9, com.neartrack.familygps.R.color.abc_tint_seek_thumb);
    L56:
        return AbstractC1126h.getColorStateList(r9, com.neartrack.familygps.R.color.abc_tint_spinner);
    }

    public boolean j(int r12) {
        if (l(r12) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void k(C0986a r7) {
        EnumC0823k r02 = r7.f11127d.v();
        I2.b.z(1, "GrpcCallProvider", "Current gRPC connectivity state: " + r02, new Object[0]);
        if (((B.O) this.f527d) == null) goto L6;
        I2.b.z(1, "GrpcCallProvider", "Clearing the connectivityAttemptTimer", new Object[0]);
        ((B.O) this.f527d).k();
        this.f527d = null;
    L6:
        if (r02 != EnumC0823k.f9998a) goto L8;
        I2.b.z(1, "GrpcCallProvider", "Setting the connectivityAttemptTimer", new Object[0]);
        this.f527d = ((C3.g) this.f525b).a(C3.f.f923n, 15000, new C(this, r7, 1));
    L8:
        r7.w(r02, new C(this, r7, 2));
    }

    public x3.H l(int r32) {
        P r02 = (P) ((HashMap) this.f525b).get(Integer.valueOf(r32));
        if (r02 == null) goto L8;
        if (r02.f571a == 0) goto L8;
        return null;
    L8:
        return (x3.H) ((HashMap) ((L) this.f524a).f555f).get(Integer.valueOf(r32));
    }

    public void m(int r52, C1969h r6, C1972k r7) {
        if (j(r52) == true) goto L5;
        return;
    L5:
        P r02 = g(r52);
        boolean r12 = ((x2.i) ((L) this.f524a).f552c).C(r52).f13416a.a(r6);
        HashMap r32 = r02.f572b;
        if (r12 == false) goto L8;
        EnumC1829e r13 = EnumC1829e.f16185a;
        r02.f573c = true;
        r32.put(r6, r13);
    L9:
        Set r03 = (Set) ((HashMap) this.f527d).get(r6);
        if (r03 != null) goto L12;
        r03 = new HashSet();
        ((HashMap) this.f527d).put(r6, r03);
    L12:
        r03.add(Integer.valueOf(r52));
        if (r7 == null) goto L16;
        ((HashMap) this.f526c).put(r6, r7);
        return;
    L16:
        return;
    L8:
        r02.f573c = true;
        r32.remove(r6);
        goto L9
    }

    public void n(int r52) {
        HashMap r02 = (HashMap) this.f525b;
        if (r02.get(Integer.valueOf(r52)) != null) goto L5;
    L8:
        boolean r12 = false;
    L9:
        D5.b.B(r12, "Should only reset active targets", new Object[0]);
        r02.put(Integer.valueOf(r52), new P());
        Iterator r03 = ((x2.i) ((L) this.f524a).f552c).C(r52).iterator();
    L10:
        C1369d r13 = (C1369d) r03;
        if (((Iterator) r13.f13415b).hasNext() == false) goto L13;
        m(r52, (C1969h) r13.next(), null);
        goto L10
    L13:
        return;
    L5:
        if (((P) r02.get(Integer.valueOf(r52))).f571a != 0) goto L8;
        r12 = true;
        goto L9
    }

    public Task p(String r42, Boolean r52, RecaptchaAction r6) {
        String r12 = "*";
        if (zzac.zzc(r42) == false) goto L5;
        r42 = "*";
    L5:
        Task r02 = q(r42);
        if (r52.booleanValue() == true) goto L9;
        if (r02 == null) goto L9;
    L19:
        return r02.continueWithTask(new L3.c(this, r6));
    L9:
        if (zzac.zzc(r42) == true) goto L13;
        r12 = r42;
    L13:
        if (r52.booleanValue() == true) goto L17;
        Task r43 = q(r12);
        if (r43 == null) goto L17;
    L16:
        r02 = r43;
    L17:
        FirebaseAuth r44 = (FirebaseAuth) this.f528e;
        r43 = r44.f10656e.zza(r44.f10659i, "RECAPTCHA_ENTERPRISE").continueWithTask(new p0(this, r12));
        goto L16
    }

    public Task q(String r32) {
        Object r02 = this.f524a;
        monitor-enter(r02);
        Task r33 = (Task) ((HashMap) this.f525b).get(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r33;
    L7:
        th = move-exception;
        throw th;
    }
}
