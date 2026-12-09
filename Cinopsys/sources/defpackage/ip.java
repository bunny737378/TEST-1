package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ip implements gq {
    public final String a;
    public final int b;
    public final Map c;

    public ip(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = jk8.S(new k3b("show_trakt_id", str), new k3b("season_number", String.valueOf(i)));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ip)) {
            return false;
        }
        ip ipVar = (ip) obj;
        return e77.i(this.a, ipVar.a) && this.b == ipVar.b;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "season_watched";
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("SeasonWatched(showBackendId=", this.a, ", seasonNumber=", this.b, ")");
    }
}
