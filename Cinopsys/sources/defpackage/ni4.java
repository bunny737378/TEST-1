package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ni4 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final String e;
    public final boolean f;

    public ni4(String str, String str2, long j, long j2, String str3, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = str3;
        this.f = z;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni4)) {
            return false;
        }
        ni4 ni4Var = (ni4) obj;
        return this.a.equals(ni4Var.a) && this.b.equals(ni4Var.b) && this.c == ni4Var.c && this.d == ni4Var.d && e77.i(this.e, ni4Var.e) && this.f == ni4Var.f;
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        return Boolean.hashCode(this.f) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("DriveBackupEntry(fileId=", this.a, ", name=", this.b, ", modifiedTime=");
        sbT.append(this.c);
        bjb.B(sbT, ", sizeBytes=", this.d, ", appVersion=");
        sbT.append(this.e);
        sbT.append(", isLegacy=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
