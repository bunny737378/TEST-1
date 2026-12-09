package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xlh {
    public static final wlh Companion = new wlh();
    public static final zj7[] f = {null, null, null, null, e77.H(ip7.t, new sjh(13))};
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final List e;

    public /* synthetic */ xlh(int i, String str, String str2, Integer num, String str3, List list) {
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
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xlh)) {
            return false;
        }
        xlh xlhVar = (xlh) obj;
        return e77.i(this.a, xlhVar.a) && e77.i(this.b, xlhVar.b) && e77.i(this.c, xlhVar.c) && e77.i(this.d, xlhVar.d) && e77.i(this.e, xlhVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.e;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TmdbReleaseDate(certification=", this.a, ", releaseDate=", this.b, ", type=");
        fk2.v(this.c, ", note=", this.d, ", descriptors=", sbT);
        return ee6.i(")", sbT, this.e);
    }
}
