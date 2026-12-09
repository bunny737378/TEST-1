package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rw4 {
    public final tdb a;
    public final boolean b;
    public final boolean c;

    public rw4(tdb tdbVar, boolean z, boolean z2) {
        this.a = tdbVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rw4)) {
            return false;
        }
        rw4 rw4Var = (rw4) obj;
        return e77.i(this.a, rw4Var.a) && this.b == rw4Var.b && this.c == rw4Var.c;
    }

    public final int hashCode() {
        tdb tdbVar = this.a;
        return Boolean.hashCode(this.c) + tb2.d((tdbVar == null ? 0 : tdbVar.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(values=");
        sb.append(this.a);
        sb.append(", loading=");
        sb.append(this.b);
        sb.append(", failed=");
        return lra.r(sb, this.c, ")");
    }

    public /* synthetic */ rw4() {
        this(null, false, false);
    }
}
