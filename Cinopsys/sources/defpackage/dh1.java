package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dh1 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public final fh1 a() {
        quk qukVarO;
        ArrayList arrayList = (ArrayList) this.c;
        ovk ovkVar = null;
        if (arrayList == null || arrayList.isEmpty()) {
            ds.i("Details of the products must be provided.");
            return null;
        }
        ArrayList arrayList2 = (ArrayList) this.c;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (((eh1) obj) == null) {
                    ds.i("ProductDetailsParams cannot be null.");
                    return null;
                }
            }
        }
        fh1 fh1Var = new fh1();
        fh1Var.a = !((eh1) ((ArrayList) this.c).get(0)).a.d().isEmpty();
        fh1Var.b = (String) this.b;
        m mVar = (m) this.d;
        boolean zIsEmpty = TextUtils.isEmpty((String) mVar.c);
        if (mVar.a || !zIsEmpty) {
            ovkVar = new ovk();
            ovkVar.b = (String) mVar.c;
            ovkVar.a = mVar.b;
        } else {
            ds.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
        }
        fh1Var.c = ovkVar;
        fh1Var.e = new ArrayList();
        fh1Var.f = this.a;
        ArrayList arrayList3 = (ArrayList) this.c;
        if (arrayList3 != null) {
            qukVarO = quk.o(arrayList3);
        } else {
            buk bukVar = quk.t;
            qukVarO = avk.w;
        }
        fh1Var.d = qukVarO;
        return fh1Var;
    }

    public final t78 b() {
        return ((u78) this.b).c;
    }

    public final a85[] c() {
        return (a85[]) this.c;
    }

    public final void d(f50 f50Var, jyg jygVar) {
        ((qzk) ((zn7) this.d).b).accept(f50Var, jygVar);
    }

    public final void e(List list) {
        this.c = new ArrayList(list);
    }
}
