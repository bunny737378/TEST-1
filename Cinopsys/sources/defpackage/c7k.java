package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c7k {
    public static final b7k Companion = new b7k();
    public static final zj7[] f = {null, null, null, null, e77.H(ip7.t, new o2k((byte) 13))};
    public final int a;
    public final String b;
    public final Double c;
    public final String d;
    public final List e;

    public /* synthetic */ c7k(int i, int i2, Double d, String str, String str2, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, a7k.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7k)) {
            return false;
        }
        c7k c7kVar = (c7k) obj;
        return this.a == c7kVar.a && e77.i(this.b, c7kVar.b) && e77.i(this.c, c7kVar.c) && e77.i(this.d, c7kVar.d) && e77.i(this.e, c7kVar.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.e;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("WetrakrWriteSeason(number=", this.a, ", status=", this.b, ", rating=");
        sbS.append(this.c);
        sbS.append(", ratedAt=");
        sbS.append(this.d);
        sbS.append(", episodes=");
        return ee6.i(")", sbS, this.e);
    }

    public c7k(int i, String str, Double d, String str2, ArrayList arrayList) {
        this.a = i;
        this.b = str;
        this.c = d;
        this.d = str2;
        this.e = arrayList;
    }
}
