package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g2c implements z2c {
    public final int a;
    public final th9 b;

    public g2c(int i, th9 th9Var) {
        th9Var.getClass();
        this.a = i;
        this.b = th9Var;
    }

    public final th9 a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2c)) {
            return false;
        }
        g2c g2cVar = (g2c) obj;
        return this.a == g2cVar.a && this.b == g2cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ToggleProviderFilter(providerId=" + this.a + ", mediaTab=" + this.b + ")";
    }
}
