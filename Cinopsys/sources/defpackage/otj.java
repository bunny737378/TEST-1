package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class otj {
    public static final ntj Companion = new ntj();
    public final String a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final String e;
    public final String f;
    public final rtj g;
    public final rtj h;
    public final rtj i;
    public final rtj j;
    public final rtj k;

    public /* synthetic */ otj(int i, String str, String str2, Boolean bool, String str3, String str4, String str5, rtj rtjVar, rtj rtjVar2, rtj rtjVar3, rtj rtjVar4, rtj rtjVar5) {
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
            this.c = bool;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = rtjVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = rtjVar2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = rtjVar3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = rtjVar4;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = rtjVar5;
        }
    }

    public final rtj a() {
        return this.j;
    }

    public final rtj b() {
        return this.g;
    }

    public final rtj c() {
        return this.k;
    }

    public final rtj d() {
        return this.i;
    }

    public final rtj e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof otj)) {
            return false;
        }
        otj otjVar = (otj) obj;
        return e77.i(this.a, otjVar.a) && e77.i(this.b, otjVar.b) && e77.i(this.c, otjVar.c) && e77.i(this.d, otjVar.d) && e77.i(this.e, otjVar.e) && e77.i(this.f, otjVar.f) && e77.i(this.g, otjVar.g) && e77.i(this.h, otjVar.h) && e77.i(this.i, otjVar.i) && e77.i(this.j, otjVar.j) && e77.i(this.k, otjVar.k);
    }

    public final String f() {
        return this.d;
    }

    public final String g() {
        return this.a;
    }

    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        rtj rtjVar = this.g;
        int iHashCode7 = (iHashCode6 + (rtjVar == null ? 0 : rtjVar.hashCode())) * 31;
        rtj rtjVar2 = this.h;
        int iHashCode8 = (iHashCode7 + (rtjVar2 == null ? 0 : rtjVar2.hashCode())) * 31;
        rtj rtjVar3 = this.i;
        int iHashCode9 = (iHashCode8 + (rtjVar3 == null ? 0 : rtjVar3.hashCode())) * 31;
        rtj rtjVar4 = this.j;
        int iHashCode10 = (iHashCode9 + (rtjVar4 == null ? 0 : rtjVar4.hashCode())) * 31;
        rtj rtjVar5 = this.k;
        return iHashCode10 + (rtjVar5 != null ? rtjVar5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("WetrakrNote(target=", this.a, ", text=", this.b, ", spoiler=");
        sbT.append(this.c);
        sbT.append(", status=");
        sbT.append(this.d);
        sbT.append(", noteAddedAt=");
        tb2.A(sbT, this.e, ", noteUpdatedAt=", this.f, ", movie=");
        sbT.append(this.g);
        sbT.append(", show=");
        sbT.append(this.h);
        sbT.append(", season=");
        sbT.append(this.i);
        sbT.append(", episode=");
        sbT.append(this.j);
        sbT.append(", person=");
        sbT.append(this.k);
        sbT.append(")");
        return sbT.toString();
    }

    public otj(String str, String str2, Boolean bool, String str3, String str4, String str5, rtj rtjVar, rtj rtjVar2, rtj rtjVar3, rtj rtjVar4, rtj rtjVar5) {
        this.a = str;
        this.b = str2;
        this.c = bool;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = rtjVar;
        this.h = rtjVar2;
        this.i = rtjVar3;
        this.j = rtjVar4;
        this.k = rtjVar5;
    }
}
