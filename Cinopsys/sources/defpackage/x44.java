package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class x44 {
    public final boolean a;
    public final p7g b;
    public final z9h c;
    public final tdb d;
    public final mx6 e;
    public final mx6 f;
    public final xs9 g;
    public final zd9 h;
    public final v2 i;
    public final v2 j;
    public final Integer k;
    public final v2 l;
    public final boolean m;
    public final Integer n;
    public final v2 o;
    public final boolean p;
    public final Integer q;
    public final v2 r;
    public final boolean s;
    public final Integer t;
    public final v2 u;
    public final boolean v;
    public final boolean w;
    public final int x;
    public final boolean y;
    public final a9g z;

    public x44(boolean z, p7g p7gVar, z9h z9hVar, tdb tdbVar, mx6 mx6Var, mx6 mx6Var2, xs9 xs9Var, zd9 zd9Var, v2 v2Var, v2 v2Var2, Integer num, v2 v2Var3, boolean z2, Integer num2, v2 v2Var4, boolean z3, Integer num3, v2 v2Var5, boolean z4, Integer num4, v2 v2Var6, boolean z5, boolean z6, int i, boolean z7, a9g a9gVar) {
        tdbVar.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = z;
        this.b = p7gVar;
        this.c = z9hVar;
        this.d = tdbVar;
        this.e = mx6Var;
        this.f = mx6Var2;
        this.g = xs9Var;
        this.h = zd9Var;
        this.i = v2Var;
        this.j = v2Var2;
        this.k = num;
        this.l = v2Var3;
        this.m = z2;
        this.n = num2;
        this.o = v2Var4;
        this.p = z3;
        this.q = num3;
        this.r = v2Var5;
        this.s = z4;
        this.t = num4;
        this.u = v2Var6;
        this.v = z5;
        this.w = z6;
        this.x = i;
        this.y = z7;
        this.z = a9gVar;
    }

    public static x44 a(x44 x44Var, boolean z, p7g p7gVar, z9h z9hVar, tdb tdbVar, v2 v2Var, v2 v2Var2, xs9 xs9Var, zd9 zd9Var, v2 v2Var3, v2 v2Var4, Integer num, v2 v2Var5, boolean z2, Integer num2, v2 v2Var6, boolean z3, Integer num3, v2 v2Var7, boolean z4, Integer num4, v2 v2Var8, boolean z5, boolean z6, int i, boolean z7, a9g a9gVar, int i2) {
        boolean z8 = (i2 & 1) != 0 ? x44Var.a : z;
        p7g p7gVar2 = (i2 & 2) != 0 ? x44Var.b : p7gVar;
        z9h z9hVar2 = (i2 & 4) != 0 ? x44Var.c : z9hVar;
        tdb tdbVar2 = (i2 & 8) != 0 ? x44Var.d : tdbVar;
        mx6 mx6Var = (i2 & 16) != 0 ? x44Var.e : v2Var;
        mx6 mx6Var2 = (i2 & 32) != 0 ? x44Var.f : v2Var2;
        xs9 xs9Var2 = (i2 & 64) != 0 ? x44Var.g : xs9Var;
        zd9 zd9Var2 = (i2 & 128) != 0 ? x44Var.h : zd9Var;
        v2 v2Var9 = (i2 & 256) != 0 ? x44Var.i : v2Var3;
        v2 v2Var10 = (i2 & 512) != 0 ? x44Var.j : v2Var4;
        Integer num5 = (i2 & 1024) != 0 ? x44Var.k : num;
        v2 v2Var11 = (i2 & 2048) != 0 ? x44Var.l : v2Var5;
        boolean z9 = (i2 & 4096) != 0 ? x44Var.m : z2;
        Integer num6 = (i2 & 8192) != 0 ? x44Var.n : num2;
        boolean z10 = z8;
        v2 v2Var12 = (i2 & 16384) != 0 ? x44Var.o : v2Var6;
        boolean z11 = (i2 & 32768) != 0 ? x44Var.p : z3;
        Integer num7 = (i2 & 65536) != 0 ? x44Var.q : num3;
        v2 v2Var13 = (i2 & 131072) != 0 ? x44Var.r : v2Var7;
        boolean z12 = (i2 & 262144) != 0 ? x44Var.s : z4;
        Integer num8 = (i2 & 524288) != 0 ? x44Var.t : num4;
        v2 v2Var14 = (i2 & 1048576) != 0 ? x44Var.u : v2Var8;
        boolean z13 = (i2 & 2097152) != 0 ? x44Var.v : z5;
        boolean z14 = (i2 & 4194304) != 0 ? x44Var.w : z6;
        int i3 = (i2 & 8388608) != 0 ? x44Var.x : i;
        boolean z15 = (i2 & 16777216) != 0 ? x44Var.y : z7;
        a9g a9gVar2 = (i2 & 33554432) != 0 ? x44Var.z : a9gVar;
        x44Var.getClass();
        z9hVar2.getClass();
        tdbVar2.getClass();
        mx6Var.getClass();
        mx6Var2.getClass();
        xs9Var2.getClass();
        return new x44(z10, p7gVar2, z9hVar2, tdbVar2, mx6Var, mx6Var2, xs9Var2, zd9Var2, v2Var9, v2Var10, num5, v2Var11, z9, num6, v2Var12, z11, num7, v2Var13, z12, num8, v2Var14, z13, z14, i3, z15, a9gVar2);
    }

    public final ccb b() {
        return (ccb) jk8.R(this.c, this.d);
    }

    public final ecb c() {
        ecb ecbVar = b().b;
        if (ecbVar == null) {
            h3j h3jVar = new h3j(0, 0, 0, 0, 0, 0, 127, 0);
            dt5 dt5Var = new dt5(null, null, null, null, null, null, 0, 0, 0, 4095);
            dvf dvfVar = dvf.t;
            return new ecb(h3jVar, null, null, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dvfVar, dt5Var, null, null, null, null, null, null, null, null, dvfVar, dvfVar, dvfVar);
        }
        h3j h3jVar2 = ecbVar.a;
        dt5 dt5Var2 = ecbVar.z;
        mx6 mx6Var = ecbVar.d;
        int iOrdinal = this.h.ordinal();
        if (iOrdinal == 0) {
            return ecbVar;
        }
        if (iOrdinal == 1) {
            h3j h3jVarA = h3j.a(h3jVar2, h3jVar2.b, 10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : mx6Var) {
                if (((n9d) obj).f) {
                    arrayList.add(obj);
                }
            }
            v2 v2VarK0 = ayc.k0(arrayList);
            Integer num = dt5Var2.a;
            String str = dt5Var2.b;
            Integer num2 = dt5Var2.c;
            Double d = dt5Var2.e;
            int i = dt5Var2.h;
            dt5 dt5Var3 = new dt5(num, str, num2, d, d, null, i, i, 0, 3872);
            eh ehVar = ecbVar.D;
            dvf dvfVar2 = dvf.t;
            return fcb.a0(ecb.a(ecbVar, h3jVarA, v2VarK0, null, dvfVar2, null, dvfVar2, null, dvfVar2, null, dvfVar2, null, dvfVar2, null, null, null, null, null, null, null, dt5Var3, null, null, ehVar, -1912613550, 31), true);
        }
        if (iOrdinal != 2) {
            qp3.c();
            return null;
        }
        h3j h3jVarA2 = h3j.a(h3jVar2, h3jVar2.c, 116);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : mx6Var) {
            if (!((n9d) obj2).f) {
                arrayList2.add(obj2);
            }
        }
        v2 v2VarK1 = ayc.k0(arrayList2);
        Double d2 = dt5Var2.f;
        int i2 = dt5Var2.i;
        dt5 dt5Var4 = new dt5(null, null, null, d2, null, d2, i2, 0, i2, 3735);
        eh ehVar2 = ecbVar.E;
        dvf dvfVar3 = dvf.t;
        return fcb.a0(ecb.a(ecbVar, h3jVarA2, v2VarK1, dvfVar3, null, dvfVar3, null, dvfVar3, null, dvfVar3, null, dvfVar3, null, null, null, null, null, null, null, null, dt5Var4, null, null, ehVar2, -1912608092, 31), false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x44)) {
            return false;
        }
        x44 x44Var = (x44) obj;
        return this.a == x44Var.a && this.b.equals(x44Var.b) && this.c == x44Var.c && e77.i(this.d, x44Var.d) && e77.i(this.e, x44Var.e) && e77.i(this.f, x44Var.f) && this.g == x44Var.g && this.h == x44Var.h && e77.i(this.i, x44Var.i) && e77.i(this.j, x44Var.j) && e77.i(this.k, x44Var.k) && e77.i(this.l, x44Var.l) && this.m == x44Var.m && e77.i(this.n, x44Var.n) && e77.i(this.o, x44Var.o) && this.p == x44Var.p && e77.i(this.q, x44Var.q) && e77.i(this.r, x44Var.r) && this.s == x44Var.s && e77.i(this.t, x44Var.t) && e77.i(this.u, x44Var.u) && this.v == x44Var.v && this.w == x44Var.w && this.x == x44Var.x && this.y == x44Var.y && e77.i(this.z, x44Var.z);
    }

    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + ((this.g.hashCode() + fk2.d(this.f, fk2.d(this.e, fk2.f(this.d, (this.c.hashCode() + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b.a)) * 31, 31), 31), 31)) * 31)) * 31;
        v2 v2Var = this.i;
        int iHashCode2 = (iHashCode + (v2Var == null ? 0 : v2Var.hashCode())) * 31;
        v2 v2Var2 = this.j;
        int iHashCode3 = (iHashCode2 + (v2Var2 == null ? 0 : v2Var2.hashCode())) * 31;
        Integer num = this.k;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        v2 v2Var3 = this.l;
        int iD = tb2.d((iHashCode4 + (v2Var3 == null ? 0 : v2Var3.hashCode())) * 31, 31, this.m);
        Integer num2 = this.n;
        int iHashCode5 = (iD + (num2 == null ? 0 : num2.hashCode())) * 31;
        v2 v2Var4 = this.o;
        int iD2 = tb2.d((iHashCode5 + (v2Var4 == null ? 0 : v2Var4.hashCode())) * 31, 31, this.p);
        Integer num3 = this.q;
        int iHashCode6 = (iD2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        v2 v2Var5 = this.r;
        int iD3 = tb2.d((iHashCode6 + (v2Var5 == null ? 0 : v2Var5.hashCode())) * 31, 31, this.s);
        Integer num4 = this.t;
        int iHashCode7 = (iD3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        v2 v2Var6 = this.u;
        int iD4 = tb2.d(bjb.b(this.x, tb2.d(tb2.d((iHashCode7 + (v2Var6 == null ? 0 : v2Var6.hashCode())) * 31, 31, this.v), 31, this.w), 31), 31, this.y);
        a9g a9gVar = this.z;
        return iD4 + (a9gVar != null ? a9gVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetailedStatsUiState(isSyncing=");
        sb.append(this.a);
        sb.append(", capabilities=");
        sb.append(this.b);
        sb.append(", selectedTab=");
        sb.append(this.c);
        sb.append(", pages=");
        sb.append(this.d);
        sb.append(", availableMonths=");
        fk2.w(sb, this.e, ", availableYears=", this.f, ", mostWatchedSort=");
        sb.append(this.g);
        sb.append(", mediaFilter=");
        sb.append(this.h);
        sb.append(", periodTitles=");
        sb.append(this.i);
        sb.append(", rewatches=");
        sb.append(this.j);
        sb.append(", expandedActorId=");
        sb.append(this.k);
        sb.append(", expandedActorTitles=");
        sb.append(this.l);
        sb.append(", isLoadingActorTitles=");
        sb.append(this.m);
        sb.append(", expandedActressId=");
        sb.append(this.n);
        sb.append(", expandedActressTitles=");
        sb.append(this.o);
        sb.append(", isLoadingActressTitles=");
        sb.append(this.p);
        sb.append(", expandedDirectorId=");
        sb.append(this.q);
        sb.append(", expandedDirectorTitles=");
        sb.append(this.r);
        sb.append(", isLoadingDirectorTitles=");
        sb.append(this.s);
        sb.append(", expandedStudioId=");
        sb.append(this.t);
        sb.append(", expandedStudioTitles=");
        sb.append(this.u);
        sb.append(", isLoadingStudioTitles=");
        sb.append(this.v);
        sb.append(", isPaywallActive=");
        sb.append(this.w);
        sb.append(", freeSectionsCount=");
        sb.append(this.x);
        sb.append(", showSupportSheet=");
        sb.append(this.y);
        sb.append(", paywallConfig=");
        sb.append(this.z);
        sb.append(")");
        return sb.toString();
    }
}
