package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class buj {
    public static final auj Companion = new auj();
    public final Long a;
    public final vkj b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final Integer k;

    public /* synthetic */ buj(int i, Long l, vkj vkjVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vkjVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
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
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str8;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num;
        }
    }

    public final Long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof buj)) {
            return false;
        }
        buj bujVar = (buj) obj;
        return e77.i(this.a, bujVar.a) && e77.i(this.b, bujVar.b) && e77.i(this.c, bujVar.c) && e77.i(this.d, bujVar.d) && e77.i(this.e, bujVar.e) && e77.i(this.f, bujVar.f) && e77.i(this.g, bujVar.g) && e77.i(this.h, bujVar.h) && e77.i(this.i, bujVar.i) && e77.i(this.j, bujVar.j) && e77.i(this.k, bujVar.k);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        vkj vkjVar = this.b;
        int iHashCode2 = (iHashCode + (vkjVar == null ? 0 : vkjVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.k;
        return iHashCode10 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrPerson(id=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", name=");
        tb2.A(sb, this.c, ", biography=", this.d, ", birthday=");
        tb2.A(sb, this.e, ", deathday=", this.f, ", placeOfBirth=");
        tb2.A(sb, this.g, ", knownForDepartment=", this.h, ", profilePath=");
        tb2.A(sb, this.i, ", homepage=", this.j, ", gender=");
        return fk2.n(sb, this.k, ")");
    }
}
