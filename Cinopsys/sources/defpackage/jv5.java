package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jv5 implements Cloneable {
    public final pv5 q;
    public pv5 t;

    public jv5(pv5 pv5Var) {
        this.q = pv5Var;
        if (pv5Var.g()) {
            ds.i("Default instance must be immutable.");
            throw null;
        }
        this.t = pv5Var.i();
    }

    public static void a(List list, List list2) {
        Charset charset = k67.a;
        if (list instanceof arb) {
            list2.addAll(list);
            return;
        }
        if (list2 instanceof ArrayList) {
            ((ArrayList) list2).ensureCapacity(list.size() + list2.size());
        }
        int size = list2.size();
        for (Object obj : list) {
            if (obj == null) {
                String str = "Element at index " + (list2.size() - size) + " is null.";
                for (int size2 = list2.size() - 1; size2 >= size; size2--) {
                    list2.remove(size2);
                }
                vbd.s(str);
                return;
            }
            list2.add(obj);
        }
    }

    public static void e(Object obj, Object obj2) {
        ufc ufcVar = ufc.c;
        ufcVar.getClass();
        ufcVar.a(obj.getClass()).a(obj, obj2);
    }

    public final pv5 b() {
        pv5 pv5VarC = c();
        pv5VarC.getClass();
        if (pv5.f(pv5VarC, true)) {
            return pv5VarC;
        }
        throw new roi();
    }

    public final pv5 c() {
        boolean zG = this.t.g();
        pv5 pv5Var = this.t;
        if (!zG) {
            return pv5Var;
        }
        pv5Var.getClass();
        ufc ufcVar = ufc.c;
        ufcVar.getClass();
        ufcVar.a(pv5Var.getClass()).b(pv5Var);
        pv5Var.h();
        return this.t;
    }

    public final Object clone() {
        jv5 jv5Var = (jv5) this.q.c(5);
        jv5Var.t = c();
        return jv5Var;
    }

    public final void d() {
        if (this.t.g()) {
            return;
        }
        pv5 pv5VarI = this.q.i();
        e(pv5VarI, this.t);
        this.t = pv5VarI;
    }
}
