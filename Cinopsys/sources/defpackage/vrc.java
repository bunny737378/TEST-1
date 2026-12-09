package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vrc implements uc2 {
    public static final urc Companion = new urc();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new noc(6))};
    public final String a;
    public final Integer b;
    public final lrc c;

    public /* synthetic */ vrc(int i, String str, Integer num, lrc lrcVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = lrcVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vrc)) {
            return false;
        }
        vrc vrcVar = (vrc) obj;
        return e77.i(this.a, vrcVar.a) && e77.i(this.b, vrcVar.b) && this.c == vrcVar.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        lrc lrcVar = this.c;
        return iHashCode2 + (lrcVar != null ? lrcVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("RatedMediaKey(userSlug=", this.a, ", initialRating=", this.b, ", initialFilter=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }

    public vrc(String str, Integer num, lrc lrcVar) {
        this.a = str;
        this.b = num;
        this.c = lrcVar;
    }
}
