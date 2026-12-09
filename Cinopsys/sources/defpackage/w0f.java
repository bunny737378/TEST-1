package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w0f {
    public final tdb a;
    public final Integer b;
    public final Integer c;
    public final euf d;

    public w0f(tdb tdbVar, Integer num, Integer num2, euf eufVar) {
        this.a = tdbVar;
        this.b = num;
        this.c = num2;
        this.d = eufVar;
    }

    public static w0f b(w0f w0fVar, tdb tdbVar, Integer num, Integer num2, euf eufVar, int i) {
        if ((i & 1) != 0) {
            tdbVar = w0fVar.a;
        }
        if ((i & 2) != 0) {
            num = w0fVar.b;
        }
        if ((i & 4) != 0) {
            num2 = w0fVar.c;
        }
        if ((i & 8) != 0) {
            eufVar = w0fVar.d;
        }
        w0fVar.getClass();
        tdbVar.getClass();
        return new w0f(tdbVar, num, num2, eufVar);
    }

    public final b3c a(nx4 nx4Var) {
        Integer num;
        ea8 ea8Var;
        nx4Var.getClass();
        int i = nx4Var.a;
        int i2 = nx4Var.e;
        i9c i9cVar = (i9c) this.a.get(Integer.valueOf(i2));
        if (i9cVar == null) {
            i9cVar = new i9c(7, null);
        }
        if (e77.i(i9cVar.b.get(Integer.valueOf(i)), Boolean.TRUE)) {
            return b3c.q;
        }
        if (((Boolean) i9cVar.d.getValue()).booleanValue() && ((ea8Var = nx4Var.c) == null || ea8Var.compareTo(gu3.N()) > 0)) {
            return b3c.v;
        }
        Integer num2 = this.b;
        return (num2 == null || i2 != num2.intValue() || (num = this.c) == null || i != num.intValue()) ? b3c.u : b3c.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0f)) {
            return false;
        }
        w0f w0fVar = (w0f) obj;
        return this.a.equals(w0fVar.a) && e77.i(this.b, w0fVar.b) && e77.i(this.c, w0fVar.c) && e77.i(this.d, w0fVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        euf eufVar = this.d;
        return iHashCode3 + (eufVar != null ? eufVar.hashCode() : 0);
    }

    public final String toString() {
        return "ShowProgressSheetState(seasons=" + this.a + ", nextSeason=" + this.b + ", nextEpisode=" + this.c + ", nudge=" + this.d + ")";
    }
}
