package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i89 {
    public static final h89 Companion = new h89();
    public final String a;
    public final String b;
    public final String c;
    public final Long d;
    public final Integer e;
    public final wr8 f;

    public /* synthetic */ i89(int i, String str, String str2, String str3, Long l, Integer num, wr8 wr8Var) {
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = wr8Var;
        }
    }

    public final wr8 a() {
        return this.f;
    }

    public final String b() {
        return this.a;
    }

    public final Long c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i89)) {
            return false;
        }
        i89 i89Var = (i89) obj;
        return e77.i(this.a, i89Var.a) && e77.i(this.b, i89Var.b) && e77.i(this.c, i89Var.c) && e77.i(this.d, i89Var.d) && e77.i(this.e, i89Var.e) && e77.i(this.f, i89Var.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        wr8 wr8Var = this.f;
        return iHashCode5 + (wr8Var != null ? wr8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MdblistWatchedEpisode(lastWatchedAt=", this.a, ", watchedAt=", this.b, ", collectedAt=");
        sbT.append(this.c);
        sbT.append(", playId=");
        sbT.append(this.d);
        sbT.append(", plays=");
        sbT.append(this.e);
        sbT.append(", episode=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
