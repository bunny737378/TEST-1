package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sb1 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public sb1(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb1)) {
            return false;
        }
        sb1 sb1Var = (sb1) obj;
        return this.a == sb1Var.a && this.b == sb1Var.b && this.c == sb1Var.c && this.d == sb1Var.d && this.e == sb1Var.e && this.f == sb1Var.f && this.g == sb1Var.g && this.h == sb1Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("BadgeVisibilityState(showWatchlist=", this.a, ", showWatching=", this.b, ", showWatched=");
        ee6.t(sbO, this.c, ", showCollected=", this.d, ", showFavourite=");
        ee6.t(sbO, this.e, ", showNote=", this.f, ", showRating=");
        return lra.s(sbO, this.g, ", showCustomList=", this.h, ")");
    }

    public /* synthetic */ sb1() {
        this(true, true, true, true, true, true, true, true);
    }
}
