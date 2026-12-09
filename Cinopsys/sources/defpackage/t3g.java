package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t3g {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public t3g(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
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
        if (!(obj instanceof t3g)) {
            return false;
        }
        t3g t3gVar = (t3g) obj;
        return this.a == t3gVar.a && this.b == t3gVar.b && this.c == t3gVar.c && this.d == t3gVar.d && this.e == t3gVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("SpoilersSettingsUiState(hideEpisodeTitles=", this.a, ", hideEpisodeOverviews=", this.b, ", hideEpisodeStills=");
        ee6.t(sbO, this.c, ", hideRatings=", this.d, ", tapToReveal=");
        return lra.r(sbO, this.e, ")");
    }

    public t3g() {
        this(false, false, false, false, true);
    }
}
