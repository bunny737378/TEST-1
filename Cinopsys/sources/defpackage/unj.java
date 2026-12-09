package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class unj {
    public static final tnj Companion = new tnj();
    public final Long a;
    public final String b;
    public final vkj c;
    public final String d;

    public /* synthetic */ unj(int i, vkj vkjVar, Long l, String str, String str2) {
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
            this.c = vkjVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final String a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof unj)) {
            return false;
        }
        unj unjVar = (unj) obj;
        return e77.i(this.a, unjVar.a) && e77.i(this.b, unjVar.b) && e77.i(this.c, unjVar.c) && e77.i(this.d, unjVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        vkj vkjVar = this.c;
        int iHashCode3 = (iHashCode2 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrListItemShow(id=", this.a, ", title=", this.b, ", ids=");
        sbN.append(this.c);
        sbN.append(", posterPath=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
