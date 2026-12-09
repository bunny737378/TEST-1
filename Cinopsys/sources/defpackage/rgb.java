package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rgb {
    public final teb a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final Integer e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final wv0 m;

    public rgb(teb tebVar, boolean z, String str, boolean z2, Integer num, String str2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, wv0 wv0Var) {
        this.a = tebVar;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.e = num;
        this.f = str2;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = wv0Var;
    }

    public static rgb a(rgb rgbVar, teb tebVar, boolean z, String str, boolean z2, Integer num, String str2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, wv0 wv0Var, int i) {
        if ((i & 1) != 0) {
            tebVar = rgbVar.a;
        }
        teb tebVar2 = tebVar;
        boolean z9 = (i & 2) != 0 ? rgbVar.b : z;
        String str3 = (i & 4) != 0 ? rgbVar.c : str;
        boolean z10 = (i & 8) != 0 ? rgbVar.d : z2;
        Integer num2 = (i & 16) != 0 ? rgbVar.e : num;
        String str4 = (i & 32) != 0 ? rgbVar.f : str2;
        boolean z11 = (i & 64) != 0 ? rgbVar.g : z3;
        boolean z12 = (i & 128) != 0 ? rgbVar.h : z4;
        boolean z13 = (i & 256) != 0 ? rgbVar.i : z5;
        boolean z14 = (i & 512) != 0 ? rgbVar.j : z6;
        boolean z15 = (i & 1024) != 0 ? rgbVar.k : z7;
        boolean z16 = (i & 2048) != 0 ? rgbVar.l : z8;
        wv0 wv0Var2 = (i & 4096) != 0 ? rgbVar.m : wv0Var;
        rgbVar.getClass();
        wv0Var2.getClass();
        return new rgb(tebVar2, z9, str3, z10, num2, str4, z11, z12, z13, z14, z15, z16, wv0Var2);
    }

    public final String b() {
        return this.f;
    }

    public final Integer c() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rgb)) {
            return false;
        }
        rgb rgbVar = (rgb) obj;
        return e77.i(this.a, rgbVar.a) && this.b == rgbVar.b && e77.i(this.c, rgbVar.c) && this.d == rgbVar.d && e77.i(this.e, rgbVar.e) && e77.i(this.f, rgbVar.f) && this.g == rgbVar.g && this.h == rgbVar.h && this.i == rgbVar.i && this.j == rgbVar.j && this.k == rgbVar.k && this.l == rgbVar.l && this.m == rgbVar.m;
    }

    public final int hashCode() {
        teb tebVar = this.a;
        int iD = tb2.d((tebVar == null ? 0 : tebVar.hashCode()) * 31, 31, this.b);
        String str = this.c;
        int iD2 = tb2.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        Integer num = this.e;
        int iHashCode = (iD2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f;
        return this.m.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(person=");
        sb.append(this.a);
        sb.append(", isResolving=");
        sb.append(this.b);
        sb.append(", note=");
        bvc.x(this.c, ", notifyOnNewReleases=", ", tmdbId=", sb, this.d);
        fk2.v(this.e, ", backendId=", this.f, ", isNoteSheetOpen=", sb);
        ee6.t(sb, this.g, ", canAddToList=", this.h, ", canNote=");
        ee6.t(sb, this.i, ", canFavourite=", this.j, ", isFavourite=");
        ee6.t(sb, this.k, ", showRemoveFavouriteSheet=", this.l, ", activeBackend=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ rgb() {
        this(null, true, null, false, null, null, false, false, false, false, false, false, wv0.u);
    }
}
