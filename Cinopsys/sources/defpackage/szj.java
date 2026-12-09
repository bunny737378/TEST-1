package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class szj {
    public static final rzj Companion = new rzj();
    public final vkj a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;

    public /* synthetic */ szj(int i, vkj vkjVar, String str, String str2, String str3, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = vkjVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof szj)) {
            return false;
        }
        szj szjVar = (szj) obj;
        return e77.i(this.a, szjVar.a) && e77.i(this.b, szjVar.b) && e77.i(this.c, szjVar.c) && e77.i(this.d, szjVar.d) && e77.i(this.e, szjVar.e);
    }

    public final int hashCode() {
        vkj vkjVar = this.a;
        int iHashCode = (vkjVar == null ? 0 : vkjVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrShowBrief(ids=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", posterPath=");
        tb2.A(sb, this.c, ", backdropPath=", this.d, ", statusCode=");
        return fk2.n(sb, this.e, ")");
    }
}
