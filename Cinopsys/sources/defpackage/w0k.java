package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w0k {
    public static final v0k Companion = new v0k();
    public final Long a;
    public final String b;
    public final String c;
    public final vkj d;

    public /* synthetic */ w0k(int i, vkj vkjVar, Long l, String str, String str2) {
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
            this.d = vkjVar;
        }
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0k)) {
            return false;
        }
        w0k w0kVar = (w0k) obj;
        return e77.i(this.a, w0kVar.a) && e77.i(this.b, w0kVar.b) && e77.i(this.c, w0kVar.c) && e77.i(this.d, w0kVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        vkj vkjVar = this.d;
        return iHashCode3 + (vkjVar != null ? vkjVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrStreamingService(id=", this.a, ", name=", this.b, ", logoPath=");
        sbN.append(this.c);
        sbN.append(", ids=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
