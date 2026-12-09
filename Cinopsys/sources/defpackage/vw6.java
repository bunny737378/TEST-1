package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vw6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ boolean v;

    public /* synthetic */ vw6(int i, List list, boolean z) {
        this.q = (byte) 2;
        this.u = i;
        this.t = list;
        this.v = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Set setD1;
        mx6 mx6VarH0;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.v;
        int i = 0;
        Object obj2 = this.t;
        int i2 = this.u;
        switch (b) {
            case 0:
                String str = (String) obj2;
                q0h q0hVar = (q0h) obj;
                h5h h5hVar = q0hVar.z;
                if (h5hVar != null) {
                    long j = h5hVar.a;
                    dq4.t(q0hVar, (int) (j >> 32), (int) (j & 4294967295L), str);
                } else {
                    dq4.t(q0hVar, h5h.g(q0hVar.y), h5h.f(q0hVar.y), str);
                }
                int iG = h5h.g(q0hVar.y) + i2;
                int length = i2 > 0 ? iG - 1 : iG - str.length();
                q0hVar.w = z;
                int iU = zsk.u(length, 0, q0hVar.u.length());
                q0hVar.g(ual.c(iU, iU));
                return woiVar;
            case 1:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache, no-store");
                kadVar.d((String) obj2, "userId", false);
                kadVar.e(cg5.g(i2, kadVar, "page", false, 500), "limit", false);
                if (z) {
                    kadVar.e("true", "collaborants", false);
                }
                return woiVar;
            default:
                List list = (List) obj2;
                z0g z0gVar = (z0g) obj;
                z0gVar.getClass();
                mx6 mx6Var = z0gVar.c;
                if (i2 == 1) {
                    setD1 = tp4.q;
                } else {
                    ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                    Iterator<E> it = mx6Var.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((sui) it.next()).d);
                    }
                    setD1 = ql2.D1(arrayList);
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (hashSet.add(((sui) obj3).d)) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                while (i < size) {
                    Object obj4 = arrayList2.get(i);
                    i++;
                    if (!setD1.contains(((sui) obj4).d)) {
                        arrayList3.add(obj4);
                    }
                }
                if (i2 == 1) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : list) {
                        if (hashSet2.add(((sui) obj5).d)) {
                            arrayList4.add(obj5);
                        }
                    }
                    mx6VarH0 = ayc.h0(arrayList4);
                } else {
                    mx6VarH0 = ayc.h0(ql2.f1(mx6Var, arrayList3));
                }
                return z0g.a(z0gVar, false, false, mx6VarH0, this.v, null, 32);
        }
    }

    public /* synthetic */ vw6(byte b, int i, String str, boolean z) {
        this.q = b;
        this.t = str;
        this.u = i;
        this.v = z;
    }
}
