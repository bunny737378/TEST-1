package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tn3 {
    public final sn3 a;
    public final sn3 b;
    public final double c;

    public tn3(sn3 sn3Var, sn3 sn3Var2, double d) {
        this.a = sn3Var;
        this.b = sn3Var2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn3)) {
            return false;
        }
        tn3 tn3Var = (tn3) obj;
        return this.a == tn3Var.a && this.b == tn3Var.b && Double.compare(this.c, tn3Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.a + ", crashlytics=" + this.b + ", sessionSamplingRate=" + this.c + ')';
    }
}
