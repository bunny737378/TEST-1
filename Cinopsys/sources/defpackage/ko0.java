package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ko0 {
    public final int a;
    public final long b;
    public final String c;

    public ko0(int i, long j, String str) {
        if (i == 0) {
            vbd.s("Null status");
            throw null;
        }
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ko0)) {
            return false;
        }
        ko0 ko0Var = (ko0) obj;
        if (!lra.a(this.a, ko0Var.a) || this.b != ko0Var.b) {
            return false;
        }
        String str = ko0Var.c;
        String str2 = this.c;
        if (str2 == null) {
            return str == null;
        }
        return str2.equals(str);
    }

    public final int hashCode() {
        int iE = (lra.E(this.a) ^ 1000003) * 1000003;
        long j = this.b;
        int i = (iE ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        String str = this.c;
        return i ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        sb.append(b3.D(this.a));
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.b);
        sb.append(", updatedPseudonymousId=");
        return tb2.q(sb, this.c, "}");
    }
}
