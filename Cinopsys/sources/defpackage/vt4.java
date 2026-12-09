package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vt4 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public vt4(int i, int i2, String str, String str2, String str3) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt4)) {
            return false;
        }
        vt4 vt4Var = (vt4) obj;
        return e77.i(this.a, vt4Var.a) && this.b == vt4Var.b && this.c == vt4Var.c && e77.i(this.d, vt4Var.d) && e77.i(this.e, vt4Var.e);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("WatchedEpisodeInfo(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        fk2.u(this.c, ", title=", this.d, ", watchedAt=", sbN);
        return tb2.q(sbN, this.e, ")");
    }
}
