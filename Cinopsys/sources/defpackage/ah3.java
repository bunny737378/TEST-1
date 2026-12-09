package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ah3 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;

    public ah3(int i, Integer num, String str, String str2, String str3) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ah3)) {
            return false;
        }
        ah3 ah3Var = (ah3) obj;
        return this.a == ah3Var.a && e77.i(this.b, ah3Var.b) && e77.i(this.c, ah3Var.c) && e77.i(this.d, ah3Var.d) && e77.i(this.e, ah3Var.e);
    }

    public final int hashCode() {
        int iE = bjb.e(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("CreditPerson(id=", this.a, ", name=", this.b, ", role=");
        tb2.A(sbS, this.c, ", profileUrl=", this.d, ", episodeCount=");
        return fk2.n(sbS, this.e, ")");
    }
}
