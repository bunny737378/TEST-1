package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f89 {
    public static final e89 Companion = new e89();
    public final String a;
    public final String b;
    public final String c;
    public final q79 d;
    public final Integer e;
    public final Integer f;
    public final Long g;
    public final wa7 h;

    public /* synthetic */ f89(int i, String str, String str2, String str3, q79 q79Var, Integer num, Integer num2, Long l, wa7 wa7Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = q79Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = wa7Var;
        }
    }

    public final String a() {
        String str = this.a;
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public final String b() {
        return this.c;
    }

    public final Integer c() {
        q79 q79Var = this.d;
        if (q79Var != null) {
            return q79Var.a;
        }
        return null;
    }

    public final String d() {
        String str = this.b;
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return a();
    }

    public final String e() {
        String strD;
        wa7 wa7Var = this.h;
        zb7 zb7Var = wa7Var instanceof zb7 ? (zb7) wa7Var : null;
        if (zb7Var != null) {
            if (zb7Var instanceof mb7) {
                zb7Var = null;
            }
            if (zb7Var != null && (strD = zb7Var.d()) != null && !xcg.X0(strD)) {
                return strD;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f89)) {
            return false;
        }
        f89 f89Var = (f89) obj;
        return e77.i(this.a, f89Var.a) && e77.i(this.b, f89Var.b) && e77.i(this.c, f89Var.c) && e77.i(this.d, f89Var.d) && e77.i(this.e, f89Var.e) && e77.i(this.f, f89Var.f) && e77.i(this.g, f89Var.g) && e77.i(this.h, f89Var.h);
    }

    public final Long f() {
        Long l = this.g;
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        return l;
    }

    public final Integer g() {
        Integer num = this.f;
        if (num != null) {
            return num;
        }
        Integer numC = c();
        if (numC != null) {
            int iIntValue = numC.intValue();
            Integer num2 = this.e;
            if (num2 != null) {
                return Integer.valueOf(zsk.u(iIntValue - num2.intValue(), 0, iIntValue));
            }
        }
        return null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        q79 q79Var = this.d;
        int iHashCode4 = (iHashCode3 + (q79Var == null ? 0 : q79Var.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.g;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        wa7 wa7Var = this.h;
        return iHashCode7 + (wa7Var != null ? wa7Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistUserResponse(username=", this.a, ", name=", this.b, ", avatarUrl=");
        sbT.append(this.c);
        sbT.append(", limits=");
        sbT.append(this.d);
        sbT.append(", apiRequestsCount=");
        fk2.y(sbT, this.e, ", rateLimitRemaining=", this.f, ", rateLimitReset=");
        sbT.append(this.g);
        sbT.append(", patronStatus=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
