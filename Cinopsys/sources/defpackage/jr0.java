package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jr0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final pe8 f;

    /* JADX WARN: Multi-variable type inference failed */
    public jr0(String str, String str2, String str3, String str4, int i, pe8 pe8Var) {
        if (str == null) {
            vbd.s("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            vbd.s("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            vbd.s("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            vbd.s("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = pe8Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jr0) {
            jr0 jr0Var = (jr0) obj;
            return this.a.equals(jr0Var.a) && this.b.equals(jr0Var.b) && this.c.equals(jr0Var.c) && this.d.equals(jr0Var.d) && this.e == jr0Var.e && this.f == jr0Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + ((int) this.e) + ", developmentPlatformProvider=" + this.f + "}";
    }
}
