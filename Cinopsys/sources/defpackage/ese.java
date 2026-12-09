package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ese {
    public final String a;
    public final String b;
    public final int c;
    public final Integer d;
    public final Integer e;
    public final String f;

    public ese(int i, Integer num, Integer num2, String str, String str2, String str3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = num;
        this.e = num2;
        this.f = str3;
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ese)) {
            return false;
        }
        ese eseVar = (ese) obj;
        return e77.i(this.a, eseVar.a) && e77.i(this.b, eseVar.b) && this.c == eseVar.c && e77.i(this.d, eseVar.d) && e77.i(this.e, eseVar.e) && e77.i(this.f, eseVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iB = bjb.b(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        Integer num = this.d;
        int iHashCode2 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ShowWatchedSnapshot(backendId=", this.a, ", backendLastUpdatedAt=", this.b, ", plays=");
        sbT.append(this.c);
        sbT.append(", completedEpisodes=");
        sbT.append(this.d);
        sbT.append(", specialsCompleted=");
        sbT.append(this.e);
        sbT.append(", lastWatchedAt=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
