package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wde implements pfe {
    public final lw3 a;

    public wde(lw3 lw3Var) {
        this.a = lw3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wde) && this.a == ((wde) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SetDefaultBottomTab(tab=" + this.a + ")";
    }
}
