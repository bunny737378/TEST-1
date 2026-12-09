package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yl0 extends am0 {
    public final String a;
    public final Throwable b;

    public yl0(String str) {
        this.a = str;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yl0)) {
            return false;
        }
        yl0 yl0Var = (yl0) obj;
        return e77.i(this.a, yl0Var.a) && e77.i(this.b, yl0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Error(message=" + this.a + ", throwable=" + this.b + ")";
    }

    public yl0(String str, Throwable th) {
        this.a = str;
        this.b = th;
    }
}
