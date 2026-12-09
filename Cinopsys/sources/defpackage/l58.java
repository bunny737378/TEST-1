package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l58 {
    public final wh9 a;
    public final String b;
    public final Integer c;

    public l58(wh9 wh9Var, Integer num, String str) {
        wh9Var.getClass();
        str.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = num;
    }

    public final String a() {
        return this.b;
    }

    public final wh9 b() {
        return this.a;
    }

    public final Integer c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l58)) {
            return false;
        }
        l58 l58Var = (l58) obj;
        return this.a == l58Var.a && e77.i(this.b, l58Var.b) && e77.i(this.c, l58Var.c);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        return iE + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListPosterTitle(mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", tmdbId=");
        return fk2.n(sb, this.c, ")");
    }
}
