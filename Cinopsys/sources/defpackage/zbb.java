package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zbb {
    public final y9h a;
    public final int b;
    public final xs9 c;

    public zbb(y9h y9hVar, int i, xs9 xs9Var) {
        this.a = y9hVar;
        this.b = i;
        this.c = xs9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbb)) {
            return false;
        }
        zbb zbbVar = (zbb) obj;
        return this.a.equals(zbbVar.a) && this.b == zbbVar.b && this.c == zbbVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PeriodKey(period=" + this.a + ", excludeHidden=" + this.b + ", sort=" + this.c + ")";
    }
}
