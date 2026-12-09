package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zve implements lwe {
    public final nx4 a;
    public final double b;

    public zve(nx4 nx4Var, double d) {
        nx4Var.getClass();
        this.a = nx4Var;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zve)) {
            return false;
        }
        zve zveVar = (zve) obj;
        return e77.i(this.a, zveVar.a) && Double.compare(this.b, zveVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SubmitEpisodeRating(episode=" + this.a + ", rating=" + this.b + ")";
    }
}
