package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class k9e implements i9e, bv1 {
    public final String a;
    public final dtk b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final i9e[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final i9e[] k;
    public final cvg l;

    public k9e(String str, dtk dtkVar, int i, List list, lg2 lg2Var) {
        this.a = str;
        this.b = dtkVar;
        this.c = i;
        this.d = lg2Var.b;
        ArrayList arrayList = lg2Var.c;
        this.e = ql2.w1(arrayList);
        byte b = 0;
        this.f = (String[]) arrayList.toArray(new String[0]);
        this.g = zsk.C(lg2Var.e);
        this.h = (List[]) lg2Var.f.toArray(new List[0]);
        ArrayList arrayList2 = lg2Var.g;
        boolean[] zArr = new boolean[arrayList2.size()];
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            zArr[i2] = ((Boolean) obj).booleanValue();
            i2++;
        }
        this.i = zArr;
        String[] strArr = this.f;
        strArr.getClass();
        nz6 nz6Var = new nz6(new bf0(strArr, b), (byte) 0);
        ArrayList arrayList3 = new ArrayList(rl2.t0(nz6Var, 10));
        Iterator it = nz6Var.iterator();
        while (true) {
            oz6 oz6Var = (oz6) it;
            if (!oz6Var.u.hasNext()) {
                this.j = jk8.b0(arrayList3);
                this.k = zsk.C(list);
                this.l = new cvg(new qs7(this, (byte) 24));
                return;
            }
            mz6 mz6Var = (mz6) oz6Var.next();
            arrayList3.add(new k3b(mz6Var.b, Integer.valueOf(mz6Var.a)));
        }
    }

    @Override // defpackage.i9e
    public final String a() {
        return this.a;
    }

    @Override // defpackage.bv1
    public final Set b() {
        return this.e;
    }

    @Override // defpackage.i9e
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.i9e
    public final dtk e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k9e) {
            i9e i9eVar = (i9e) obj;
            if (this.a.equals(i9eVar.a()) && Arrays.equals(this.k, ((k9e) obj).k)) {
                int iF = i9eVar.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        i9e[] i9eVarArr = this.g;
                        if (e77.i(i9eVarArr[i2].a(), i9eVar.j(i2).a()) && e77.i(i9eVarArr[i2].e(), i9eVar.j(i2).e())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.i9e
    public final int f() {
        return this.c;
    }

    @Override // defpackage.i9e
    public final String g(int i) {
        return this.f[i];
    }

    @Override // defpackage.i9e
    public final List getAnnotations() {
        return this.d;
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.i9e
    public final List i(int i) {
        return this.h[i];
    }

    @Override // defpackage.i9e
    public final i9e j(int i) {
        return this.g[i];
    }

    @Override // defpackage.i9e
    public final boolean k(int i) {
        return this.i[i];
    }

    public final String toString() {
        return dtk.G(this);
    }
}
