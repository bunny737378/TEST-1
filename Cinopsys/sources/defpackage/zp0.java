package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zp0 extends of3 {
    public final String a;
    public final String b;

    public zp0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof of3) {
            zp0 zp0Var = (zp0) ((of3) obj);
            if (this.a.equals(zp0Var.a) && this.b.equals(zp0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutVariant{rolloutId=");
        sb.append(this.a);
        sb.append(", variantId=");
        return tb2.q(sb, this.b, "}");
    }
}
