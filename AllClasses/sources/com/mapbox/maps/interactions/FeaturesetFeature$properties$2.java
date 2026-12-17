package com.mapbox.maps.interactions;

import B5.a;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class FeaturesetFeature$properties$2 extends m implements a {
    final /* synthetic */ FeaturesetFeature<FS> this$0;

    public FeaturesetFeature$properties$2(FeaturesetFeature<FS> r12) {
        this.this$0 = r12;
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final JSONObject invoke() {
        JsonObject r02 = this.this$0.getOriginalFeature$sdk_base_release().properties();
        if (r02 == null) goto L6;
        return new JSONObject(r02.toString());
    L6:
        return new JSONObject();
    }
}
