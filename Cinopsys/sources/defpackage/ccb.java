package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ccb {
    public final y9h a;
    public final ecb b;
    public final boolean c;
    public final yd9 d;

    public ccb(y9h y9hVar, ecb ecbVar, boolean z, yd9 yd9Var) {
        this.a = y9hVar;
        this.b = ecbVar;
        this.c = z;
        this.d = yd9Var;
    }

    public static ccb a(ccb ccbVar, y9h y9hVar, ecb ecbVar, boolean z, yd9 yd9Var, int i) {
        if ((i & 1) != 0) {
            y9hVar = ccbVar.a;
        }
        if ((i & 2) != 0) {
            ecbVar = ccbVar.b;
        }
        if ((i & 4) != 0) {
            z = ccbVar.c;
        }
        if ((i & 8) != 0) {
            yd9Var = ccbVar.d;
        }
        ccbVar.getClass();
        return new ccb(y9hVar, ecbVar, z, yd9Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccb)) {
            return false;
        }
        ccb ccbVar = (ccb) obj;
        return this.a.equals(ccbVar.a) && e77.i(this.b, ccbVar.b) && this.c == ccbVar.c && e77.i(this.d, ccbVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ecb ecbVar = this.b;
        int iD = tb2.d((iHashCode + (ecbVar == null ? 0 : ecbVar.hashCode())) * 31, 31, this.c);
        yd9 yd9Var = this.d;
        return iD + (yd9Var != null ? yd9Var.hashCode() : 0);
    }

    public final String toString() {
        return "PeriodPage(period=" + this.a + ", stats=" + this.b + ", isRefreshing=" + this.c + ", error=" + this.d + ")";
    }
}
