package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lpd {
    public final jpd a;
    public final boolean b;

    public lpd(jpd jpdVar, boolean z) {
        this.a = jpdVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lpd)) {
            return false;
        }
        lpd lpdVar = (lpd) obj;
        return e77.i(this.a, lpdVar.a) && this.b == lpdVar.b;
    }

    public final int hashCode() {
        jpd jpdVar = this.a;
        return Boolean.hashCode(this.b) + ((jpdVar == null ? 0 : jpdVar.hashCode()) * 31);
    }

    public final String toString() {
        return "ScreenTimeUiState(data=" + this.a + ", isLoading=" + this.b + ")";
    }

    public /* synthetic */ lpd() {
        this(null, true);
    }
}
