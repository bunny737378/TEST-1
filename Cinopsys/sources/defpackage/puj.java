package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class puj {
    public static final ouj Companion = new ouj();
    public final Long a;
    public final Integer b;
    public final Integer c;
    public final String d;

    public /* synthetic */ puj(int i, Long l, Integer num, Integer num2, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof puj)) {
            return false;
        }
        puj pujVar = (puj) obj;
        return e77.i(this.a, pujVar.a) && e77.i(this.b, pujVar.b) && e77.i(this.c, pujVar.c) && e77.i(this.d, pujVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrPlayingEpisode(id=" + this.a + ", seasonNumber=" + this.b + ", number=" + this.c + ", title=" + this.d + ")";
    }
}
