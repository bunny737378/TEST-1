package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xcj {
    public static final wcj Companion = new wcj();
    public final Long a;
    public final String b;
    public final String c;
    public final adj d;

    public /* synthetic */ xcj(int i, Long l, String str, String str2, adj adjVar) {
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
            this.d = adjVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xcj)) {
            return false;
        }
        xcj xcjVar = (xcj) obj;
        return e77.i(this.a, xcjVar.a) && e77.i(this.b, xcjVar.b) && e77.i(this.c, xcjVar.c) && e77.i(this.d, xcjVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        adj adjVar = this.d;
        return iHashCode3 + (adjVar != null ? adjVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrCollectionDetail(id=", this.a, ", name=", this.b, ", overview=");
        sbN.append(this.c);
        sbN.append(", parts=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
