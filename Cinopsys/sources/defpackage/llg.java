package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class llg implements nlg {
    public final rmg q;

    public llg(rmg rmgVar) {
        rmgVar.getClass();
        this.q = rmgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof llg) && this.q == ((llg) obj).q;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "Operation(operation=" + this.q + ")";
    }
}
