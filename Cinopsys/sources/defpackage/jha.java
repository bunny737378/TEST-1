package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class jha {
    public final r1f a;
    public final mmg b;
    public final yia c;

    public jha(r1f r1fVar, mmg mmgVar, yia yiaVar) {
        r1fVar.getClass();
        mmgVar.getClass();
        yiaVar.getClass();
        this.a = r1fVar;
        this.b = mmgVar;
        this.c = yiaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        gha ghaVar;
        if (la3Var instanceof gha) {
            ghaVar = (gha) la3Var;
            int i = ghaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ghaVar.x = i - Integer.MIN_VALUE;
            } else {
                ghaVar = new gha(this, la3Var);
            }
        } else {
            ghaVar = new gha(this, la3Var);
        }
        Object objB = ghaVar.v;
        int i2 = ghaVar.x;
        if (i2 == 0) {
            d26.N(objB);
            ghaVar.x = 1;
            objB = this.b.b(skg.s0, ghaVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        return Boolean.valueOf(objB == null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(o37 o37Var, boolean z, la3 la3Var) {
        hha hhaVar;
        if (la3Var instanceof hha) {
            hhaVar = (hha) la3Var;
            int i = hhaVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                hhaVar.z = i - Integer.MIN_VALUE;
            } else {
                hhaVar = new hha(this, la3Var);
            }
        } else {
            hhaVar = new hha(this, la3Var);
        }
        Object obj = hhaVar.x;
        int i2 = hhaVar.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            long jE = o37Var.e();
            hhaVar.v = o37Var;
            hhaVar.w = z;
            hhaVar.z = 1;
            if (this.c.d(jE, hhaVar) != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = hhaVar.w;
        o37Var = hhaVar.v;
        d26.N(obj);
        if (z) {
            nmg nmgVar = new nmg(skg.s0, null, new Long(o37Var.e()));
            hhaVar.v = null;
            hhaVar.w = z;
            hhaVar.z = 2;
            if (this.b.c(nmgVar, hhaVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        iha ihaVar;
        if (la3Var instanceof iha) {
            ihaVar = (iha) la3Var;
            int i = ihaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ihaVar.x = i - Integer.MIN_VALUE;
            } else {
                ihaVar = new iha(this, la3Var);
            }
        } else {
            ihaVar = new iha(this, la3Var);
        }
        Object objM0 = ihaVar.v;
        int i2 = ihaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objM0);
            ihaVar.x = 1;
            r1f r1fVar = this.a;
            objM0 = leg.M0(ihaVar, new t6a(r1fVar, ja3Var, (byte) 26), r1fVar.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        Iterable iterable = (Iterable) objM0;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((t1f) it.next()).e());
        }
        return ql2.D1(arrayList);
    }
}
