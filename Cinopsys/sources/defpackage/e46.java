package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e46 {
    public final int a;
    public final int b;

    public e46(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e46)) {
            return false;
        }
        e46 e46Var = (e46) obj;
        return this.a == e46Var.a && this.b == e46Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GoogleInstallmentsInfo(commitmentPaymentsCount=");
        sb.append(this.a);
        sb.append(", renewalCommitmentPaymentsCount=");
        return cg5.o(sb, this.b, ')');
    }
}
