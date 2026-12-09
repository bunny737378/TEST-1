package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o31 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kie t;

    public /* synthetic */ o31(kie kieVar, byte b) {
        this.q = b;
        this.t = kieVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        Object next;
        byte b = this.q;
        zce zceVar = zce.a;
        bde bdeVar = bde.a;
        woi woiVar = woi.a;
        kie kieVar = this.t;
        switch (b) {
            case 0:
                kieVar.h(zceVar);
                break;
            case 1:
                kieVar.h(zceVar);
                break;
            case 2:
                kieVar.h(bdeVar);
                break;
            case 3:
                kieVar.h(sce.a);
                break;
            case 4:
                kieVar.h(jde.a);
                break;
            case 5:
                kieVar.h(tce.a);
                break;
            case 6:
                kieVar.h(bdeVar);
                break;
            case 7:
                kieVar.h(cde.a);
                break;
            case 8:
                z40 z40Var = kieVar.X.a;
                List list = z40Var.d;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    gri griVar = (gri) obj;
                    if (griVar.i) {
                        int i = griVar.b;
                        z40Var.c.getClass();
                        if (i <= 2020114) {
                            arrayList.add(obj);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i2 = ((gri) next).b;
                        do {
                            Object next2 = it.next();
                            int i3 = ((gri) next2).b;
                            if (i2 < i3) {
                                next = next2;
                                i2 = i3;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                gri griVar2 = (gri) next;
                if (griVar2 != null) {
                    n5g n5gVar = z40Var.e;
                    n5gVar.getClass();
                    n5gVar.n(null, griVar2);
                    z40Var.b.b(new fq(griVar2.a));
                }
                break;
            case 9:
                kieVar.h(vce.a);
                break;
            case 10:
                kieVar.h(ide.a);
                break;
            case 11:
                kieVar.h(wce.a);
                break;
            case 12:
                kieVar.h(ade.a);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kieVar.h(rce.a);
                break;
            case 14:
                kieVar.h(nde.a);
                break;
            case 15:
                kieVar.h(yce.a);
                break;
            case 16:
                kieVar.h(xce.a);
                break;
            case 17:
                kieVar.h(nce.a);
                break;
            case 18:
                kieVar.h(mfe.a);
                break;
            case 19:
                kieVar.h(lfe.a);
                break;
            case 20:
                kieVar.h(uce.a);
                break;
            case 21:
                kieVar.h(nfe.a);
                break;
            default:
                kieVar.h(fde.a);
                break;
        }
        return woiVar;
    }
}
