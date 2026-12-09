package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f5f {
    public static final e5f Companion = new e5f();
    public final Long a;
    public final String b;
    public final Integer c;
    public final i5f d;

    public /* synthetic */ f5f(int i, Long l, String str, Integer num, i5f i5fVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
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
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = i5fVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5f)) {
            return false;
        }
        f5f f5fVar = (f5f) obj;
        return e77.i(this.a, f5fVar.a) && e77.i(this.b, f5fVar.b) && e77.i(this.c, f5fVar.c) && e77.i(this.d, f5fVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        i5f i5fVar = this.d;
        return iHashCode3 + (i5fVar != null ? i5fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("SimklCalendarV2Entry(simklId=", this.a, ", date=", this.b, ", finaleType=");
        sbN.append(this.c);
        sbN.append(", episode=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
