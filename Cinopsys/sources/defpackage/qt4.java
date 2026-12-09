package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qt4 {
    public final int a;
    public final int b;

    public qt4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt4)) {
            return false;
        }
        qt4 qt4Var = (qt4) obj;
        return this.a == qt4Var.a && this.b == qt4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SeasonEpisodeCount(seasonNumber=", ", total=", ")");
    }
}
