package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p6b implements Comparable {
    public static final String t;
    public final xt1 q;

    static {
        String str = File.separator;
        str.getClass();
        t = str;
    }

    public p6b(xt1 xt1Var) {
        xt1Var.getClass();
        this.q = xt1Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = c.c(this);
        xt1 xt1Var = this.q;
        if (iC == -1) {
            iC = 0;
        } else if (iC < xt1Var.d() && xt1Var.i(iC) == 92) {
            iC++;
        }
        int iD = xt1Var.d();
        int i = iC;
        while (iC < iD) {
            if (xt1Var.i(iC) == 47 || xt1Var.i(iC) == 92) {
                arrayList.add(xt1Var.o(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < xt1Var.d()) {
            arrayList.add(xt1Var.o(i, xt1Var.d()));
        }
        return arrayList;
    }

    public final String b() {
        xt1 xt1Var = c.a;
        xt1 xt1VarP = this.q;
        int iK = xt1.k(xt1VarP, xt1Var);
        if (iK == -1) {
            iK = xt1.k(xt1VarP, c.b);
        }
        if (iK != -1) {
            xt1VarP = xt1.p(xt1VarP, iK + 1, 0, 2);
        } else if (f() != null && xt1VarP.d() == 2) {
            xt1VarP = xt1.v;
        }
        return xt1VarP.s();
    }

    public final p6b c() {
        xt1 xt1Var = c.d;
        xt1 xt1Var2 = this.q;
        if (e77.i(xt1Var2, xt1Var)) {
            return null;
        }
        xt1 xt1Var3 = c.a;
        if (e77.i(xt1Var2, xt1Var3)) {
            return null;
        }
        xt1 xt1Var4 = c.b;
        if (e77.i(xt1Var2, xt1Var4)) {
            return null;
        }
        xt1 xt1Var5 = c.e;
        xt1Var2.getClass();
        xt1Var5.getClass();
        int iD = xt1Var2.d();
        byte[] bArr = xt1Var5.q;
        if (xt1Var2.l(iD - bArr.length, xt1Var5, bArr.length) && (xt1Var2.d() == 2 || xt1Var2.l(xt1Var2.d() - 3, xt1Var3, 1) || xt1Var2.l(xt1Var2.d() - 3, xt1Var4, 1))) {
            return null;
        }
        int iK = xt1.k(xt1Var2, xt1Var3);
        if (iK == -1) {
            iK = xt1.k(xt1Var2, xt1Var4);
        }
        if (iK == 2 && f() != null) {
            if (xt1Var2.d() != 3) {
                return new p6b(xt1.p(xt1Var2, 0, 3, 1));
            }
            return null;
        }
        if (iK == 1) {
            xt1Var4.getClass();
            if (xt1Var2.l(0, xt1Var4, xt1Var4.d())) {
                return null;
            }
        }
        if (iK != -1) {
            return iK == 0 ? new p6b(xt1.p(xt1Var2, 0, 1, 1)) : new p6b(xt1.p(xt1Var2, 0, iK, 1));
        }
        if (f() == null) {
            return new p6b(xt1Var);
        }
        if (xt1Var2.d() != 2) {
            return new p6b(xt1.p(xt1Var2, 0, 2, 1));
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        p6b p6bVar = (p6b) obj;
        p6bVar.getClass();
        return this.q.compareTo(p6bVar.q);
    }

    public final p6b d(p6b p6bVar) {
        p6bVar.getClass();
        xt1 xt1Var = p6bVar.q;
        int iC = c.c(this);
        xt1 xt1Var2 = this.q;
        p6b p6bVar2 = iC == -1 ? null : new p6b(xt1Var2.o(0, iC));
        int iC2 = c.c(p6bVar);
        if (!e77.i(p6bVar2, iC2 == -1 ? null : new p6b(xt1Var.o(0, iC2)))) {
            vm4.m("Paths of different roots cannot be relative to each other: ", this, " and ", p6bVar);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = p6bVar.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && e77.i(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && xt1Var2.d() == xt1Var.d()) {
            return bg2.m(".");
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(c.e) != -1) {
            vm4.m("Impossible relative path to resolve: ", this, " and ", p6bVar);
            return null;
        }
        if (e77.i(xt1Var, c.d)) {
            return this;
        }
        dp1 dp1Var = new dp1();
        xt1 xt1VarB = c.b(p6bVar);
        if (xt1VarB == null && (xt1VarB = c.b(this)) == null) {
            xt1VarB = c.f(t);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            dp1Var.h0(c.e);
            dp1Var.h0(xt1VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            dp1Var.h0((xt1) arrayListA.get(i));
            dp1Var.h0(xt1VarB);
            i++;
        }
        return c.d(dp1Var, false);
    }

    public final p6b e(String str) {
        str.getClass();
        dp1 dp1Var = new dp1();
        dp1Var.p0(str);
        return c.a(this, c.d(dp1Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p6b) && e77.i(((p6b) obj).q, this.q);
    }

    public final Character f() {
        xt1 xt1Var = c.a;
        xt1 xt1Var2 = this.q;
        if (xt1.g(xt1Var2, xt1Var) != -1 || xt1Var2.d() < 2 || xt1Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) xt1Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final File toFile() {
        return new File(this.q.s());
    }

    public final String toString() {
        return this.q.s();
    }
}
