package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class shb {
    public final int a;
    public final int b;
    public final int c;
    public final Integer d;

    public shb(int i, int i2, int i3, Integer num) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = num;
    }

    public static shb a(shb shbVar, int i, Integer num, int i2) {
        int i3 = shbVar.a;
        int i4 = shbVar.b;
        if ((i2 & 8) != 0) {
            num = shbVar.d;
        }
        shbVar.getClass();
        return new shb(i3, i4, i, num);
    }

    public final int b() {
        return this.c;
    }

    public final Integer c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof shb)) {
            return false;
        }
        shb shbVar = (shb) obj;
        return this.a == shbVar.a && this.b == shbVar.b && this.c == shbVar.c && e77.i(this.d, shbVar.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        Integer num = this.d;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "PersonShowEntity(personTmdbId=", ", showTmdbId=", ", episodeCount=");
        sbS.append(this.c);
        sbS.append(", lastNotifiedSeason=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ shb(int i, int i2, int i3) {
        this(i, i2, i3, null);
    }
}
