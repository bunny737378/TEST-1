package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yjj {
    public static final xjj Companion = new xjj();
    public final Long a;
    public final String b;
    public final w4k c;
    public final w4k d;
    public final String e;
    public final String f;

    public /* synthetic */ yjj(int i, Long l, String str, w4k w4kVar, w4k w4kVar2, String str2, String str3) {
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
            this.c = w4kVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = w4kVar2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yjj)) {
            return false;
        }
        yjj yjjVar = (yjj) obj;
        return e77.i(this.a, yjjVar.a) && e77.i(this.b, yjjVar.b) && e77.i(this.c, yjjVar.c) && e77.i(this.d, yjjVar.d) && e77.i(this.e, yjjVar.e) && e77.i(this.f, yjjVar.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        w4k w4kVar = this.c;
        int iHashCode3 = (iHashCode2 + (w4kVar == null ? 0 : w4kVar.hashCode())) * 31;
        w4k w4kVar2 = this.d;
        int iHashCode4 = (iHashCode3 + (w4kVar2 == null ? 0 : w4kVar2.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrFollowEntry(id=", this.a, ", status=", this.b, ", following=");
        sbN.append(this.c);
        sbN.append(", follower=");
        sbN.append(this.d);
        sbN.append(", followRequestedAt=");
        return cg5.r(sbN, this.e, ", followUpdatedAt=", this.f, ")");
    }
}
