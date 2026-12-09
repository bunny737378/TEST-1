package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class syb {
    public final mx6 a;
    public final boolean b;

    public syb(mx6 mx6Var, boolean z) {
        mx6Var.getClass();
        this.a = mx6Var;
        this.b = z;
    }

    public final mx6 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof syb)) {
            return false;
        }
        syb sybVar = (syb) obj;
        return e77.i(this.a, sybVar.a) && this.b == sybVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProfileServices(connected=" + this.a + ", canAdd=" + this.b + ")";
    }
}
