package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pwd implements ywd {
    public final int a;
    public final double b;

    public pwd(double d, int i) {
        this.a = i;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pwd)) {
            return false;
        }
        pwd pwdVar = (pwd) obj;
        return this.a == pwdVar.a && Double.compare(this.b, pwdVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SubmitEpisodeRating(episodeNumber=" + this.a + ", rating=" + this.b + ")";
    }
}
