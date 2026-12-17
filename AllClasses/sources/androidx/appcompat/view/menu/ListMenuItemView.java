package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import java.util.WeakHashMap;
import l0.C1278f;
import n.l;
import n.n;
import n.z;
import r1.N;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements z, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a, reason: collision with root package name */
    public n f8735a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f8736b;

    /* renamed from: c, reason: collision with root package name */
    public RadioButton f8737c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f8738d;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f8739e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f8740f;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f8741l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f8742m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f8743n;

    /* renamed from: o, reason: collision with root package name */
    public final Drawable f8744o;

    /* renamed from: p, reason: collision with root package name */
    public final int f8745p;

    /* renamed from: q, reason: collision with root package name */
    public final Context f8746q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f8747r;

    /* renamed from: s, reason: collision with root package name */
    public final Drawable f8748s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f8749t;

    /* renamed from: u, reason: collision with root package name */
    public LayoutInflater f8750u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8751v;

    public ListMenuItemView(Context r52, AttributeSet r6) {
        super(r52, r6);
        C1278f r62 = C1278f.A(getContext(), r6, AbstractC1133a.f12220r, R.attr.listMenuViewStyle);
        this.f8744o = r62.t(5);
        TypedArray r02 = (TypedArray) r62.f13046b;
        this.f8745p = r02.getResourceId(1, -1);
        this.f8747r = r02.getBoolean(7, false);
        this.f8746q = r52;
        this.f8748s = r62.t(8);
        TypedArray r53 = r52.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f8749t = r53.hasValue(0);
        r62.G();
        r53.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f8750u != null) goto L6;
        this.f8750u = LayoutInflater.from(getContext());
    L6:
        return this.f8750u;
    }

    private void setSubMenuArrowVisible(boolean r22) {
        ImageView r02 = this.f8741l;
        if (r02 == null) goto L9;
        if (r22 == false) goto L6;
        int r23 = 0;
    L7:
        r02.setVisibility(r23);
        return;
    L6:
        r23 = 8;
        goto L7
    }

    @Override // n.z
    public final void a(n r11) {
        this.f8735a = r11;
        int r22 = 0;
        if (r11.isVisible() == false) goto L5;
        int r02 = 0;
    L6:
        setVisibility(r02);
        setTitle(r11.f13552e);
        setCheckable(r11.isCheckable());
        if (r11.f13559n.o() == true) goto L9;
    L14:
        boolean r03 = false;
    L15:
        r11.f13559n.n();
        if (r03 == false) goto L28;
        n r04 = this.f8735a;
        if (r04.f13559n.o() == true) goto L20;
    L25:
        boolean r05 = false;
    L26:
        if (r05 == false) goto L28;
    L29:
        if (r22 != 0) goto L56;
        TextView r06 = this.f8740f;
        n r42 = this.f8735a;
        if (r42.f13559n.n() == false) goto L33;
        char r52 = r42.j;
    L34:
        if (r52 != 0) goto L36;
        String r12 = "";
    L54:
        r06.setText(r12);
        goto L56
    L36:
        l r6 = r42.f13559n;
        Resources r7 = r6.f13520a.getResources();
        StringBuilder r8 = new StringBuilder();
        if (ViewConfiguration.get(r6.f13520a).hasPermanentMenuKey() == false) goto L40;
        r8.append(r7.getString(R.string.abc_prepend_shortcut_label));
    L40:
        if (r6.n() == false) goto L42;
        int r43 = r42.f13556k;
    L43:
        n.c(r8, r43, 65536, r7.getString(R.string.abc_menu_meta_shortcut_label));
        n.c(r8, r43, 4096, r7.getString(R.string.abc_menu_ctrl_shortcut_label));
        n.c(r8, r43, 2, r7.getString(R.string.abc_menu_alt_shortcut_label));
        n.c(r8, r43, 1, r7.getString(R.string.abc_menu_shift_shortcut_label));
        n.c(r8, r43, 4, r7.getString(R.string.abc_menu_sym_shortcut_label));
        n.c(r8, r43, 8, r7.getString(R.string.abc_menu_function_shortcut_label));
        if (r52 != '\b') goto L46;
        r8.append(r7.getString(R.string.abc_menu_delete_shortcut_label));
    L53:
        r12 = r8.toString();
        goto L54
    L46:
        if (r52 != '\n') goto L48;
        r8.append(r7.getString(R.string.abc_menu_enter_shortcut_label));
        goto L53
    L48:
        if (r52 == ' ') goto L50;
        r8.append(r52);
        goto L53
    L50:
        r8.append(r7.getString(R.string.abc_menu_space_shortcut_label));
        goto L53
    L42:
        r43 = r42.f13555i;
        goto L43
    L33:
        r52 = r42.f13554h;
    L56:
        if (this.f8740f.getVisibility() == r22) goto L58;
        this.f8740f.setVisibility(r22);
    L58:
        setIcon(r11.getIcon());
        setEnabled(r11.isEnabled());
        setSubMenuArrowVisible(r11.hasSubMenu());
        setContentDescription(r11.f13562q);
        return;
    L20:
        if (r04.f13559n.n() == false) goto L22;
        char r07 = r04.j;
    L23:
        if (r07 == 0) goto L25;
        r05 = true;
        goto L26
    L22:
        r07 = r04.f13554h;
    L28:
        r22 = 8;
        goto L29
    L9:
        if (r11.f13559n.n() == false) goto L11;
        char r08 = r11.j;
    L12:
        if (r08 == 0) goto L14;
        r03 = true;
        goto L15
    L11:
        r08 = r11.f13554h;
        goto L12
    L5:
        r02 = 8;
        goto L6
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect r52) {
        ImageView r02 = this.f8742m;
        if (r02 != null) goto L5;
        return;
    L5:
        if (r02.getVisibility() != 0) goto L9;
        LinearLayout.LayoutParams r03 = (LinearLayout.LayoutParams) this.f8742m.getLayoutParams();
        int r12 = r52.top;
        r52.top = ((this.f8742m.getHeight() + r03.topMargin) + r03.bottomMargin) + r12;
        return;
    }

    @Override // n.z
    public n getItemData() {
        return this.f8735a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap r02 = N.f15274a;
        setBackground(this.f8744o);
        TextView r03 = (TextView) findViewById(R.id.title);
        this.f8738d = r03;
        int r22 = this.f8745p;
        if (r22 == (-1)) goto L5;
        r03.setTextAppearance(this.f8746q, r22);
    L5:
        this.f8740f = (TextView) findViewById(R.id.shortcut);
        ImageView r04 = (ImageView) findViewById(R.id.submenuarrow);
        this.f8741l = r04;
        if (r04 == null) goto L8;
        r04.setImageDrawable(this.f8748s);
    L8:
        this.f8742m = (ImageView) findViewById(R.id.group_divider);
        this.f8743n = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r42, int r52) {
        if (this.f8736b != null) goto L5;
    L11:
        super.onMeasure(r42, r52);
        return;
    L5:
        if (this.f8747r == false) goto L11;
        ViewGroup.LayoutParams r02 = getLayoutParams();
        LinearLayout.LayoutParams r12 = (LinearLayout.LayoutParams) this.f8736b.getLayoutParams();
        int r03 = r02.height;
        if (r03 <= 0) goto L11;
        if (r12.width > 0) goto L11;
        r12.width = r03;
        goto L11
    }

    public void setCheckable(boolean r52) {
        if (r52 == true) goto L9;
        if (this.f8737c != null) goto L9;
        if (this.f8739e != null) goto L9;
        return;
    L9:
        if ((this.f8735a.f13569x & 4) == 0) goto L18;
        if (this.f8737c != null) goto L16;
        RadioButton r02 = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
        this.f8737c = r02;
        LinearLayout r32 = this.f8743n;
        if (r32 == null) goto L15;
        r32.addView(r02, -1);
        goto L16
    L15:
        addView(r02, -1);
    L16:
        CompoundButton r03 = this.f8737c;
        View r12 = this.f8739e;
    L25:
        if (r52 == false) goto L33;
        r03.setChecked(this.f8735a.isChecked());
        if (r03.getVisibility() == 0) goto L29;
        r03.setVisibility(0);
    L29:
        if (r12 != null) goto L31;
        return;
    L31:
        if (r12.getVisibility() == 8) goto L41;
        r12.setVisibility(8);
        return;
    L41:
        return;
    L33:
        CheckBox r53 = this.f8739e;
        if (r53 == null) goto L36;
        r53.setVisibility(8);
    L36:
        RadioButton r54 = this.f8737c;
        if (r54 == null) goto L43;
        r54.setVisibility(8);
        return;
    L43:
        return;
    L18:
        if (this.f8739e != null) goto L23;
        CheckBox r04 = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
        this.f8739e = r04;
        LinearLayout r33 = this.f8743n;
        if (r33 == null) goto L22;
        r33.addView(r04, -1);
        goto L23
    L22:
        addView(r04, -1);
    L23:
        r03 = this.f8739e;
        r12 = this.f8737c;
        goto L25
    }

    public void setChecked(boolean r52) {
        if ((this.f8735a.f13569x & 4) == 0) goto L12;
        if (this.f8737c != null) goto L10;
        RadioButton r02 = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, this, false);
        this.f8737c = r02;
        LinearLayout r22 = this.f8743n;
        if (r22 == null) goto L9;
        r22.addView(r02, -1);
        goto L10
    L9:
        addView(r02, -1);
    L10:
        CompoundButton r03 = this.f8737c;
    L18:
        r03.setChecked(r52);
        return;
    L12:
        if (this.f8739e != null) goto L17;
        CheckBox r04 = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, this, false);
        this.f8739e = r04;
        LinearLayout r23 = this.f8743n;
        if (r23 == null) goto L16;
        r23.addView(r04, -1);
        goto L17
    L16:
        addView(r04, -1);
    L17:
        r03 = this.f8739e;
        goto L18
    }

    public void setForceShowIcon(boolean r12) {
        this.f8751v = r12;
        this.f8747r = r12;
    }

    public void setGroupDividerEnabled(boolean r32) {
        ImageView r02 = this.f8742m;
        if (r02 != null) goto L5;
        return;
    L5:
        if (this.f8749t == true) goto L8;
        if (r32 == false) goto L8;
        int r33 = 0;
    L9:
        r02.setVisibility(r33);
        return;
    L8:
        r33 = 8;
        goto L9
    }

    public void setIcon(Drawable r52) {
        this.f8735a.f13559n.getClass();
        boolean r02 = this.f8751v;
        if (r02 == false) goto L5;
    L7:
        ImageView r12 = this.f8736b;
        if (r12 != null) goto L14;
        if (r52 != null) goto L14;
        if (this.f8747r == true) goto L14;
        return;
    L14:
        if (r12 != null) goto L19;
        ImageView r13 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, this, false);
        this.f8736b = r13;
        LinearLayout r32 = this.f8743n;
        if (r32 == null) goto L18;
        r32.addView(r13, 0);
        goto L19
    L18:
        addView(r13, 0);
    L19:
        if (r52 == null) goto L21;
    L24:
        ImageView r14 = this.f8736b;
        if (r02 == true) goto L28;
        r52 = null;
    L28:
        r14.setImageDrawable(r52);
        if (this.f8736b.getVisibility() == 0) goto L33;
        this.f8736b.setVisibility(0);
        return;
    L33:
        return;
    L21:
        if (this.f8747r == true) goto L24;
        this.f8736b.setVisibility(8);
        return;
    L5:
        if (this.f8747r == true) goto L7;
    }

    public void setTitle(CharSequence r22) {
        if (r22 == null) goto L7;
        this.f8738d.setText(r22);
        if (this.f8738d.getVisibility() == 0) goto L10;
        this.f8738d.setVisibility(0);
        return;
    L10:
        return;
    L7:
        if (this.f8738d.getVisibility() == 8) goto L12;
        this.f8738d.setVisibility(8);
        return;
    }
}
