package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wn9 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final Integer e;

    public wn9(int i, int i2, Integer num, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wn9)) {
            return false;
        }
        wn9 wn9Var = (wn9) obj;
        return e77.i(this.a, wn9Var.a) && this.b == wn9Var.b && this.c == wn9Var.c && e77.i(this.d, wn9Var.d) && e77.i(this.e, wn9Var.e);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("TargetEpisode(showId=", this.b, this.a, ", season=", ", number=");
        fk2.u(this.c, ", title=", this.d, ", year=", sbN);
        return fk2.n(sbN, this.e, ")");
    }
}
