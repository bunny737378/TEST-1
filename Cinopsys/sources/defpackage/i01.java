package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i01 {
    public final wv0 a;
    public final String b;

    public i01(wv0 wv0Var, String str) {
        wv0Var.getClass();
        this.a = wv0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i01)) {
            return false;
        }
        i01 i01Var = (i01) obj;
        return this.a == i01Var.a && e77.i(this.b, i01Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "BackendSwitch(backend=" + this.a + ", avatarUrl=" + this.b + ")";
    }
}
