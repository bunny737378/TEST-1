package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qo0 extends vf3 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final cp0 k;
    public final wo0 l;
    public final to0 m;

    public qo0(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, cp0 cp0Var, wo0 wo0Var, to0 to0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = cp0Var;
        this.l = wo0Var;
        this.m = to0Var;
    }

    public final po0 a() {
        po0 po0Var = new po0();
        po0Var.a = this.b;
        po0Var.b = this.c;
        po0Var.c = this.d;
        po0Var.d = this.e;
        po0Var.e = this.f;
        po0Var.f = this.g;
        po0Var.g = this.h;
        po0Var.h = this.i;
        po0Var.i = this.j;
        po0Var.j = this.k;
        po0Var.k = this.l;
        po0Var.l = this.m;
        po0Var.m = (byte) 1;
        return po0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vf3)) {
            return false;
        }
        qo0 qo0Var = (qo0) ((vf3) obj);
        if (!this.b.equals(qo0Var.b) || !this.c.equals(qo0Var.c) || this.d != qo0Var.d || !this.e.equals(qo0Var.e)) {
            return false;
        }
        String str = qo0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = qo0Var.g;
        String str4 = this.g;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        String str5 = qo0Var.h;
        String str6 = this.h;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        if (!this.i.equals(qo0Var.i) || !this.j.equals(qo0Var.j)) {
            return false;
        }
        cp0 cp0Var = qo0Var.k;
        cp0 cp0Var2 = this.k;
        if (cp0Var2 == null) {
            if (cp0Var != null) {
                return false;
            }
        } else if (!cp0Var2.equals(cp0Var)) {
            return false;
        }
        wo0 wo0Var = qo0Var.l;
        wo0 wo0Var2 = this.l;
        if (wo0Var2 == null) {
            if (wo0Var != null) {
                return false;
            }
        } else if (!wo0Var2.equals(wo0Var)) {
            return false;
        }
        to0 to0Var = qo0Var.m;
        to0 to0Var2 = this.m;
        if (to0Var2 == null) {
            return to0Var == null;
        }
        return to0Var2.equals(to0Var);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        cp0 cp0Var = this.k;
        int iHashCode5 = (iHashCode4 ^ (cp0Var == null ? 0 : cp0Var.hashCode())) * 1000003;
        wo0 wo0Var = this.l;
        int iHashCode6 = (iHashCode5 ^ (wo0Var == null ? 0 : wo0Var.hashCode())) * 1000003;
        to0 to0Var = this.m;
        return iHashCode6 ^ (to0Var != null ? to0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
