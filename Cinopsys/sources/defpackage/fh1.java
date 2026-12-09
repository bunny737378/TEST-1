package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class fh1 {
    public boolean a;
    public String b;
    public ovk c;
    public quk d;
    public ArrayList e;
    public boolean f;

    public static dh1 a() {
        dh1 dh1Var = new dh1();
        m mVar = new m();
        mVar.b = (byte) 0;
        mVar.a = true;
        dh1Var.d = mVar;
        return dh1Var;
    }

    public final int b() {
        return this.c.a;
    }

    public final ih1 c() {
        ftb ftbVar;
        if (this.d.isEmpty()) {
            return dxk.i;
        }
        int i = 0;
        eh1 eh1Var = (eh1) this.d.get(0);
        for (int i2 = 1; i2 < this.d.size(); i2++) {
            eh1 eh1Var2 = (eh1) this.d.get(i2);
            if (!eh1Var2.a.d.equals(eh1Var.a.d) && !eh1Var2.a.d.equals("play_pass_subs")) {
                return dxk.a(5, "All products should have same ProductType.");
            }
        }
        jtb jtbVar = eh1Var.a;
        String strD = jtbVar.d();
        HashMap map = new HashMap();
        HashSet<String> hashSet = new HashSet();
        quk qukVar = this.d;
        int size = qukVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            eh1 eh1Var3 = (eh1) qukVar.get(i3);
            eh1Var3.getClass();
            jtb jtbVar2 = eh1Var3.a;
            ArrayList arrayList = jtbVar2.j;
            String str = jtbVar2.c;
            if (arrayList != null && eh1Var3.b == null) {
                return dxk.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str);
            }
            if (map.containsKey(str)) {
                return dxk.a(5, "ProductId can not be duplicated. Invalid product id: " + str + ".");
            }
            map.put(str, eh1Var3);
            if (!jtbVar.d.equals("play_pass_subs") && !jtbVar2.d.equals("play_pass_subs") && !strD.equals(jtbVar2.d())) {
                return dxk.a(5, "All products must have the same package name.");
            }
        }
        for (String str2 : hashSet) {
            if (map.containsKey(str2)) {
                ((eh1) map.get(str2)).getClass();
                return dxk.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str2 + ".");
            }
        }
        ArrayList arrayList2 = jtbVar.k;
        String str3 = eh1Var.b;
        if (str3 != null && arrayList2 != null) {
            int size2 = arrayList2.size();
            do {
                if (i >= size2) {
                    ftbVar = null;
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                ftbVar = (ftb) obj;
            } while (!str3.equals(ftbVar.d));
            if (ftbVar != null && ftbVar.g != null) {
                return dxk.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return dxk.i;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return (String) this.c.b;
    }

    public final String f() {
        this.c.getClass();
        return null;
    }

    public final ArrayList g() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.e);
        return arrayList;
    }

    public final quk h() {
        return this.d;
    }

    public final boolean i() {
        return this.f;
    }

    public final boolean j() {
        if (this.b != null) {
            return true;
        }
        ovk ovkVar = this.c;
        ovkVar.getClass();
        if (ovkVar.a != 0 || this.a || this.f) {
            return true;
        }
        quk qukVar = this.d;
        if (qukVar != null) {
            int size = qukVar.size();
            for (int i = 0; i < size; i++) {
                ((eh1) qukVar.get(i)).getClass();
            }
        }
        return false;
    }
}
