package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fq3 {
    public final boolean a;
    public final boolean b;

    public fq3(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq3)) {
            return false;
        }
        fq3 fq3Var = (fq3) obj;
        return this.a == fq3Var.a && this.b == fq3Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DateActive(isActive=");
        sb.append(this.a);
        sb.append(", inGracePeriod=");
        return bvc.l(sb, this.b, ')');
    }
}
