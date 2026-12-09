package defpackage;

import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d2h implements d5g, w5g {
    public c5h u;
    public final f4b q = new f4b(null, c2h.f);
    public final f4b t = new f4b(null, b2h.h);
    public a2h v = new a2h();

    @Override // defpackage.w5g
    public final y5g b() {
        return this.v;
    }

    public final u4h e(c2h c2hVar, b2h b2hVar) {
        ArrayList arrayList;
        c5h c5hVar;
        kd8 kd8VarB;
        r0h r0hVar;
        t5h t5hVar;
        Object objH;
        r0h r0hVarF = c2hVar.a.f();
        List listN = r0hVarF.q;
        b4h b4hVar = r0hVarF.t;
        if (b4hVar != null) {
            u5h u5hVar = b4hVar.a;
            arrayList = new ArrayList();
            l47 l47Var = u5hVar.a;
            if (l47Var.c != 0) {
                int i = 4;
                while (true) {
                    e3a e3aVar = l47Var.b;
                    if (i >= e3aVar.b) {
                        break;
                    }
                    if (!gq4.l0(e3aVar.e(i)) && (objH = l47Var.a.h(i / 4)) != null) {
                        long jN = l47Var.n(i);
                        int iM0 = gq4.m0(jN);
                        if (iM0 > u5hVar.b) {
                            iM0 -= u5hVar.c();
                        }
                        int iC = (int) (jN & 2147483647L);
                        if (iC > u5hVar.b) {
                            iC -= u5hVar.c();
                        }
                        arrayList.add(new a40(iM0, iC, objH));
                    }
                    i += 4;
                }
            }
        } else {
            arrayList = null;
        }
        if ((listN == null || listN.isEmpty()) && (arrayList == null || arrayList.isEmpty())) {
            listN = null;
        } else if (listN == null || listN.isEmpty()) {
            listN = arrayList;
        } else if (arrayList != null && !arrayList.isEmpty()) {
            pw7 pw7VarW = bn1.w();
            pw7VarW.addAll(listN);
            pw7VarW.addAll(arrayList);
            listN = bn1.n(pw7VarW);
        }
        a2h a2hVar = (a2h) xyf.g(this.v, this);
        u4h u4hVar = a2hVar.o;
        if (u4hVar != null && (r0hVar = a2hVar.c) != null && edg.s0(r0hVar, r0hVarF) && e77.i(a2hVar.d, listN) && e77.i(a2hVar.e, r0hVarF.w) && a2hVar.g == c2hVar.c && a2hVar.h == c2hVar.d && a2hVar.k == b2hVar.b && a2hVar.i == b2hVar.a.b() && a2hVar.j == b2hVar.a.r0() && g63.b(a2hVar.n, b2hVar.e) && e77.i(a2hVar.l, b2hVar.c) && e77.i(a2hVar.m, b2hVar.d) && !u4hVar.b.a.h()) {
            t5h t5hVar2 = a2hVar.f;
            boolean zD = t5hVar2 != null ? t5hVar2.d(c2hVar.b) : false;
            t5h t5hVar3 = a2hVar.f;
            boolean z = t5hVar3 != null && (t5hVar3 == (t5hVar = c2hVar.b) || t5hVar3.a.c(t5hVar.a));
            if (zD) {
                if (z) {
                    return u4hVar;
                }
                t4h t4hVar = u4hVar.a;
                return new u4h(new t4h(t4hVar.a, c2hVar.b, t4hVar.c, t4hVar.d, t4hVar.e, t4hVar.f, t4hVar.g, t4hVar.h, t4hVar.i, t4hVar.j, t4hVar.k), u4hVar.b, u4hVar.c);
            }
        }
        c5h c5hVar2 = this.u;
        if (c5hVar2 == null) {
            c5h c5hVar3 = new c5h(b2hVar.c, b2hVar.d, b2hVar.a, b2hVar.b, 1);
            this.u = c5hVar3;
            c5hVar = c5hVar3;
        } else {
            c5hVar = c5hVar2;
        }
        boolean z2 = c2hVar.e;
        t5h t5hVarE = c2hVar.b;
        if (z2) {
            pd8 pd8Var = t5hVarE.a.l;
            if (pd8Var == null || (kd8VarB = pd8Var.b(0)) == null) {
                kd8VarB = (kd8) ql2.J0(b2hVar.d);
            }
            byte bT = Build.VERSION.SDK_INT >= 28 ? l50.t(kd8VarB) : Character.getDirectionality(DecimalFormatSymbols.getInstance(kd8VarB.a).getZeroDigit());
            t5hVarE = t5hVarE.e(new t5h(0L, 0L, null, null, null, 0L, 0L, 0, (bT == 1 || bT == 2) ? 2 : 1, 0L, null, null, 0, 16711679));
        }
        u4h u4hVarB = c5h.b(c5hVar, new b40(r0hVarF.u.toString(), listN == null ? mp4.q : listN), t5hVarE, 0, c2hVar.d, c2hVar.c ? 1 : Integer.MAX_VALUE, b2hVar.e, b2hVar.b, b2hVar.a, b2hVar.c, b2hVar.d, 1060);
        if (!u4hVarB.equals(u4hVar)) {
            syf syfVarH = xyf.h();
            if (!syfVarH.f()) {
                a2h a2hVar2 = this.v;
                synchronized (xyf.d) {
                    a2h a2hVar3 = (a2h) xyf.w(a2hVar2, this, syfVarH);
                    a2hVar3.c = r0hVarF;
                    a2hVar3.d = listN;
                    a2hVar3.e = r0hVarF.w;
                    a2hVar3.g = c2hVar.c;
                    a2hVar3.h = c2hVar.d;
                    a2hVar3.f = c2hVar.b;
                    a2hVar3.k = b2hVar.b;
                    a2hVar3.i = b2hVar.f;
                    a2hVar3.j = b2hVar.g;
                    a2hVar3.n = b2hVar.e;
                    a2hVar3.l = b2hVar.c;
                    a2hVar3.m = b2hVar.d;
                    a2hVar3.o = u4hVarB;
                }
                xyf.l(syfVarH, this);
                return u4hVarB;
            }
        }
        return u4hVarB;
    }

    @Override // defpackage.w5g
    public final void f(y5g y5gVar) {
        this.v = (a2h) y5gVar;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        b2h b2hVar;
        c2h c2hVar = (c2h) this.q.getValue();
        if (c2hVar == null || (b2hVar = (b2h) this.t.getValue()) == null) {
            return null;
        }
        return e(c2hVar, b2hVar);
    }

    @Override // defpackage.w5g
    public final y5g d(y5g y5gVar, y5g y5gVar2, y5g y5gVar3) {
        return y5gVar3;
    }
}
