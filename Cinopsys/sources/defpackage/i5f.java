package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i5f {
    public static final h5f Companion = new h5f();
    public final Integer a;
    public final Integer b;
    public final String c;
    public final String d;

    public /* synthetic */ i5f(int i, Integer num, Integer num2, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5f)) {
            return false;
        }
        i5f i5fVar = (i5f) obj;
        return e77.i(this.a, i5fVar.a) && e77.i(this.b, i5fVar.b) && e77.i(this.c, i5fVar.c) && e77.i(this.d, i5fVar.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return cg5.r(bvc.m("SimklCalendarV2Episode(season=", this.a, ", episode=", this.b, ", title="), this.c, ", url=", this.d, ")");
    }
}
