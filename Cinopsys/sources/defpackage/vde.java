package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vde implements pfe {
    public final ws3 a;

    public vde(ws3 ws3Var) {
        this.a = ws3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vde) && this.a == ((vde) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetDateSelectionMode(mode=" + this.a + ")";
    }
}
