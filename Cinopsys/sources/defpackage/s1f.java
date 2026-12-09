package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s1f {
    public final wh9 a;
    public final String b;
    public final Integer c;
    public final Integer d;
    public final String e;

    public s1f(wh9 wh9Var, String str, Integer num, Integer num2, String str2, int i) {
        num = (i & 8) != 0 ? null : num;
        num2 = (i & 16) != 0 ? null : num2;
        wh9Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = wh9Var;
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = str2;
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
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1f)) {
            return false;
        }
        s1f s1fVar = (s1f) obj;
        return this.a == s1fVar.a && e77.i(this.b, s1fVar.b) && e77.i(this.c, s1fVar.c) && e77.i(this.d, s1fVar.d) && e77.i(this.e, s1fVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return this.e.hashCode() + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShownNotificationEntity(id=0, mediaType=");
        sb.append(this.a);
        sb.append(", backendId=");
        sb.append(this.b);
        sb.append(", seasonNumber=");
        fk2.y(sb, this.c, ", episodeNumber=", this.d, ", shownAt=");
        return tb2.q(sb, this.e, ")");
    }
}
