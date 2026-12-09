package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t1f {
    public final wh9 a;
    public final String b;
    public final Integer c;
    public final Integer d;

    public t1f(wh9 wh9Var, String str, Integer num, Integer num2) {
        wh9Var.getClass();
        str.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = num;
        this.d = num2;
    }

    public final String a() {
        return this.b;
    }

    public final Integer b() {
        return this.d;
    }

    public final wh9 c() {
        return this.a;
    }

    public final Integer d() {
        return this.c;
    }

    public final String e() {
        return this.a + "_" + this.b + "_" + this.c + "_" + this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1f)) {
            return false;
        }
        t1f t1fVar = (t1f) obj;
        return this.a == t1fVar.a && e77.i(this.b, t1fVar.b) && e77.i(this.c, t1fVar.c) && e77.i(this.d, t1fVar.d);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShownNotificationKey(mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", seasonNumber=");
        return fk2.o(sb, this.c, ", episodeNumber=", this.d, ")");
    }
}
