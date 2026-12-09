package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z69 {
    public static final y69 Companion = new y69();
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final zs8 g;

    public /* synthetic */ z69(int i, zs8 zs8Var, Integer num, Integer num2, String str, String str2, String str3, String str4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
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
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = zs8Var;
        }
    }

    public final zs8 a() {
        return this.g;
    }

    public final Integer b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z69)) {
            return false;
        }
        z69 z69Var = (z69) obj;
        return e77.i(this.a, z69Var.a) && e77.i(this.b, z69Var.b) && e77.i(this.c, z69Var.c) && e77.i(this.d, z69Var.d) && e77.i(this.e, z69Var.e) && e77.i(this.f, z69Var.f) && e77.i(this.g, z69Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zs8 zs8Var = this.g;
        return iHashCode6 + (zs8Var != null ? zs8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MdblistTmdbMovie(title=", this.a, ", year=", this.b, ", status=");
        b3.v(this.d, this.c, ", runtime=", ", released=", sbO);
        tb2.A(sbO, this.e, ", certification=", this.f, ", ids=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
