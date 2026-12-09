package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oi4 {
    public final String a;
    public final long b;
    public final long c;
    public final String d;

    public oi4(long j, long j2, String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi4)) {
            return false;
        }
        oi4 oi4Var = (oi4) obj;
        return e77.i(this.a, oi4Var.a) && this.b == oi4Var.b && this.c == oi4Var.c && e77.i(this.d, oi4Var.d);
    }

    public final int hashCode() {
        int iD = bjb.d(bjb.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DriveBackupInfo(fileId=");
        sb.append(this.a);
        sb.append(", modifiedTime=");
        sb.append(this.b);
        bjb.B(sb, ", sizeBytes=", this.c, ", appVersion=");
        return tb2.q(sb, this.d, ")");
    }
}
