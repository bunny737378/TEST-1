package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class haf {
    public static final gaf Companion = new gaf();
    public final int a;
    public final String b;
    public final krf c;
    public final Boolean d;

    public /* synthetic */ haf(int i, int i2, String str, krf krfVar, Boolean bool) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, faf.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = krfVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof haf)) {
            return false;
        }
        haf hafVar = (haf) obj;
        return this.a == hafVar.a && e77.i(this.b, hafVar.b) && e77.i(this.c, hafVar.c) && e77.i(this.d, hafVar.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        krf krfVar = this.c;
        int iHashCode3 = (iHashCode2 + (krfVar == null ? 0 : krfVar.hashCode())) * 31;
        Boolean bool = this.d;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("SimklHistoryEpisode(number=", this.a, ", watchedAt=", this.b, ", ids=");
        sbS.append(this.c);
        sbS.append(", isRewatch=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }

    public haf(int i, String str, krf krfVar, Boolean bool) {
        this.a = i;
        this.b = str;
        this.c = krfVar;
        this.d = bool;
    }

    public /* synthetic */ haf(int i) {
        this(i, null, null, null);
    }
}
