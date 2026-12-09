package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class by4 implements pv6 {
    public final qt6 a;
    public final kv6 b;
    public final Throwable c;

    public by4(qt6 qt6Var, kv6 kv6Var, Throwable th) {
        this.a = qt6Var;
        this.b = kv6Var;
        this.c = th;
    }

    @Override // defpackage.pv6
    public final qt6 a() {
        return this.a;
    }

    @Override // defpackage.pv6
    public final kv6 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof by4)) {
            return false;
        }
        by4 by4Var = (by4) obj;
        return e77.i(this.a, by4Var.a) && e77.i(this.b, by4Var.b) && this.c.equals(by4Var.c);
    }

    public final int hashCode() {
        qt6 qt6Var = this.a;
        int iHashCode = qt6Var == null ? 0 : qt6Var.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ErrorResult(image=" + this.a + ", request=" + this.b + ", throwable=" + this.c + ")";
    }
}
