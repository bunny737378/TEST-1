package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qq0 {
    public final String a;
    public final String b;
    public final String c;
    public final nr0 d;
    public final int e;

    public qq0(String str, String str2, String str3, nr0 nr0Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = nr0Var;
        this.e = i;
    }

    public static pq0 a() {
        return new pq0();
    }

    public final nr0 b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final int e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qq0)) {
            return false;
        }
        qq0 qq0Var = (qq0) obj;
        String str = qq0Var.a;
        String str2 = this.a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = qq0Var.b;
        String str4 = this.b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = qq0Var.c;
        String str6 = this.c;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        nr0 nr0Var = qq0Var.d;
        nr0 nr0Var2 = this.d;
        if (nr0Var2 == null) {
            if (nr0Var != null) {
                return false;
            }
        } else if (!nr0Var2.equals(nr0Var)) {
            return false;
        }
        int i = qq0Var.e;
        int i2 = this.e;
        if (i2 == 0) {
            return i == 0;
        }
        return lra.a(i2, i);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        nr0 nr0Var = this.d;
        int iHashCode4 = (iHashCode3 ^ (nr0Var == null ? 0 : nr0Var.hashCode())) * 1000003;
        int i = this.e;
        return iHashCode4 ^ (i != 0 ? lra.E(i) : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.a);
        sb.append(", fid=");
        sb.append(this.b);
        sb.append(", refreshToken=");
        sb.append(this.c);
        sb.append(", authToken=");
        sb.append(this.d);
        sb.append(", responseCode=");
        int i = this.e;
        if (i != 1) {
            str = i != 2 ? "null" : "BAD_CONFIG";
        } else {
            str = "OK";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
