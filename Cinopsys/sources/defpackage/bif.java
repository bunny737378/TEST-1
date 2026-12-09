package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bif {
    public final String a;
    public final int b;
    public final boolean c;
    public final String d;
    public final uhf e;

    public bif(String str, int i, boolean z, String str2, uhf uhfVar, int i2) {
        str2 = (i2 & 8) != 0 ? null : str2;
        if ((i2 & 16) != 0) {
            tp4 tp4Var = tp4.q;
            uhfVar = new uhf(tp4Var, tp4Var, tp4Var, tp4Var, tp4Var);
        }
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = str2;
        this.e = uhfVar;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bif)) {
            return false;
        }
        bif bifVar = (bif) obj;
        return e77.i(this.a, bifVar.a) && this.b == bifVar.b && this.c == bifVar.c && e77.i(this.d, bifVar.d) && this.e.equals(bifVar.e);
    }

    public final int hashCode() {
        int iD = tb2.d(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        String str = this.d;
        return this.e.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("TypePullResult(type=", this.b, this.a, ", itemCount=", ", isSuccess=");
        bjb.A(", error=", this.d, ", bucketIds=", sbN, this.c);
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
