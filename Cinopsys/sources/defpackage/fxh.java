package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fxh {
    public static final exh Companion = new exh();
    public final Integer a;
    public final Integer b;
    public final String c;
    public final Integer d;

    public /* synthetic */ fxh(int i, Integer num, Integer num2, String str, Integer num3) {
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
            this.d = num3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fxh)) {
            return false;
        }
        fxh fxhVar = (fxh) obj;
        return e77.i(this.a, fxhVar.a) && e77.i(this.b, fxhVar.b) && e77.i(this.c, fxhVar.c) && e77.i(this.d, fxhVar.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("TraktEpisodeIds(trakt=", this.a, ", tvdb=", this.b, ", imdb=");
        sbM.append(this.c);
        sbM.append(", tmdb=");
        sbM.append(this.d);
        sbM.append(")");
        return sbM.toString();
    }

    public fxh(int i, Integer num, Integer num2) {
        this.a = (i & 1) != 0 ? null : num;
        this.b = null;
        this.c = null;
        this.d = num2;
    }
}
