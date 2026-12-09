package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tui {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final long k;

    public tui(long j, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, String str, long j2) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = str;
        this.k = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tui)) {
            return false;
        }
        tui tuiVar = (tui) obj;
        return this.a == tuiVar.a && this.b == tuiVar.b && this.c == tuiVar.c && this.d == tuiVar.d && this.e == tuiVar.e && this.f == tuiVar.f && this.g == tuiVar.g && this.h == tuiVar.h && this.i == tuiVar.i && e77.i(this.j, tuiVar.j) && this.k == tuiVar.k;
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(tb2.d(bjb.b(this.f, bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31, this.g), 31, this.h), 31, this.i);
        String str = this.j;
        return Long.hashCode(this.k) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fk2.p(this.b, this.a, "UserSettingsEntity(id=", ", listCountLimit=");
        lra.C(sbP, ", listItemCountLimit=", this.c, ", watchlistItemCountLimit=", this.d);
        lra.C(sbP, ", favoritesItemCountLimit=", this.e, ", collectionItemCountLimit=", this.f);
        sbP.append(", canComment=");
        sbP.append(this.g);
        sbP.append(", canLike=");
        sbP.append(this.h);
        sbP.append(", canFollow=");
        sbP.append(this.i);
        sbP.append(", sharingTextWatching=");
        sbP.append(this.j);
        sbP.append(", fetchedAt=");
        sbP.append(this.k);
        sbP.append(")");
        return sbP.toString();
    }
}
