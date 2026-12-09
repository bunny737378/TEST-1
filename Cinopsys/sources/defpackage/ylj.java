package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ylj {
    public static final xlj Companion = new xlj();
    public final String a;
    public final String b;
    public final aaj c;
    public final aaj d;
    public final aaj e;
    public final aaj f;
    public final aaj g;
    public final aaj h;
    public final aaj i;
    public final aaj j;

    public /* synthetic */ ylj(int i, String str, String str2, aaj aajVar, aaj aajVar2, aaj aajVar3, aaj aajVar4, aaj aajVar5, aaj aajVar6, aaj aajVar7, aaj aajVar8) {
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
            this.c = aajVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = aajVar2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = aajVar3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = aajVar4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = aajVar5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = aajVar6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = aajVar7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = aajVar8;
        }
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ylj)) {
            return false;
        }
        ylj yljVar = (ylj) obj;
        return e77.i(this.a, yljVar.a) && e77.i(this.b, yljVar.b) && e77.i(this.c, yljVar.c) && e77.i(this.d, yljVar.d) && e77.i(this.e, yljVar.e) && e77.i(this.f, yljVar.f) && e77.i(this.g, yljVar.g) && e77.i(this.h, yljVar.h) && e77.i(this.i, yljVar.i) && e77.i(this.j, yljVar.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        aaj aajVar = this.c;
        int iHashCode3 = (iHashCode2 + (aajVar == null ? 0 : aajVar.hashCode())) * 31;
        aaj aajVar2 = this.d;
        int iHashCode4 = (iHashCode3 + (aajVar2 == null ? 0 : aajVar2.hashCode())) * 31;
        aaj aajVar3 = this.e;
        int iHashCode5 = (iHashCode4 + (aajVar3 == null ? 0 : aajVar3.hashCode())) * 31;
        aaj aajVar4 = this.f;
        int iHashCode6 = (iHashCode5 + (aajVar4 == null ? 0 : aajVar4.hashCode())) * 31;
        aaj aajVar5 = this.g;
        int iHashCode7 = (iHashCode6 + (aajVar5 == null ? 0 : aajVar5.hashCode())) * 31;
        aaj aajVar6 = this.h;
        int iHashCode8 = (iHashCode7 + (aajVar6 == null ? 0 : aajVar6.hashCode())) * 31;
        aaj aajVar7 = this.i;
        int iHashCode9 = (iHashCode8 + (aajVar7 == null ? 0 : aajVar7.hashCode())) * 31;
        aaj aajVar8 = this.j;
        return iHashCode9 + (aajVar8 != null ? aajVar8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WetrakrLastActivities(all=", this.a, ", journalVisibleUntil=", this.b, ", movies=");
        sbT.append(this.c);
        sbT.append(", shows=");
        sbT.append(this.d);
        sbT.append(", seasons=");
        sbT.append(this.e);
        sbT.append(", episodes=");
        sbT.append(this.f);
        sbT.append(", people=");
        sbT.append(this.g);
        sbT.append(", lists=");
        sbT.append(this.h);
        sbT.append(", notes=");
        sbT.append(this.i);
        sbT.append(", ratings=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }
}
