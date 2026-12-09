package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ucj {
    public static final tcj Companion = new tcj();
    public static final zj7[] e = {null, null, null, e77.H(ip7.t, new avi(16))};
    public final Long a;
    public final String b;
    public final String c;
    public final List d;

    public /* synthetic */ ucj(int i, Long l, String str, String str2, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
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
            this.d = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ucj)) {
            return false;
        }
        ucj ucjVar = (ucj) obj;
        return e77.i(this.a, ucjVar.a) && e77.i(this.b, ucjVar.b) && e77.i(this.c, ucjVar.c) && e77.i(this.d, ucjVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrCollection(id=", this.a, ", name=", this.b, ", overview=");
        sbN.append(this.c);
        sbN.append(", parts=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
