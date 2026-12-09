package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class lp implements gq {
    public final String a;
    public final Map b;

    public lp(String str) {
        str.getClass();
        this.a = str;
        Map mapSingletonMap = Collections.singletonMap("show_trakt_id", str);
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
        return (obj instanceof lp) && e77.i(this.a, ((lp) obj).a);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "show_watched";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ShowWatched(showBackendId=", this.a, ")");
    }
}
