package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class baj {
    public final String a;
    public final o37 b;

    public baj(o37 o37Var, String str) {
        this.a = str;
        this.b = o37Var;
    }

    public final String a() {
        return this.a;
    }

    public final o37 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof baj)) {
            return false;
        }
        baj bajVar = (baj) obj;
        return this.a.equals(bajVar.a) && e77.i(this.b, bajVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        o37 o37Var = this.b;
        return iHashCode + (o37Var == null ? 0 : o37Var.hashCode());
    }

    public final String toString() {
        return "WetrakrActivitySnapshot(all=" + this.a + ", visibleUntil=" + this.b + ")";
    }
}
