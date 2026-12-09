package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class suj {
    public static final ruj Companion = new ruj();
    public final Long a;
    public final String b;
    public final vkj c;
    public final String d;
    public final String e;

    public /* synthetic */ suj(int i, vkj vkjVar, Long l, String str, String str2, String str3) {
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
            this.c = vkjVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof suj)) {
            return false;
        }
        suj sujVar = (suj) obj;
        return e77.i(this.a, sujVar.a) && e77.i(this.b, sujVar.b) && e77.i(this.c, sujVar.c) && e77.i(this.d, sujVar.d) && e77.i(this.e, sujVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        vkj vkjVar = this.c;
        int iHashCode3 = (iHashCode2 + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrPlayingMedia(id=", this.a, ", title=", this.b, ", ids=");
        sbN.append(this.c);
        sbN.append(", posterPath=");
        sbN.append(this.d);
        sbN.append(", backdropPath=");
        return tb2.q(sbN, this.e, ")");
    }
}
