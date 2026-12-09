package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mj4 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final String e;

    public mj4(long j, long j2, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj4)) {
            return false;
        }
        mj4 mj4Var = (mj4) obj;
        return e77.i(this.a, mj4Var.a) && e77.i(this.b, mj4Var.b) && this.c == mj4Var.c && this.d == mj4Var.d && e77.i(this.e, mj4Var.e);
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("DriveLegacyBackupInfo(fileId=", this.a, ", fileName=", this.b, ", modifiedTime=");
        sbT.append(this.c);
        bjb.B(sbT, ", sizeBytes=", this.d, ", appVersion=");
        return tb2.q(sbT, this.e, ")");
    }
}
