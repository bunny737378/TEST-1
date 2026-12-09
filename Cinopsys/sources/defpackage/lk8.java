package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lk8 {
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final ea8 e;
    public final int f;

    public lk8(String str, Integer num, String str2, String str3, ea8 ea8Var, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = ea8Var;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk8)) {
            return false;
        }
        lk8 lk8Var = (lk8) obj;
        return e77.i(this.a, lk8Var.a) && e77.i(this.b, lk8Var.b) && e77.i(this.c, lk8Var.c) && e77.i(this.d, lk8Var.d) && this.e.equals(lk8Var.e) && this.f == lk8Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        String str = this.d;
        return Integer.hashCode(this.f) + ((this.e.q.hashCode() + ((iE + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("Marathon(backendId=", this.a, ", tmdbId=", this.b, ", title=");
        tb2.A(sbO, this.c, ", posterUrl=", this.d, ", date=");
        sbO.append(this.e);
        sbO.append(", episodes=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
