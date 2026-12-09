package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wib {
    public final yk0 a;
    public final mx6 b;
    public final boolean c;
    public final boolean d;
    public final Integer e;
    public final mx6 f;
    public final Integer g;
    public final mx6 h;
    public final boolean i;
    public final boolean j;
    public final mx6 k;
    public final boolean l;

    public wib(yk0 yk0Var, mx6 mx6Var, boolean z, boolean z2, Integer num, mx6 mx6Var2, Integer num2, mx6 mx6Var3, boolean z3, boolean z4, mx6 mx6Var4, boolean z5) {
        yk0Var.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        mx6Var4.getClass();
        this.a = yk0Var;
        this.b = mx6Var;
        this.c = z;
        this.d = z2;
        this.e = num;
        this.f = mx6Var2;
        this.g = num2;
        this.h = mx6Var3;
        this.i = z3;
        this.j = z4;
        this.k = mx6Var4;
        this.l = z5;
    }

    public static wib a(wib wibVar, mx6 mx6Var, boolean z, Integer num, mx6 mx6Var2, Integer num2, mx6 mx6Var3, boolean z2, boolean z3, mx6 mx6Var4, boolean z4, int i) {
        yk0 yk0Var = wibVar.a;
        if ((i & 2) != 0) {
            mx6Var = wibVar.b;
        }
        mx6 mx6Var5 = mx6Var;
        boolean z5 = (i & 4) != 0 ? wibVar.c : false;
        boolean z6 = (i & 8) != 0 ? wibVar.d : z;
        Integer num3 = (i & 16) != 0 ? wibVar.e : num;
        mx6 mx6Var6 = (i & 32) != 0 ? wibVar.f : mx6Var2;
        Integer num4 = (i & 64) != 0 ? wibVar.g : num2;
        mx6 mx6Var7 = (i & 128) != 0 ? wibVar.h : mx6Var3;
        boolean z7 = (i & 256) != 0 ? wibVar.i : z2;
        boolean z8 = (i & 512) != 0 ? wibVar.j : z3;
        mx6 mx6Var8 = (i & 1024) != 0 ? wibVar.k : mx6Var4;
        boolean z9 = (i & 2048) != 0 ? wibVar.l : z4;
        wibVar.getClass();
        yk0Var.getClass();
        mx6Var5.getClass();
        mx6Var6.getClass();
        mx6Var7.getClass();
        mx6Var8.getClass();
        return new wib(yk0Var, mx6Var5, z5, z6, num3, mx6Var6, num4, mx6Var7, z7, z8, mx6Var8, z9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wib)) {
            return false;
        }
        wib wibVar = (wib) obj;
        return e77.i(this.a, wibVar.a) && e77.i(this.b, wibVar.b) && this.c == wibVar.c && this.d == wibVar.d && e77.i(this.e, wibVar.e) && e77.i(this.f, wibVar.f) && e77.i(this.g, wibVar.g) && e77.i(this.h, wibVar.h) && this.i == wibVar.i && this.j == wibVar.j && e77.i(this.k, wibVar.k) && this.l == wibVar.l;
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(fk2.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
        Integer num = this.e;
        int iD2 = fk2.d(this.f, (iD + (num == null ? 0 : num.hashCode())) * 31, 31);
        Integer num2 = this.g;
        return Boolean.hashCode(this.l) + fk2.d(this.k, tb2.d(tb2.d(fk2.d(this.h, (iD2 + (num2 != null ? num2.hashCode() : 0)) * 31, 31), 31, this.i), 31, this.j), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlacementSheetState(row=");
        sb.append(this.a);
        sb.append(", items=");
        sb.append(this.b);
        sb.append(", loading=");
        ee6.t(sb, this.c, ", failed=", this.d, ", editing=");
        sb.append(this.e);
        sb.append(", seasons=");
        sb.append(this.f);
        sb.append(", season=");
        sb.append(this.g);
        sb.append(", episodes=");
        sb.append(this.h);
        sb.append(", episodesLoading=");
        ee6.t(sb, this.i, ", episodesFailed=", this.j, ", selected=");
        sb.append(this.k);
        sb.append(", typing=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
