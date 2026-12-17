package i;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import java.lang.ref.WeakReference;

/* renamed from: i.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1156e {

    /* renamed from: A, reason: collision with root package name */
    public final int f12342A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f12343B;

    /* renamed from: C, reason: collision with root package name */
    public final W4.d f12344C;

    /* renamed from: D, reason: collision with root package name */
    public final ViewOnClickListenerC1152a f12345D;

    /* renamed from: a, reason: collision with root package name */
    public final Context f12346a;

    /* renamed from: b, reason: collision with root package name */
    public final DialogInterfaceC1157f f12347b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f12348c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f12349d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f12350e;

    /* renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f12351f;
    public Button g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f12352h;

    /* renamed from: i, reason: collision with root package name */
    public Message f12353i;
    public Button j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f12354k;

    /* renamed from: l, reason: collision with root package name */
    public Message f12355l;

    /* renamed from: m, reason: collision with root package name */
    public Button f12356m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f12357n;

    /* renamed from: o, reason: collision with root package name */
    public Message f12358o;

    /* renamed from: p, reason: collision with root package name */
    public NestedScrollView f12359p;

    /* renamed from: q, reason: collision with root package name */
    public Drawable f12360q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f12361r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f12362s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f12363t;

    /* renamed from: u, reason: collision with root package name */
    public View f12364u;

    /* renamed from: v, reason: collision with root package name */
    public ListAdapter f12365v;

    /* renamed from: w, reason: collision with root package name */
    public int f12366w;

    /* renamed from: x, reason: collision with root package name */
    public final int f12367x;

    /* renamed from: y, reason: collision with root package name */
    public final int f12368y;

    /* renamed from: z, reason: collision with root package name */
    public final int f12369z;

    public C1156e(Context r42, DialogInterfaceC1157f r52, Window r6) {
        this.f12366w = -1;
        this.f12345D = new ViewOnClickListenerC1152a(this, 0);
        this.f12346a = r42;
        this.f12347b = r52;
        this.f12348c = r6;
        W4.d r62 = new W4.d();
        r62.f7183b = new WeakReference(r52);
        this.f12344C = r62;
        TypedArray r43 = r42.obtainStyledAttributes(null, AbstractC1133a.f12209e, R.attr.alertDialogStyle, 0);
        this.f12367x = r43.getResourceId(0, 0);
        r43.getResourceId(2, 0);
        this.f12368y = r43.getResourceId(4, 0);
        r43.getResourceId(5, 0);
        this.f12369z = r43.getResourceId(7, 0);
        this.f12342A = r43.getResourceId(3, 0);
        this.f12343B = r43.getBoolean(6, true);
        r43.getDimensionPixelSize(1, 0);
        r43.recycle();
        r52.f().c(1);
    }

    public static ViewGroup a(View r22, View r32) {
        if (r22 == null) goto L4;
        if (r32 == null) goto L13;
        ViewParent r02 = r32.getParent();
        if ((r02 instanceof ViewGroup) == false) goto L13;
        ((ViewGroup) r02).removeView(r32);
    L13:
        if ((r22 instanceof ViewStub) == false) goto L16;
        r22 = ((ViewStub) r22).inflate();
    L16:
        return (ViewGroup) r22;
    L4:
        if ((r32 instanceof ViewStub) == false) goto L7;
        r32 = ((ViewStub) r32).inflate();
    L7:
        return (ViewGroup) r32;
    }

    public final void b(int r22, CharSequence r32, DialogInterface.OnClickListener r42) {
        if (r42 == null) goto L4;
        Message r43 = this.f12344C.obtainMessage(r22, r42);
    L6:
        if (r22 != (-3)) goto L8;
        this.f12357n = r32;
        this.f12358o = r43;
        return;
    L8:
        if (r22 != (-2)) goto L10;
        this.f12354k = r32;
        this.f12355l = r43;
        return;
    L10:
        if (r22 != (-1)) goto L13;
        this.f12352h = r32;
        this.f12353i = r43;
        return;
    L13:
        throw new IllegalArgumentException("Button does not exist");
    L4:
        r43 = null;
        goto L6
    }
}
