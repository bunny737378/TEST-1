package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bgb {
    public final boolean a;
    public final yd9 b;
    public final teb c;
    public final v2 d;
    public final boolean e;
    public final fc5 f;
    public final qhb g;
    public final deb h;
    public final deb i;
    public final boolean j;
    public final String k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final wv0 s;

    public bgb(boolean z, yd9 yd9Var, teb tebVar, v2 v2Var, boolean z2, fc5 fc5Var, qhb qhbVar, deb debVar, deb debVar2, boolean z3, String str, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, wv0 wv0Var) {
        v2Var.getClass();
        debVar.getClass();
        debVar2.getClass();
        this.a = z;
        this.b = yd9Var;
        this.c = tebVar;
        this.d = v2Var;
        this.e = z2;
        this.f = fc5Var;
        this.g = qhbVar;
        this.h = debVar;
        this.i = debVar2;
        this.j = z3;
        this.k = str;
        this.l = z4;
        this.m = z5;
        this.n = z6;
        this.o = z7;
        this.p = z8;
        this.q = z9;
        this.r = z10;
        this.s = wv0Var;
    }

    public static bgb a(bgb bgbVar, boolean z, yd9 yd9Var, teb tebVar, v2 v2Var, fc5 fc5Var, qhb qhbVar, deb debVar, deb debVar2, boolean z2, String str, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, wv0 wv0Var, int i) {
        boolean z10 = (i & 1) != 0 ? bgbVar.a : z;
        yd9 yd9Var2 = (i & 2) != 0 ? bgbVar.b : yd9Var;
        teb tebVar2 = (i & 4) != 0 ? bgbVar.c : tebVar;
        v2 v2Var2 = (i & 8) != 0 ? bgbVar.d : v2Var;
        boolean z11 = (i & 16) != 0 ? bgbVar.e : false;
        fc5 fc5Var2 = (i & 32) != 0 ? bgbVar.f : fc5Var;
        qhb qhbVar2 = (i & 64) != 0 ? bgbVar.g : qhbVar;
        deb debVar3 = (i & 128) != 0 ? bgbVar.h : debVar;
        deb debVar4 = (i & 256) != 0 ? bgbVar.i : debVar2;
        boolean z12 = (i & 512) != 0 ? bgbVar.j : z2;
        String str2 = (i & 1024) != 0 ? bgbVar.k : str;
        boolean z13 = (i & 2048) != 0 ? bgbVar.l : z3;
        boolean z14 = (i & 4096) != 0 ? bgbVar.m : z4;
        boolean z15 = (i & 8192) != 0 ? bgbVar.n : z5;
        boolean z16 = z10;
        boolean z17 = (i & 16384) != 0 ? bgbVar.o : z6;
        boolean z18 = (i & 32768) != 0 ? bgbVar.p : z7;
        boolean z19 = (i & 65536) != 0 ? bgbVar.q : z8;
        boolean z20 = (i & 131072) != 0 ? bgbVar.r : z9;
        wv0 wv0Var2 = (i & 262144) != 0 ? bgbVar.s : wv0Var;
        bgbVar.getClass();
        v2Var2.getClass();
        debVar3.getClass();
        debVar4.getClass();
        wv0Var2.getClass();
        return new bgb(z16, yd9Var2, tebVar2, v2Var2, z11, fc5Var2, qhbVar2, debVar3, debVar4, z12, str2, z13, z14, z15, z17, z18, z19, z20, wv0Var2);
    }

    public final List b() {
        ws4 ws4Var = qhb.B;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            qhb qhbVar = (qhb) next;
            v2 v2Var = this.d;
            if (v2Var == null || !v2Var.isEmpty()) {
                Iterator<E> it = v2Var.iterator();
                while (it.hasNext()) {
                    if (((gc5) it.next()).u.q.containsKey(qhbVar)) {
                        arrayListU.add(next);
                        break;
                    }
                }
            }
        }
        if (arrayListU.size() <= 1) {
            arrayListU = null;
        }
        return arrayListU == null ? mp4.q : arrayListU;
    }

    public final v2 c() {
        int iOrdinal = this.f.ordinal();
        qhb qhbVar = null;
        v2 v2VarK0 = this.d;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : v2VarK0) {
                    if (((gc5) obj).j) {
                        arrayList.add(obj);
                    }
                }
                v2VarK0 = ayc.k0(arrayList);
            } else if (iOrdinal == 2) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : v2VarK0) {
                    if (!((gc5) obj2).j) {
                        arrayList2.add(obj2);
                    }
                }
                v2VarK0 = ayc.k0(arrayList2);
            } else {
                if (iOrdinal != 3) {
                    qp3.c();
                    return null;
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : v2VarK0) {
                    gc5 gc5Var = (gc5) obj3;
                    boolean z = gc5Var.j;
                    String str = gc5Var.a;
                    if (z ? this.h.contains(str) : this.i.contains(str)) {
                        arrayList3.add(obj3);
                    }
                }
                v2VarK0 = ayc.k0(arrayList3);
            }
        }
        qhb qhbVar2 = this.g;
        if (qhbVar2 != null && b().contains(qhbVar2)) {
            qhbVar = qhbVar2;
        }
        if (qhbVar != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : v2VarK0) {
                if (((gc5) obj4).u.q.containsKey(qhbVar)) {
                    arrayList4.add(obj4);
                }
            }
            v2 v2VarK1 = ayc.k0(arrayList4);
            if (v2VarK1 != null) {
                return v2VarK1;
            }
        }
        return v2VarK0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bgb)) {
            return false;
        }
        bgb bgbVar = (bgb) obj;
        return this.a == bgbVar.a && e77.i(this.b, bgbVar.b) && e77.i(this.c, bgbVar.c) && e77.i(this.d, bgbVar.d) && this.e == bgbVar.e && this.f == bgbVar.f && this.g == bgbVar.g && e77.i(this.h, bgbVar.h) && e77.i(this.i, bgbVar.i) && this.j == bgbVar.j && e77.i(this.k, bgbVar.k) && this.l == bgbVar.l && this.m == bgbVar.m && this.n == bgbVar.n && this.o == bgbVar.o && this.p == bgbVar.p && this.q == bgbVar.q && this.r == bgbVar.r && this.s == bgbVar.s;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        yd9 yd9Var = this.b;
        int iHashCode2 = (iHashCode + (yd9Var == null ? 0 : yd9Var.hashCode())) * 31;
        teb tebVar = this.c;
        int iHashCode3 = (this.f.hashCode() + tb2.d(ee6.e(this.d, (iHashCode2 + (tebVar == null ? 0 : tebVar.hashCode())) * 31, 31), 31, this.e)) * 31;
        qhb qhbVar = this.g;
        int iD = tb2.d(ee6.f(this.i, ee6.f(this.h, (iHashCode3 + (qhbVar == null ? 0 : qhbVar.hashCode())) * 31, 31), 31), 31, this.j);
        String str = this.k;
        return this.s.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d((iD + (str != null ? str.hashCode() : 0)) * 31, 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PersonDetailUiState(isLoading=");
        sb.append(this.a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", person=");
        sb.append(this.c);
        sb.append(", allFilmography=");
        sb.append(this.d);
        sb.append(", filmographyLoading=");
        sb.append(this.e);
        sb.append(", selectedFilter=");
        sb.append(this.f);
        sb.append(", selectedRole=");
        sb.append(this.g);
        sb.append(", engagedMovieIds=");
        sb.append(this.h);
        sb.append(", engagedShowIds=");
        sb.append(this.i);
        sb.append(", isBiographyExpanded=");
        sb.append(this.j);
        sb.append(", note=");
        bvc.x(this.k, ", isNoteSheetOpen=", ", notifyOnNewReleases=", sb, this.l);
        ee6.t(sb, this.m, ", canAddToList=", this.n, ", canNote=");
        ee6.t(sb, this.o, ", canFavourite=", this.p, ", isFavourite=");
        ee6.t(sb, this.q, ", showRemoveFavouriteSheet=", this.r, ", activeBackend=");
        sb.append(this.s);
        sb.append(")");
        return sb.toString();
    }
}
