package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hae {
    public static final gae Companion = new gae();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new w9e(1))};
    public final lae a;
    public final j9h b;
    public final Map c;

    public /* synthetic */ hae(int i, lae laeVar, j9h j9hVar, Map map) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, fae.a.e());
            throw null;
        }
        this.a = laeVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = j9hVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public static hae a(hae haeVar, lae laeVar, j9h j9hVar, Map map, int i) {
        if ((i & 1) != 0) {
            laeVar = haeVar.a;
        }
        if ((i & 2) != 0) {
            j9hVar = haeVar.b;
        }
        if ((i & 4) != 0) {
            map = haeVar.c;
        }
        haeVar.getClass();
        laeVar.getClass();
        return new hae(laeVar, j9hVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hae)) {
            return false;
        }
        hae haeVar = (hae) obj;
        return e77.i(this.a, haeVar.a) && e77.i(this.b, haeVar.b) && e77.i(this.c, haeVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        j9h j9hVar = this.b;
        int iHashCode2 = (iHashCode + (j9hVar == null ? 0 : Long.hashCode(j9hVar.a))) * 31;
        Map map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public hae(lae laeVar, j9h j9hVar, Map map) {
        laeVar.getClass();
        this.a = laeVar;
        this.b = j9hVar;
        this.c = map;
    }
}
