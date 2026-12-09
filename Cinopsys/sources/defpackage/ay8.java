package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ay8 {
    public static final zx8 Companion = new zx8();
    public final String a;
    public final Integer b;
    public final Integer c;
    public final zs8 d;

    public /* synthetic */ ay8(int i, String str, Integer num, Integer num2, zs8 zs8Var) {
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
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = zs8Var;
        }
    }

    public final zs8 a() {
        return this.d;
    }

    public final Integer b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final Integer d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay8)) {
            return false;
        }
        ay8 ay8Var = (ay8) obj;
        return e77.i(this.a, ay8Var.a) && e77.i(this.b, ay8Var.b) && e77.i(this.c, ay8Var.c) && e77.i(this.d, ay8Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        zs8 zs8Var = this.d;
        return iHashCode3 + (zs8Var != null ? zs8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MdblistMovieRef(title=", this.a, ", year=", this.b, ", runtime=");
        sbO.append(this.c);
        sbO.append(", ids=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }

    public ay8(String str, Integer num, Integer num2, zs8 zs8Var) {
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = zs8Var;
    }
}
