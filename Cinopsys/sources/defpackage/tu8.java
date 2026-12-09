package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tu8 {
    public static final su8 Companion = new su8();
    public final Long a;
    public final String b;
    public final String c;
    public final nu8 d;

    public /* synthetic */ tu8(int i, Long l, String str, String str2, nu8 nu8Var) {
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
            this.d = nu8Var;
        }
    }

    public final Long a() {
        Long l = this.a;
        if (l != null) {
            return l;
        }
        nu8 nu8Var = this.d;
        if (nu8Var != null) {
            return nu8Var.a;
        }
        return null;
    }

    public final String b() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        nu8 nu8Var = this.d;
        if (nu8Var != null) {
            return nu8Var.c;
        }
        return null;
    }

    public final String c() {
        String str = this.c;
        if (str == null) {
            nu8 nu8Var = this.d;
            str = nu8Var != null ? nu8Var.j : null;
        }
        if (str == null || !edg.E0(str, "http", false)) {
            return null;
        }
        return str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu8)) {
            return false;
        }
        tu8 tu8Var = (tu8) obj;
        return e77.i(this.a, tu8Var.a) && e77.i(this.b, tu8Var.b) && e77.i(this.c, tu8Var.c) && e77.i(this.d, tu8Var.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        nu8 nu8Var = this.d;
        return iHashCode3 + (nu8Var != null ? nu8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("MdblistListCreateResponse(id=", this.a, ", slug=", this.b, ", url=");
        sbN.append(this.c);
        sbN.append(", list=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
