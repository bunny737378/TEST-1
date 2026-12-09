package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class mv2 {
    public final String a;
    public final List b;
    public final ntb c;
    public final long d;
    public final String e;
    public final hjc f;
    public final Boolean g;
    public final String h;
    public final hqb i;
    public final String j;
    public final ijc k;
    public final String l;
    public final String m;

    public mv2(wag wagVar) {
        String str = wagVar.q;
        List list = wagVar.t;
        ntb ntbVar = wagVar.u;
        long j = wagVar.v;
        String str2 = wagVar.w;
        hjc hjcVar = wagVar.x;
        Boolean bool = wagVar.y;
        String str3 = wagVar.z;
        hqb hqbVar = wagVar.B;
        String str4 = wagVar.C;
        ijc ijcVar = wagVar.D;
        String str5 = wagVar.E;
        String str6 = wagVar.F;
        list.getClass();
        ntbVar.getClass();
        str2.getClass();
        hjcVar.getClass();
        ijcVar.getClass();
        this.a = str;
        this.b = list;
        this.c = ntbVar;
        this.d = j;
        this.e = str2;
        this.f = hjcVar;
        this.g = bool;
        this.h = str3;
        this.i = hqbVar;
        this.j = str4;
        this.k = ijcVar;
        this.l = str5;
        this.m = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mv2)) {
            return false;
        }
        mv2 mv2Var = (mv2) obj;
        return e77.i(this.a, mv2Var.a) && e77.i(this.b, mv2Var.b) && this.c == mv2Var.c && this.d == mv2Var.d && e77.i(this.e, mv2Var.e) && this.f == mv2Var.f && e77.i(this.g, mv2Var.g) && e77.i(this.h, mv2Var.h) && e77.i(this.i, mv2Var.i) && e77.i(this.j, mv2Var.j) && this.k == mv2Var.k && e77.i(this.l, mv2Var.l) && e77.i(this.m, mv2Var.m);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.f.hashCode() + bjb.e(bjb.d((this.c.hashCode() + bjb.f((str == null ? 0 : str.hashCode()) * 31, 31, this.b)) * 31, 31, this.d), 31, this.e)) * 31;
        Boolean bool = this.g;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        hqb hqbVar = this.i;
        int iHashCode4 = (iHashCode3 + (hqbVar == null ? 0 : hqbVar.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode5 = (this.k.hashCode() + ((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.l;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComparableData(orderId=");
        sb.append(this.a);
        sb.append(", productIds=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", purchaseTime=");
        sb.append(this.d);
        sb.append(", purchaseToken=");
        sb.append(this.e);
        sb.append(", purchaseState=");
        sb.append(this.f);
        sb.append(", isAutoRenewing=");
        sb.append(this.g);
        sb.append(", signature=");
        sb.append(this.h);
        sb.append(", presentedOfferingContext=");
        sb.append(this.i);
        sb.append(", storeUserID=");
        sb.append(this.j);
        sb.append(", purchaseType=");
        sb.append(this.k);
        sb.append(", marketplace=");
        sb.append(this.l);
        sb.append(", subscriptionOptionId=");
        return tb2.p(sb, this.m, ')');
    }
}
