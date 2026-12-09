package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bfh {
    public static final afh Companion = new afh();
    public static final zj7[] f = {null, null, null, null, e77.H(ip7.t, new bdh(5))};
    public final Integer a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Map e;

    public /* synthetic */ bfh(int i, Integer num, String str, String str2, Integer num2, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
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
            this.d = num2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfh)) {
            return false;
        }
        bfh bfhVar = (bfh) obj;
        return e77.i(this.a, bfhVar.a) && e77.i(this.b, bfhVar.b) && e77.i(this.c, bfhVar.c) && e77.i(this.d, bfhVar.d) && e77.i(this.e, bfhVar.e);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map map = this.e;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbCatalogProvider(providerId=");
        sb.append(this.a);
        sb.append(", providerName=");
        sb.append(this.b);
        sb.append(", logoPath=");
        b3.v(this.d, this.c, ", displayPriority=", ", displayPriorities=", sb);
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
