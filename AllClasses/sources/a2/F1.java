package a2;

import android.content.Context;
import android.content.SharedPreferences;
import com.mapbox.geojson.Point;
import java.util.List;
import o5.C1514n;
import org.json.JSONObject;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class F1 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f7753a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7754b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0594k f7755c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Point f7756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f7757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f7758f;

    public F1(Context r12, C0594k r22, Point r32, SharedPreferences r42, S.X r52, InterfaceC1690d r6) {
        this.f7754b = r12;
        this.f7755c = r22;
        this.f7756d = r32;
        this.f7757e = r42;
        this.f7758f = r52;
        super(1, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r9) {
        SharedPreferences r42 = this.f7757e;
        S.X r52 = this.f7758f;
        return new F1(this.f7754b, this.f7755c, this.f7756d, r42, r52, r9);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((F1) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f7753a;
        C0594k r22 = this.f7755c;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r6);
    L11:
        JSONObject r62 = new JSONObject().put("name", r22.f8377b);
        Point r03 = this.f7756d;
        JSONObject r63 = r62.put("longitude", r03.longitude()).put("latitude", r03.latitude()).put("radius", r22.f8379d);
        this.f7757e.edit().putString("place:".concat(r22.f8376a), r63.toString()).apply();
        this.f7758f.setValue("");
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r6);
        List r64 = v0.c.W(r22);
        this.f7753a = 1;
        if (K2.h.g(this.f7754b, r64, this) != r02) goto L11;
        return r02;
    }
}
