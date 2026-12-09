package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sy4 extends cs4 {
    public final int D;
    public final String E;

    public sy4(int i, String str) {
        this.D = i;
        this.E = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy4)) {
            return false;
        }
        sy4 sy4Var = (sy4) obj;
        return this.D == sy4Var.D && e77.i(this.E, sy4Var.E);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.D) * 31;
        String str = this.E;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final int o0() {
        return this.D;
    }

    public final String p0() {
        return this.E;
    }

    public final String toString() {
        return tb2.l("ServerError(code=", this.D, ", message=", this.E, ")");
    }
}
