package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qp implements gq {
    public final String a;
    public final Map b;

    public qp(String str) {
        str.getClass();
        this.a = str;
        Map mapSingletonMap = Collections.singletonMap("source", str);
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
        return (obj instanceof qp) && e77.i(this.a, ((qp) obj).a);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "support_lifetime_clicked";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("SupportLifetimeClicked(source=", this.a, ")");
    }
}
