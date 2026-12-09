package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aqf {
    public static final zpf Companion = new zpf();
    public final String a;
    public final String b;
    public final Integer c;

    public /* synthetic */ aqf(int i, Integer num, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aqf)) {
            return false;
        }
        aqf aqfVar = (aqf) obj;
        return e77.i(this.a, aqfVar.a) && e77.i(this.b, aqfVar.b) && e77.i(this.c, aqfVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(tb2.t("SimklTrailer(youtube=", this.a, ", name=", this.b, ", size="), this.c, ")");
    }
}
