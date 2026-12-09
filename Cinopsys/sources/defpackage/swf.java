package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class swf {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public swf(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof swf)) {
            return false;
        }
        swf swfVar = (swf) obj;
        return this.a == swfVar.a && this.b == swfVar.b && this.c == swfVar.c && this.d == swfVar.d && this.e == swfVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("SmartListHideState(hideWatched=", this.a, ", hideWatching=", this.b, ", hideWatchlist=");
        ee6.t(sbO, this.c, ", hideCollected=", this.d, ", hideFavourite=");
        return lra.r(sbO, this.e, ")");
    }
}
