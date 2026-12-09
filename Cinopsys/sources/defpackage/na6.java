package defpackage;

import android.net.ConnectivityManager;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class na6 {
    public final ArrayList a;

    public na6(frh frhVar) {
        frhVar.getClass();
        String str = tbk.a;
        u53 u53Var = frhVar.b;
        paa paaVar = frhVar.d;
        ArrayList arrayListR = bn1.R(new cg1(u53Var, (byte) 0), new cg1(frhVar.c, (byte) 1), new cg1(frhVar.e, (byte) 2));
        if (Build.VERSION.SDK_INT >= 28) {
            Object systemService = frhVar.a.getSystemService("connectivity");
            systemService.getClass();
            arrayListR.add(new faa((ConnectivityManager) systemService));
        } else {
            paaVar.getClass();
            arrayListR.addAll(bn1.O(new j9a(paaVar, (byte) 0), new j9a(paaVar, (byte) 1), new baa(paaVar), new w9a(paaVar)));
        }
        this.a = arrayListR;
    }

    public final void a(String str) {
        int iT0 = xcg.T0(str, ':', 1, 4);
        if (iT0 != -1) {
            i53.j(this, str.substring(0, iT0), str.substring(iT0 + 1));
        } else if (str.charAt(0) == ':') {
            i53.j(this, "", str.substring(1));
        } else {
            i53.j(this, "", str);
        }
    }

    public final String b(String str) {
        str.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 2;
        int iD = ul8.D(size, 0, -2);
        if (iD > size) {
            return null;
        }
        while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
            if (size == iD) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    public final void c(String str) {
        str.getClass();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public final rg5 d(bdk bdkVar) {
        bdkVar.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((t53) obj).c(bdkVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList3.add(((t53) obj2).b(bdkVar.j));
        }
        return leg.a0(new nw0((rg5[]) ql2.y1(arrayList3).toArray(new rg5[0]), (byte) 6));
    }

    public na6() {
        this.a = new ArrayList(20);
    }
}
