package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rcc {
    public final boolean a;
    public final boolean b;
    public final v4c c;
    public final boolean d;
    public final v30 e;

    public rcc(boolean z, boolean z2, v4c v4cVar, boolean z3, v30 v30Var) {
        v4cVar.getClass();
        v30Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = v4cVar;
        this.d = z3;
        this.e = v30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rcc)) {
            return false;
        }
        rcc rccVar = (rcc) obj;
        return this.a == rccVar.a && this.b == rccVar.b && this.c == rccVar.c && this.d == rccVar.d && this.e == rccVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + tb2.d((this.c.hashCode() + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("InnerProgressPrefs(includeSpecials=", this.a, ", showWatchlistInWatching=", this.b, ", nextEpisodeType=");
        sbO.append(this.c);
        sbO.append(", hideCaughtUp=");
        sbO.append(this.d);
        sbO.append(", titleLanguage=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
