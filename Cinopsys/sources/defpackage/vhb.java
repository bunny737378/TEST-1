package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vhb {
    public final String a;
    public final long b;

    public vhb(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vhb)) {
            return false;
        }
        vhb vhbVar = (vhb) obj;
        return this.a.equals(vhbVar.a) && rma.c(this.b, vhbVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("Pick(code=", this.a, ", at=", rma.k(this.b), ")");
    }
}
