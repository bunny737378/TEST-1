package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qp7 {
    public final boolean a;
    public final sm4 b;
    public final ss5 c;

    public qp7(boolean z, sm4 sm4Var, ss5 ss5Var) {
        this.a = z;
        this.b = sm4Var;
        this.c = ss5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qp7) {
            qp7 qp7Var = (qp7) obj;
            return this.a == qp7Var.a && this.b == qp7Var.b && this.c == qp7Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "LegacyBackupActions(isDriveBusy=" + this.a + ", onExport=" + this.b + ", onRequestRestore=" + this.c + ")";
    }
}
