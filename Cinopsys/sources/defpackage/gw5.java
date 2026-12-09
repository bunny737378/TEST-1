package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gw5 {
    public final String a;
    public final int b;
    public final int c;

    public gw5(int i, int i2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw5)) {
            return false;
        }
        gw5 gw5Var = (gw5) obj;
        return e77.i(this.a, gw5Var.a) && this.b == gw5Var.b && this.c == gw5Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("GenreFrequency(genreName=", this.b, this.a, ", genreId=", ", appearanceCount="), this.c, ")");
    }
}
