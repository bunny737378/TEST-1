package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vci {
    public static final uci Companion = new uci();
    public final Double a;
    public final Integer b;
    public final String c;

    public /* synthetic */ vci(int i, Double d, Integer num, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vci)) {
            return false;
        }
        vci vciVar = (vci) obj;
        return e77.i(this.a, vciVar.a) && e77.i(this.b, vciVar.b) && e77.i(this.c, vciVar.c);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraktSourceRating(rating=");
        sb.append(this.a);
        sb.append(", votes=");
        sb.append(this.b);
        sb.append(", link=");
        return tb2.q(sb, this.c, ")");
    }
}
