package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eg0 implements gg0 {
    public final dw6 a;
    public final String b;
    public final boolean c;

    public eg0(dw6 dw6Var, String str, boolean z) {
        dw6Var.getClass();
        this.a = dw6Var;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg0)) {
            return false;
        }
        eg0 eg0Var = (eg0) obj;
        return this.a == eg0Var.a && e77.i(this.b, eg0Var.b) && this.c == eg0Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtworkSet(type=");
        sb.append(this.a);
        sb.append(", previousUrl=");
        sb.append(this.b);
        sb.append(", hadScopedRow=");
        return lra.r(sb, this.c, ")");
    }
}
