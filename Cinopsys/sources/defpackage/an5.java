package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class an5 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public an5(String str, int i, String str2, String str3, String str4) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an5)) {
            return false;
        }
        an5 an5Var = (an5) obj;
        return this.a == an5Var.a && e77.i(this.b, an5Var.b) && e77.i(this.c, an5Var.c) && e77.i(this.d, an5Var.d) && e77.i(this.e, an5Var.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("FollowedPerson(tmdbId=", this.a, ", name=", this.b, ", headshotUrl=");
        tb2.A(sbS, this.c, ", knownFor=", this.d, ", birthday=");
        return tb2.q(sbS, this.e, ")");
    }
}
