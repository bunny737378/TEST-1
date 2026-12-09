package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c45 {
    public static final b45 Companion = new b45();
    public static final zj7[] i = {null, null, e77.H(ip7.t, new ee4(13)), null, null, null, null, null};
    public final String a;
    public final Integer b;
    public final wh9 c;
    public final String d;
    public final String e;
    public final int f;
    public final Long g;
    public final boolean h;

    public /* synthetic */ c45(int i2, String str, Integer num, wh9 wh9Var, String str2, String str3, int i3, Long l, boolean z) {
        if (12 != (i2 & 12)) {
            n7b.c0(i2, 12, a45.a.e());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.c = wh9Var;
        this.d = str2;
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i2 & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i3;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = l;
        }
        if ((i2 & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c45)) {
            return false;
        }
        c45 c45Var = (c45) obj;
        return e77.i(this.a, c45Var.a) && e77.i(this.b, c45Var.b) && this.c == c45Var.c && e77.i(this.d, c45Var.d) && e77.i(this.e, c45Var.e) && this.f == c45Var.f && e77.i(this.g, c45Var.g) && this.h == c45Var.h;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iE = bjb.e(fk2.e(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31, this.d);
        String str2 = this.e;
        int iB = bjb.b(this.f, (iE + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        Long l = this.g;
        return Boolean.hashCode(this.h) + ((iB + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("FavouriteItemBackup(backendId=", this.a, ", traktId=", this.b, ", itemMediaType=");
        sbO.append(this.c);
        sbO.append(", listedAt=");
        sbO.append(this.d);
        sbO.append(", notes=");
        cg5.w(this.f, this.e, ", rank=", ", listItemId=", sbO);
        sbO.append(this.g);
        sbO.append(", remoteConfirmed=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }

    public c45(String str, wh9 wh9Var, String str2, String str3, int i2, Long l, boolean z) {
        wh9Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = null;
        this.c = wh9Var;
        this.d = str2;
        this.e = str3;
        this.f = i2;
        this.g = l;
        this.h = z;
    }
}
