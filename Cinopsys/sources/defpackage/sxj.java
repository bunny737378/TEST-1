package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sxj {
    public static final rxj Companion = new rxj();
    public final Long a;
    public final vkj b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ sxj(int i, vkj vkjVar, Long l, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vkjVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
    }

    public final String a() {
        return this.e;
    }

    public final Long b() {
        return this.a;
    }

    public final vkj c() {
        return this.b;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sxj)) {
            return false;
        }
        sxj sxjVar = (sxj) obj;
        return e77.i(this.a, sxjVar.a) && e77.i(this.b, sxjVar.b) && e77.i(this.c, sxjVar.c) && e77.i(this.d, sxjVar.d) && e77.i(this.e, sxjVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        vkj vkjVar = this.b;
        int iHashCode2 = (iHashCode + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrRatedShow(id=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", posterPath=", this.d, ", backdropPath=");
        return tb2.q(sb, this.e, ")");
    }
}
