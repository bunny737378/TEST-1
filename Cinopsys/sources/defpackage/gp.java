package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class gp implements gq {
    public final String a;
    public final int b;
    public final Map c;

    public gp(String str, int i) {
        this.a = str;
        this.b = i;
        this.c = jk8.S(new k3b("search_type", str), new k3b("query_length", String.valueOf(i)));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp)) {
            return false;
        }
        gp gpVar = (gp) obj;
        return this.a.equals(gpVar.a) && this.b == gpVar.b;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "search_query";
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("SearchQuery(searchType=", this.a, ", queryLength=", this.b, ")");
    }
}
