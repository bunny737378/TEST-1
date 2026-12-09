package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lbf {
    public static final kbf Companion = new kbf();
    public final Long a;
    public final String b;
    public final String c;

    public /* synthetic */ lbf(int i, Long l, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbf)) {
            return false;
        }
        lbf lbfVar = (lbf) obj;
        return e77.i(this.a, lbfVar.a) && e77.i(this.b, lbfVar.b) && e77.i(this.c, lbfVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(bvc.n("SimklListEpisodeIds(simkl=", this.a, ", tvdb=", this.b, ", anidb="), this.c, ")");
    }
}
