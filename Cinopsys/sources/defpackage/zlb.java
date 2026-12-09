package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class zlb implements i9e, bv1 {
    public final String a;
    public final sv5 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final zj7 i;
    public final zj7 j;
    public final zj7 k;

    public zlb(String str, sv5 sv5Var, int i) {
        this.a = str;
        this.b = sv5Var;
        this.c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = np4.q;
        et5 et5Var = new et5(this) { // from class: ylb
            public final /* synthetic */ zlb t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                ArrayList arrayList;
                byte b2 = b;
                zlb zlbVar = this.t;
                switch (b2) {
                    case 0:
                        sv5 sv5Var2 = zlbVar.b;
                        return sv5Var2 != null ? sv5Var2.b() : dtk.B;
                    case 1:
                        sv5 sv5Var3 = zlbVar.b;
                        if (sv5Var3 != null) {
                            id7[] id7VarArrA = sv5Var3.a();
                            arrayList = new ArrayList(id7VarArrA.length);
                            for (id7 id7Var : id7VarArrA) {
                                arrayList.add(id7Var.e());
                            }
                        } else {
                            arrayList = null;
                        }
                        return zsk.C(arrayList);
                    default:
                        return Integer.valueOf(dtk.s(zlbVar, (i9e[]) zlbVar.j.getValue()));
                }
            }
        };
        ip7 ip7Var = ip7.t;
        this.i = e77.H(ip7Var, et5Var);
        final byte b2 = 1;
        this.j = e77.H(ip7Var, new et5(this) { // from class: ylb
            public final /* synthetic */ zlb t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                ArrayList arrayList;
                byte b3 = b2;
                zlb zlbVar = this.t;
                switch (b3) {
                    case 0:
                        sv5 sv5Var2 = zlbVar.b;
                        return sv5Var2 != null ? sv5Var2.b() : dtk.B;
                    case 1:
                        sv5 sv5Var3 = zlbVar.b;
                        if (sv5Var3 != null) {
                            id7[] id7VarArrA = sv5Var3.a();
                            arrayList = new ArrayList(id7VarArrA.length);
                            for (id7 id7Var : id7VarArrA) {
                                arrayList.add(id7Var.e());
                            }
                        } else {
                            arrayList = null;
                        }
                        return zsk.C(arrayList);
                    default:
                        return Integer.valueOf(dtk.s(zlbVar, (i9e[]) zlbVar.j.getValue()));
                }
            }
        });
        final byte b3 = 2;
        this.k = e77.H(ip7Var, new et5(this) { // from class: ylb
            public final /* synthetic */ zlb t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                ArrayList arrayList;
                byte b4 = b3;
                zlb zlbVar = this.t;
                switch (b4) {
                    case 0:
                        sv5 sv5Var2 = zlbVar.b;
                        return sv5Var2 != null ? sv5Var2.b() : dtk.B;
                    case 1:
                        sv5 sv5Var3 = zlbVar.b;
                        if (sv5Var3 != null) {
                            id7[] id7VarArrA = sv5Var3.a();
                            arrayList = new ArrayList(id7VarArrA.length);
                            for (id7 id7Var : id7VarArrA) {
                                arrayList.add(id7Var.e());
                            }
                        } else {
                            arrayList = null;
                        }
                        return zsk.C(arrayList);
                    default:
                        return Integer.valueOf(dtk.s(zlbVar, (i9e[]) zlbVar.j.getValue()));
                }
            }
        });
    }

    @Override // defpackage.i9e
    public final String a() {
        return this.a;
    }

    @Override // defpackage.bv1
    public final Set b() {
        return this.h.keySet();
    }

    @Override // defpackage.i9e
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.i9e
    public dtk e() {
        return idg.E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zlb) {
            i9e i9eVar = (i9e) obj;
            if (this.a.equals(i9eVar.a()) && Arrays.equals((i9e[]) this.j.getValue(), (i9e[]) ((zlb) obj).j.getValue())) {
                int iF = i9eVar.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (e77.i(j(i2).a(), i9eVar.j(i2).a()) && e77.i(j(i2).e(), i9eVar.j(i2).e())) {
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
        return this.e[i];
    }

    @Override // defpackage.i9e
    public final List getAnnotations() {
        return mp4.q;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.i9e
    public final List i(int i) {
        List list = this.f[i];
        return list == null ? mp4.q : list;
    }

    @Override // defpackage.i9e
    public i9e j(int i) {
        return ((id7[]) this.i.getValue())[i].e();
    }

    @Override // defpackage.i9e
    public final boolean k(int i) {
        return this.g[i];
    }

    public final void l(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public final void m(Annotation annotation) {
        annotation.getClass();
        int i = this.d;
        List[] listArr = this.f;
        List arrayList = listArr[i];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            listArr[this.d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public String toString() {
        return dtk.G(this);
    }
}
