package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cq implements gq {
    public final String a;
    public final Map b;

    public cq(String str) {
        str.getClass();
        this.a = str;
        Map mapSingletonMap = Collections.singletonMap("feature_id", str);
        mapSingletonMap.getClass();
        this.b = mapSingletonMap;
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cq) && e77.i(this.a, ((cq) obj).a);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "tip_shown";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("TipShown(featureId=", this.a, ")");
    }
}
