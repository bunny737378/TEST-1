package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v49 {
    public static final u49 Companion = new u49();
    public final String a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final zs8 e;

    public /* synthetic */ v49(int i, String str, Integer num, Integer num2, String str2, zs8 zs8Var) {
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
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = zs8Var;
        }
    }

    public final zs8 a() {
        return this.e;
    }

    public final String b() {
        return this.d;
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
        if (!(obj instanceof v49)) {
            return false;
        }
        v49 v49Var = (v49) obj;
        return e77.i(this.a, v49Var.a) && e77.i(this.b, v49Var.b) && e77.i(this.c, v49Var.c) && e77.i(this.d, v49Var.d) && e77.i(this.e, v49Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        zs8 zs8Var = this.e;
        return iHashCode4 + (zs8Var != null ? zs8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MdblistShowRef(title=", this.a, ", year=", this.b, ", runtime=");
        fk2.v(this.c, ", status=", this.d, ", ids=", sbO);
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }

    public v49(String str, Integer num, Integer num2, String str2, zs8 zs8Var) {
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = str2;
        this.e = zs8Var;
    }
}
