package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 implements id7 {
    @Override // defpackage.id7
    public Object c(jv3 jv3Var) {
        jv3Var.getClass();
        return j(jv3Var);
    }

    public Object f() {
        return new ArrayList();
    }

    public int g(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    public Iterator h(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    public int i(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    public final Object j(jv3 jv3Var) {
        jv3Var.getClass();
        h13 h13VarC = jv3Var.c(e());
        e().getClass();
        Object objF = f();
        int iG = g(objF);
        while (true) {
            int iK = h13VarC.k(e());
            if (iK == -1) {
                h13VarC.a(e());
                return l(objF);
            }
            k(h13VarC, iK + iG, objF);
        }
    }

    public abstract void k(h13 h13Var, int i, Object obj);

    public Object l(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList;
    }
}
