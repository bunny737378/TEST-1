package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pn1 {
    public final vj7 a;
    public final byte b;
    public final int c;

    /* JADX WARN: Multi-variable type inference failed */
    public pn1(vj7 vj7Var, int i, int i2) {
        this.a = vj7Var;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn1)) {
            return false;
        }
        pn1 pn1Var = (pn1) obj;
        return this.a == pn1Var.a && this.b == pn1Var.b && this.c == pn1Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "BoxChildSelector(type=" + this.a + ", horizontalAlignment=" + ((Object) qm.b(this.b)) + ", verticalAlignment=" + ((Object) sm.b(this.c)) + ')';
    }
}
