package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class py4 extends cs4 {
    public final int D;
    public final String E;

    public py4(int i, String str) {
        this.D = i;
        this.E = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py4)) {
            return false;
        }
        py4 py4Var = (py4) obj;
        return this.D == py4Var.D && e77.i(this.E, py4Var.E);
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
        return tb2.l("HttpError(code=", this.D, ", message=", this.E, ")");
    }
}
