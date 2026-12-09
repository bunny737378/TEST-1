package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ir0 {
    public final jr0 a;
    public final lr0 b;
    public final kr0 c;

    public ir0(jr0 jr0Var, lr0 lr0Var, kr0 kr0Var) {
        this.a = jr0Var;
        this.b = lr0Var;
        this.c = kr0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ir0)) {
            return false;
        }
        ir0 ir0Var = (ir0) obj;
        return this.a.equals(ir0Var.a) && this.b.equals(ir0Var.b) && this.c.equals(ir0Var.c);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
