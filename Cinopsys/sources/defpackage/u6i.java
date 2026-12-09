package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u6i {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public u6i(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6i)) {
            return false;
        }
        u6i u6iVar = (u6i) obj;
        return this.a.equals(u6iVar.a) && this.b == u6iVar.b && this.c == u6iVar.c && e77.i(this.d, u6iVar.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b3.k(this.c, ", lastWatchedAt=", this.d, ")", b3.n("SeasonUpdate(showBackendId=", this.b, this.a, ", seasonNumber=", ", completedCount="));
    }
}
