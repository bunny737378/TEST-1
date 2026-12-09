package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class gn6 {
    public static final ff8 a = nf7.a("io.ktor.client.plugins.HttpCallValidator");
    public static final ai2 b = new ai2(zm6.z, new qz4(27), "HttpResponseValidator");
    public static final al0 c;

    static {
        eki ekiVarC;
        kg2 kg2VarA = r1d.a(Boolean.class);
        try {
            ekiVarC = r1d.c(Boolean.TYPE);
        } catch (Throwable unused) {
            ekiVarC = null;
        }
        c = new al0("ExpectSuccessAttributeKey", new aki(kg2VarA, false, ekiVarC));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(List list, Throwable th, fp6 fp6Var, la3 la3Var) {
        dn6 dn6Var;
        Iterator it;
        if (la3Var instanceof dn6) {
            dn6Var = (dn6) la3Var;
            int i = dn6Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                dn6Var.w = i - Integer.MIN_VALUE;
            } else {
                dn6Var = new dn6(la3Var);
            }
        } else {
            dn6Var = new dn6(la3Var);
        }
        Object obj = dn6Var.v;
        int i2 = dn6Var.w;
        if (i2 == 0) {
            d26.N(obj);
            ff8 ff8Var = a;
            if (v7h.d0(ff8Var)) {
                ff8Var.f("Processing exception " + r1d.a(th.getClass()) + " for request " + fp6Var.y(), th);
            }
            it = list.iterator();
        } else if (i2 != 1 && i2 != 2) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            d26.N(obj);
            it = null;
        }
        if (it.hasNext()) {
            lra.z(it.next());
            qp3.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(List list, up6 up6Var, la3 la3Var) {
        en6 en6Var;
        Iterator it;
        if (la3Var instanceof en6) {
            en6Var = (en6) la3Var;
            int i = en6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                en6Var.y = i - Integer.MIN_VALUE;
            } else {
                en6Var = new en6(la3Var);
            }
        } else {
            en6Var = new en6(la3Var);
        }
        Object obj = en6Var.x;
        int i2 = en6Var.y;
        if (i2 == 0) {
            d26.N(obj);
            ff8 ff8Var = a;
            if (v7h.d0(ff8Var)) {
                ff8Var.i("Validating response for request " + up6Var.N().c().y());
            }
            it = list.iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = en6Var.w;
            up6Var = en6Var.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            ut5 ut5Var = (ut5) it.next();
            en6Var.v = up6Var;
            en6Var.w = it;
            en6Var.y = 1;
            Object objP = ut5Var.p(up6Var, en6Var);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }
}
