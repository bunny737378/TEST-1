package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l5k {
    public static final k5k Companion = new k5k();
    public final Long a;
    public final Long b;
    public final Long c;
    public final Integer d;
    public final Integer e;
    public final Integer f;

    public /* synthetic */ l5k(int i, Long l, Long l2, Long l3, Integer num, Integer num2, Integer num3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num3;
        }
    }

    public final Integer a() {
        return this.f;
    }

    public final Long b() {
        return this.a;
    }

    public final Long c() {
        return this.b;
    }

    public final Integer d() {
        return this.d;
    }

    public final Long e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5k)) {
            return false;
        }
        l5k l5kVar = (l5k) obj;
        return e77.i(this.a, l5kVar.a) && e77.i(this.b, l5kVar.b) && e77.i(this.c, l5kVar.c) && e77.i(this.d, l5kVar.d) && e77.i(this.e, l5kVar.e) && e77.i(this.f, l5kVar.f);
    }

    public final Integer f() {
        return this.e;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.c;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrWatchTimeAll(minutes=");
        sb.append(this.a);
        sb.append(", moviesMinutes=");
        sb.append(this.b);
        sb.append(", showsMinutes=");
        sb.append(this.c);
        sb.append(", moviesUnique=");
        sb.append(this.d);
        sb.append(", showsUnique=");
        return fk2.o(sb, this.e, ", episodesUnique=", this.f, ")");
    }
}
