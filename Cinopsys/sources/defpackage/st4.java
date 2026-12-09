package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class st4 {
    public final String a;
    public final int b;

    public st4(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st4)) {
            return false;
        }
        st4 st4Var = (st4) obj;
        return e77.i(this.a, st4Var.a) && this.b == st4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("ShowAiredEpisodeCount(showBackendId=", this.a, ", totalAired=", this.b, ")");
    }
}
