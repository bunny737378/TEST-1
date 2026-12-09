package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class bbe {
    public final LinkedHashMap a = new LinkedHashMap();
    public final /* synthetic */ cbe b;

    public bbe(cbe cbeVar) {
        this.b = cbeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, String str, la3 la3Var) {
        yae yaeVar;
        if (la3Var instanceof yae) {
            yaeVar = (yae) la3Var;
            int i = yaeVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                yaeVar.y = i - Integer.MIN_VALUE;
            } else {
                yaeVar = new yae(this, la3Var);
            }
        } else {
            yaeVar = new yae(this, la3Var);
        }
        Object objE = yaeVar.w;
        int i2 = yaeVar.y;
        if (i2 == 0) {
            d26.N(objE);
            j7k j7kVar = this.b.c;
            yaeVar.v = str;
            yaeVar.y = 1;
            objE = j7kVar.e(context, str, yaeVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = yaeVar.v;
            d26.N(objE);
        }
        boolean zBooleanValue = ((Boolean) objE).booleanValue();
        rc0 rc0Var = (rc0) this.a.get(str);
        return Boolean.valueOf((rc0Var != null ? rc0Var.b.get() : false) && zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r13 != r9) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.rc0 r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbe.b(rc0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object c(Context context, rc0 rc0Var, la3 la3Var) throws Throwable {
        abe abeVar;
        Context context2;
        cbe cbeVar = this.b;
        j7k j7kVar = cbeVar.c;
        Class cls = cbeVar.a;
        if (la3Var instanceof abe) {
            abeVar = (abe) la3Var;
            int i = abeVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                abeVar.y = i - Integer.MIN_VALUE;
            } else {
                abeVar = new abe(this, la3Var);
            }
        } else {
            abeVar = new abe(this, la3Var);
        }
        Object obj = abeVar.w;
        int i2 = abeVar.y;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            rc0 rc0Var2 = (rc0) this.a.put(rc0Var.a, rc0Var);
            if (rc0Var2 != null) {
                rc0Var2.d.d(null);
                rc0Var2.b.set(false);
                rc0Var2.k.l(null);
            }
            mpa mpaVar = (mpa) ((lpa) new lpa(cls).h((ln3) cbeVar.b.p(cbeVar, rc0Var))).b();
            String str = rc0Var.a;
            abeVar.v = context;
            abeVar.y = 1;
            j7kVar.getClass();
            context.getClass();
            gck gckVarE = gck.e(context);
            gckVarE.getClass();
            Object objS = jn4.s((ox1) gckVarE.d(str, y05.q, mpaVar).q, abeVar);
            if (objS != jc3Var) {
                objS = woiVar;
            }
            if (objS != jc3Var) {
                context2 = context;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        context2 = abeVar.v;
        d26.N(obj);
        abeVar.v = null;
        abeVar.y = 2;
        lpa lpaVar = (lpa) new lpa(cls).g(3650L, TimeUnit.DAYS);
        lpaVar.c.j = new f63(new eaa(null), taa.q, true, false, false, false, -1L, -1L, ql2.D1(new LinkedHashSet()));
        mpa mpaVar2 = (mpa) lpaVar.b();
        j7kVar.getClass();
        context2.getClass();
        gck gckVarE2 = gck.e(context2);
        gckVarE2.getClass();
        Object objS2 = jn4.s((ox1) gckVarE2.d("sessionWorkerKeepEnabled", y05.t, mpaVar2).q, abeVar);
        if (objS2 != jc3Var) {
            objS2 = woiVar;
        }
        if (objS2 != jc3Var) {
            objS2 = woiVar;
        }
        return objS2 == jc3Var ? jc3Var : woiVar;
    }
}
