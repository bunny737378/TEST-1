package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qb6 {
    public final wh9 a;
    public final Integer b;
    public final String c;
    public final String d;

    public qb6(wh9 wh9Var, Integer num, String str, String str2) {
        str2.getClass();
        this.a = wh9Var;
        this.b = num;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qb6)) {
            return false;
        }
        qb6 qb6Var = (qb6) obj;
        return this.a == qb6Var.a && e77.i(this.b, qb6Var.b) && e77.i(this.c, qb6Var.c) && e77.i(this.d, qb6Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        return this.d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeroPoster(mediaType=");
        sb.append(this.a);
        sb.append(", tmdbId=");
        sb.append(this.b);
        sb.append(", posterUrl=");
        return cg5.r(sb, this.c, ", backendId=", this.d, ")");
    }
}
