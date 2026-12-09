package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class jl4 {
    public final String a;
    public final Date b;

    public jl4(String str, Date date) {
        str.getClass();
        this.a = str;
        this.b = date;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl4)) {
            return false;
        }
        jl4 jl4Var = (jl4) obj;
        return e77.i(this.a, jl4Var.a) && e77.i(this.b, jl4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Date date = this.b;
        return iHashCode + (date == null ? 0 : date.hashCode());
    }

    public final String toString() {
        return "ETagData(eTag=" + this.a + ", lastRefreshTime=" + this.b + ')';
    }
}
