package y1;

import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.OnSuccessListener;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.extension.style.types.PromoteId;

/* renamed from: y1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1958c implements OnSuccessListener, Expected.Transformer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17048b;

    public /* synthetic */ C1958c(Object r12, int r22) {
        this.f17047a = r22;
        this.f17048b = r12;
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public Object invoke(Object r22) {
        return PromoteId.a((PromoteId) this.f17048b, (String) r22);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object r32) {
        Object r02 = this.f17048b;
        switch(this.f17047a) {
            case 0: goto L6;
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
}
