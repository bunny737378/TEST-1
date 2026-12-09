package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j63 implements ytf, mh7 {
    public long q;
    public ArrayList t;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ytf
    public final Object b(ja3 ja3Var) throws Throwable {
        i63 i63Var;
        o1d o1dVar;
        Throwable th;
        s74 j74Var;
        if (ja3Var instanceof i63) {
            i63Var = (i63) ja3Var;
            int i = i63Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                i63Var.y = i - Integer.MIN_VALUE;
            } else {
                i63Var = new i63(this, ja3Var);
            }
        } else {
            i63Var = new i63(this, ja3Var);
        }
        Object obj = i63Var.w;
        int i2 = i63Var.y;
        if (i2 == 0) {
            d26.N(obj);
            if (g63.k(this.q)) {
                o1d o1dVar2 = new o1d();
                try {
                    i63Var.v = o1dVar2;
                    i63Var.y = 1;
                    fy1 fy1Var = new fy1(1, ayc.J(i63Var));
                    fy1Var.w();
                    o1dVar2.q = fy1Var;
                    this.t.add(fy1Var);
                    Object objT = fy1Var.t();
                    jc3 jc3Var = jc3.q;
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                    o1dVar = o1dVar2;
                    ArrayList arrayList = this.t;
                    bki.f(arrayList).remove(o1dVar.q);
                } catch (Throwable th2) {
                    o1dVar = o1dVar2;
                    th = th2;
                    ArrayList arrayList2 = this.t;
                    bki.f(arrayList2).remove(o1dVar.q);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o1dVar = i63Var.v;
            try {
                d26.N(obj);
                ArrayList arrayList3 = this.t;
                bki.f(arrayList3).remove(o1dVar.q);
            } catch (Throwable th3) {
                th = th3;
                ArrayList arrayList4 = this.t;
                bki.f(arrayList4).remove(o1dVar.q);
                throw th;
            }
        }
        long j = this.q;
        int iH = g63.h(j);
        s74 j74Var2 = k74.a;
        if (iH != Integer.MAX_VALUE) {
            j74.a(iH);
            j74Var = new j74(iH);
        } else {
            j74Var = j74Var2;
        }
        int iG = g63.g(j);
        if (iG != Integer.MAX_VALUE) {
            j74.a(iG);
            j74Var2 = new j74(iG);
        }
        return new wsf(j74Var, j74Var2);
    }

    @Override // defpackage.mh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        g(j);
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new r20(libVarI, (byte) 5));
    }

    public final void g(long j) {
        this.q = j;
        if (g63.k(j)) {
            return;
        }
        ArrayList arrayList = this.t;
        if (arrayList.isEmpty()) {
            return;
        }
        this.t = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ja3) obj).f(woi.a);
        }
    }
}
