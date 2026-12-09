package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xde implements pfe {
    public final mx3 a;

    public xde(mx3 mx3Var) {
        this.a = mx3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xde) && this.a == ((xde) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetDefaultMediaTab(tab=" + this.a + ")";
    }
}
