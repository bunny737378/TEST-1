package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dvc {
    public final String a;
    public final int b;

    public dvc(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dvc)) {
            return false;
        }
        dvc dvcVar = (dvc) obj;
        return e77.i(this.a, dvcVar.a) && this.b == dvcVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("RatingsChartBand(label=", this.a, ", pointCount=", this.b, ")");
    }
}
