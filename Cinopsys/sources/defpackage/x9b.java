package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class x9b {
    public static final w9b Companion = new w9b();
    public final String a;
    public final hqb b;
    public final int c;
    public final UUID d;
    public final String e;
    public final String f;
    public final boolean g;
    public final d15 h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;

    public x9b(String str, hqb hqbVar, int i, UUID uuid, String str2, String str3, boolean z, d15 d15Var, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10) {
        hqbVar.getClass();
        uuid.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = hqbVar;
        this.c = i;
        this.d = uuid;
        this.e = str2;
        this.f = str3;
        this.g = z;
        this.h = d15Var;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = num;
        this.m = str7;
        this.n = str8;
        this.o = str9;
        this.p = str10;
    }

    public final boolean a() {
        return this.g;
    }

    public final String b() {
        return this.e;
    }

    public final Integer c() {
        return this.l;
    }

    public final String d() {
        return this.m;
    }

    public final d15 e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9b)) {
            return false;
        }
        x9b x9bVar = (x9b) obj;
        return e77.i(this.a, x9bVar.a) && e77.i(this.b, x9bVar.b) && this.c == x9bVar.c && e77.i(this.d, x9bVar.d) && e77.i(this.e, x9bVar.e) && e77.i(this.f, x9bVar.f) && this.g == x9bVar.g && this.h == x9bVar.h && e77.i(this.i, x9bVar.i) && e77.i(this.j, x9bVar.j) && e77.i(this.k, x9bVar.k) && e77.i(this.l, x9bVar.l) && e77.i(this.m, x9bVar.m) && e77.i(this.n, x9bVar.n) && e77.i(this.o, x9bVar.o) && e77.i(this.p, x9bVar.p);
    }

    public final String f() {
        return this.i;
    }

    public final String g() {
        return this.f;
    }

    public final String h() {
        return this.j;
    }

    public final int hashCode() {
        String str = this.a;
        int iD = tb2.d(bjb.e(bjb.e((this.d.hashCode() + bjb.b(this.c, (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31)) * 31, 31, this.e), 31, this.f), 31, this.g);
        d15 d15Var = this.h;
        int iHashCode = (iD + (d15Var == null ? 0 : d15Var.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.o;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.p;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String i() {
        return this.a;
    }

    public final int j() {
        return this.c;
    }

    public final hqb k() {
        return this.b;
    }

    public final String l() {
        return this.k;
    }

    public final UUID m() {
        return this.d;
    }

    public final String n() {
        return this.o;
    }

    public final String o() {
        return this.p;
    }

    public final String p() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Data(paywallIdentifier=");
        sb.append(this.a);
        sb.append(", presentedOfferingContext=");
        sb.append(this.b);
        sb.append(", paywallRevision=");
        sb.append(this.c);
        sb.append(", sessionIdentifier=");
        sb.append(this.d);
        sb.append(", displayMode=");
        sb.append(this.e);
        sb.append(", localeIdentifier=");
        sb.append(this.f);
        sb.append(", darkMode=");
        sb.append(this.g);
        sb.append(", exitOfferType=");
        sb.append(this.h);
        sb.append(", exitOfferingIdentifier=");
        sb.append(this.i);
        sb.append(", packageIdentifier=");
        sb.append(this.j);
        sb.append(", productIdentifier=");
        sb.append(this.k);
        sb.append(", errorCode=");
        sb.append(this.l);
        sb.append(", errorMessage=");
        sb.append(this.m);
        sb.append(", workflowId=");
        sb.append(this.n);
        sb.append(", stepId=");
        sb.append(this.o);
        sb.append(", traceId=");
        return tb2.p(sb, this.p, ')');
    }
}
