package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zo implements gq {
    public final String a;
    public final Map b;

    public zo(String str) {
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
        if (this != obj) {
            return (obj instanceof zo) && this.a.equals(((zo) obj).a);
        }
        return true;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "new_feature_opened";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("NewFeatureOpened(featureId=", this.a, ")");
    }
}
