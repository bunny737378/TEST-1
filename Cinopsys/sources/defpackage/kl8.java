package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kl8 {
    public final String a;
    public final u47 b;

    public kl8(String str, u47 u47Var) {
        this.a = str;
        this.b = u47Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl8)) {
            return false;
        }
        kl8 kl8Var = (kl8) obj;
        return this.a.equals(kl8Var.a) && this.b.equals(kl8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ')';
    }
}
