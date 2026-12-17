package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import com.neartrack.familygps.R;

/* renamed from: o.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1466r {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f13896b = null;

    /* renamed from: c, reason: collision with root package name */
    public static C1466r f13897c;

    /* renamed from: a, reason: collision with root package name */
    public Q0 f13898a;

    static {
        f13896b = PorterDuff.Mode.SRC_IN;
    }

    public static synchronized C1466r a() {
        monitor-enter(C1466r.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f13897c != null) goto L9;
        c();     // Catch: Throwable -> L7
    L9:
        C1466r r12 = f13897c;     // Catch: Throwable -> L7
        monitor-exit(C1466r.class);
        return r12;
    }

    public static synchronized void c() {
        monitor-enter(C1466r.class);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (f13897c != null) goto L10;
        C1466r r22 = new C1466r();     // Catch: Throwable -> L8
        f13897c = r22;     // Catch: Throwable -> L8
        r22.f13898a = Q0.d();     // Catch: Throwable -> L8
        Q0 r23 = f13897c.f13898a;     // Catch: Throwable -> L8
        B3.E r32 = new B3.E();     // Catch: Throwable -> L8
        r32.f524a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};     // Catch: Throwable -> L8
        r32.f525b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};     // Catch: Throwable -> L8
        r32.f526c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};     // Catch: Throwable -> L8
        r32.f527d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};     // Catch: Throwable -> L8
        r32.f528e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};     // Catch: Throwable -> L8
        r32.f529f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};     // Catch: Throwable -> L8
        r23.l(r32);     // Catch: Throwable -> L8
    L10:
        monitor-exit(C1466r.class);
    }

    public static void d(Drawable r42, g5.b r52, int[] r6) {
        PorterDuff.Mode r02 = Q0.f13733h;
        int[] r03 = r42.getState();
        int[] r12 = AbstractC1463p0.f13886a;
        if (r42.mutate() == r42) goto L5;
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
        return;
    L5:
        if ((r42 instanceof LayerDrawable) == true) goto L7;
    L9:
        boolean r04 = r52.f12155b;
        if (r04 == false) goto L12;
    L15:
        PorterDuffColorFilter r13 = null;
        if (r04 == false) goto L18;
        ColorStateList r05 = (ColorStateList) r52.f12156c;
    L20:
        if (r52.f12154a == false) goto L22;
        PorterDuff.Mode r53 = (PorterDuff.Mode) r52.f12157d;
    L23:
        if (r05 == null) goto L27;
        if (r53 == null) goto L27;
        r13 = Q0.h(r05.getColorForState(r6, 0), r53);
    L27:
        r42.setColorFilter(r13);
    L29:
        if (Build.VERSION.SDK_INT > 23) goto L33;
        r42.invalidateSelf();
        return;
    L33:
        return;
    L22:
        r53 = Q0.f13733h;
        goto L23
    L18:
        r05 = null;
        goto L20
    L12:
        if (r52.f12154a == true) goto L15;
        r42.clearColorFilter();
        goto L29
    L7:
        if (r42.isStateful() == false) goto L9;
        r42.setState(new int[0]);
        r42.setState(r03);
        goto L9
    }

    public final synchronized Drawable b(Context r22, int r32) {
        monitor-enter(this);
        Drawable r23 = this.f13898a.f(r22, r32);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r23;
    L6:
        th = move-exception;
        throw th;
    }
}
