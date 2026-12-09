package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class vo implements gq {
    public final String a;
    public final String b;
    public final Map c;

    public vo(String str) {
        str.getClass();
        this.a = str;
        this.b = "feature_guide_opened";
        Map mapSingletonMap = Collections.singletonMap("feature_id", str);
        mapSingletonMap.getClass();
        this.c = mapSingletonMap;
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vo) && e77.i(this.a, ((vo) obj).a);
    }

    @Override // defpackage.gq
    public final String getName() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("FeatureGuideOpened(featureId=", this.a, ")");
    }

    public /* synthetic */ vo() {
        this("");
    }
}
