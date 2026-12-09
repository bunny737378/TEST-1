package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h1f {
    public final ate a;
    public final rud b;
    public final wu4 c;
    public final w1j d;
    public final aea e;
    public final sc6 f;
    public final ahd g;

    public h1f(ate ateVar, rud rudVar, wu4 wu4Var, w1j w1jVar, aea aeaVar, sc6 sc6Var, ahd ahdVar) {
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        w1jVar.getClass();
        aeaVar.getClass();
        sc6Var.getClass();
        ahdVar.getClass();
        this.a = ateVar;
        this.b = rudVar;
        this.c = wu4Var;
        this.d = w1jVar;
        this.e = aeaVar;
        this.f = sc6Var;
        this.g = ahdVar;
        new ef8("ShowStructureReconciler");
    }

    public final Object a(la3 la3Var, String str, List list) {
        if (!list.isEmpty() && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List listC = ((p8i) it.next()).c();
                if (listC != null && !listC.isEmpty()) {
                    return this.g.a(la3Var, new g1f(this, str, list, null));
                }
            }
        }
        return Boolean.FALSE;
    }
}
