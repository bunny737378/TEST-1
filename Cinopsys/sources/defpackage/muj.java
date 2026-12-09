package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class muj {
    public static final luj Companion = new luj();
    public final String a;
    public final String b;
    public final Double c;
    public final Long d;
    public final suj e;
    public final puj f;

    public /* synthetic */ muj(int i, String str, String str2, Double d, Long l, suj sujVar, puj pujVar) {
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
            this.c = d;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = sujVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = pujVar;
        }
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof muj)) {
            return false;
        }
        muj mujVar = (muj) obj;
        return e77.i(this.a, mujVar.a) && e77.i(this.b, mujVar.b) && e77.i(this.c, mujVar.c) && e77.i(this.d, mujVar.d) && e77.i(this.e, mujVar.e) && e77.i(this.f, mujVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        suj sujVar = this.e;
        int iHashCode5 = (iHashCode4 + (sujVar == null ? 0 : sujVar.hashCode())) * 31;
        puj pujVar = this.f;
        return iHashCode5 + (pujVar != null ? pujVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WetrakrPlaying(status=", this.a, ", target=", this.b, ", progressPercent=");
        sbT.append(this.c);
        sbT.append(", runtimeSeconds=");
        sbT.append(this.d);
        sbT.append(", media=");
        sbT.append(this.e);
        sbT.append(", episode=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
