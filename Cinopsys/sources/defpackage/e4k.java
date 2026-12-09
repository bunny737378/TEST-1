package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e4k {
    public static final d4k Companion = new d4k();
    public final i5k a;
    public final String b;
    public final Integer c;

    public /* synthetic */ e4k(int i, i5k i5kVar, String str, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = i5kVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public final String a() {
        return this.b;
    }

    public final Integer b() {
        return this.c;
    }

    public final i5k c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e4k)) {
            return false;
        }
        e4k e4kVar = (e4k) obj;
        return e77.i(this.a, e4kVar.a) && e77.i(this.b, e4kVar.b) && e77.i(this.c, e4kVar.c);
    }

    public final int hashCode() {
        i5k i5kVar = this.a;
        int iHashCode = (i5kVar == null ? 0 : i5kVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrUserActivity(watchTime=");
        sb.append(this.a);
        sb.append(", levelName=");
        sb.append(this.b);
        sb.append(", levelPercentage=");
        return fk2.n(sb, this.c, ")");
    }
}
