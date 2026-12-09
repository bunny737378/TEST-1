package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class egk implements Comparable {
    public final int q;
    public final int t;

    public egk(int i, int i2) {
        this.q = i;
        this.t = i2;
    }

    public final egk a(int i) {
        int i2 = (this.t - 1) + (this.q * 12) + i;
        return new egk(i2 / 12, (i2 % 12) + 1);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        egk egkVar = (egk) obj;
        egkVar.getClass();
        int iS = e77.s(this.q, egkVar.q);
        return iS != 0 ? iS : e77.s(this.t, egkVar.t);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egk)) {
            return false;
        }
        egk egkVar = (egk) obj;
        return this.q == egkVar.q && this.t == egkVar.t;
    }

    public final int hashCode() {
        return Integer.hashCode(this.t) + (Integer.hashCode(this.q) * 31);
    }

    public final int lengthOfMonth() {
        int i = this.t;
        if (i == 2) {
            gu3 gu3Var = gu3.a;
            int i2 = this.q;
            if (i2 % 4 == 0) {
                return (i2 % 100 != 0 || i2 % 400 == 0) ? 29 : 28;
            }
            return 28;
        }
        if (i == 4 || i == 6 || i == 9 || i == 11) {
            return 30;
        }
        if (1 <= i && i < 13) {
            return 31;
        }
        ds.i(bjb.C(i, "Invalid month: "));
        return 0;
    }

    public final String toString() {
        return cg5.j(this.q, this.t, "YearMonth(year=", ", month=", ")");
    }
}
