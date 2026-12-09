package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zsi {
    public final cu7 a;
    public final int b;
    public final int c;
    public final uja d;

    public zsi(cu7 cu7Var, int i, int i2, uja ujaVar) {
        this.a = cu7Var;
        this.b = i;
        this.c = i2;
        this.d = ujaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zsi)) {
            return false;
        }
        zsi zsiVar = (zsi) obj;
        return this.a == zsiVar.a && this.b == zsiVar.b && this.c == zsiVar.c && this.d == zsiVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "UsageRow(category=" + this.a + ", count=" + this.b + ", limit=" + this.c + ", severity=" + this.d + ")";
    }
}
