package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ qt0(gt5 gt5Var, boolean z, d5g d5gVar) {
        this.q = (byte) 8;
        this.v = gt5Var;
        this.t = z;
        this.u = d5gVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        int i;
        float f;
        float f2;
        byte b = this.q;
        boolean z = false;
        z = false;
        z = false;
        byte b2 = 1;
        woi woiVar = woi.a;
        boolean z2 = this.t;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                Map map = (Map) obj3;
                gt5 gt5Var = (gt5) obj2;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7.s0(nk7Var, null, new p60((byte) 17), new cz2(-268965482, true, new u10(b2, z2)), 5);
                ws4 ws4Var = cu0.v;
                g2 g2VarE = tb2.e(ws4Var, ws4Var);
                while (g2VarE.hasNext()) {
                    cu0 cu0Var = (cu0) g2VarE.next();
                    int iOrdinal = cu0Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.avatar_picker_originals;
                    } else if (iOrdinal == 1) {
                        i = R.string.avatar_picker_anime;
                    } else if (iOrdinal == 2) {
                        i = R.string.movies;
                    } else {
                        if (iOrdinal != 3) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.shows;
                    }
                    List list = (List) map.get(cu0Var);
                    if (list == null) {
                        list = mp4.q;
                    }
                    nk7.s0(nk7Var, null, new p60((byte) 18), new cz2(-138608298, true, new vt0(i, z ? (byte) 1 : (byte) 0)), 5);
                    nk7.u0(nk7Var, list.size(), new wt0(list, z ? (byte) 1 : (byte) 0), new cz2(1227682877, true, new xt0(list, z2, gt5Var, z ? (byte) 1 : (byte) 0)), 12);
                }
                return woiVar;
            case 1:
                e4a e4aVar = (e4a) obj3;
                yj1 yj1Var = (yj1) obj2;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                byte b3 = 9;
                if (z2) {
                    v2 v2Var = ((vj1) e4aVar.getValue()).b;
                    mn7Var.u0(v2Var.b(), new g6(new ta1((byte) 8), v2Var, b3), new zb(v2Var, (byte) 1), new cz2(802480018, true, new uj1(v2Var, yj1Var, z ? (byte) 1 : (byte) 0)));
                    mn7.t0(mn7Var, "footnote", dok.w, 2);
                } else {
                    v2 v2Var2 = ((vj1) e4aVar.getValue()).a;
                    mn7Var.u0(v2Var2.b(), new g6(new ta1(b3), v2Var2, (byte) 10), new zb(v2Var2, (byte) 2), new cz2(802480018, true, new uj1(v2Var2, yj1Var, b2)));
                }
                return woiVar;
            case 2:
                nu2 nu2Var = (nu2) obj3;
                gt5 gt5Var2 = (gt5) obj2;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                deb debVar = nu2Var.i;
                ws4 ws4Var2 = wq2.v;
                List list2 = ws4Var2;
                if (debVar != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ws4Var2) {
                        if (debVar.u.containsKey(((wq2) obj4).q)) {
                            arrayList.add(obj4);
                        }
                    }
                    list2 = arrayList;
                }
                mn7Var2.u0(list2.size(), null, new h6(list2, (byte) 11), new cz2(802480018, true, new iu2(list2, nu2Var, gt5Var2, z2)));
                return woiVar;
            case 3:
                gt5 gt5Var3 = (gt5) obj2;
                e4a e4aVar2 = (e4a) obj3;
                ((ud7) obj).getClass();
                if (z2) {
                    gt5Var3.j(xcg.y1((String) e4aVar2.getValue()).toString());
                }
                return woiVar;
            case 4:
                o35 o35Var = (o35) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue = ((Number) ((et5) obj3).b()).floatValue();
                if (z2) {
                    f2 = -1.0f;
                    f = 0.88f;
                } else {
                    f = 0.12f;
                    f2 = 1.0f;
                }
                xcdVar.v(v7h.I(f, 1.0f));
                xcdVar.m(o35Var.a * f2 * fFloatValue);
                xcdVar.w(xcdVar.K.b() * o35Var.b * f2 * fFloatValue);
                xcdVar.D(xcdVar.K.b() * o35Var.c * fFloatValue);
                return woiVar;
            case 5:
                ((kib) obj).g((lib) obj2, 0, 0, ((Number) ((c4b) obj3).getValue()).floatValue() + (z2 ? 5.0f : 0.0f));
                return woiVar;
            case 6:
                String str = (String) obj3;
                wxf wxfVar = (wxf) obj2;
                l8e l8eVar = (l8e) obj;
                if (z2) {
                    j8e.o(l8eVar, 0);
                }
                j8e.b(l8eVar, null, new yxf(wxfVar, (byte) 0));
                j8e.p(l8eVar, str);
                return woiVar;
            case 7:
                go goVar = (go) obj3;
                m27 m27Var = (m27) obj2;
                vj5 vj5Var = (vj5) obj;
                if (z2 && ((Boolean) goVar.v.getValue()).booleanValue() && ((l27) ((n27) m27Var).a.getValue()).a != 1) {
                    z = true;
                }
                vj5Var.e(z);
                return woiVar;
            case 8:
                l8e l8eVar2 = (l8e) obj;
                j8e.e(l8eVar2, null, new sk((byte) 13, (gt5) obj2, z2));
                j8e.s(l8eVar2, ((Boolean) ((d5g) obj3).getValue()).booleanValue());
                return woiVar;
            case 9:
                mpi mpiVar = (mpi) obj3;
                kpi kpiVar = (kpi) obj2;
                ((kd4) obj).getClass();
                if (z2) {
                    AtomicReference atomicReference = mpiVar.e;
                    while (true) {
                        Object obj5 = atomicReference.get();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj6 : (List) obj5) {
                            if (!e77.i(obj6, kpiVar)) {
                                arrayList2.add(obj6);
                            }
                        }
                        ArrayList arrayListG1 = ql2.g1(arrayList2, kpiVar);
                        do {
                            if (!atomicReference.compareAndSet(obj5, arrayListG1)) {
                            }
                        } while (atomicReference.get() == obj5);
                    }
                }
                return new ipi(z2, mpiVar, kpiVar);
            default:
                tn7 tn7Var = (tn7) obj;
                tn7Var.getClass();
                List list3 = ((a58) obj3).e;
                int size = list3.size();
                cz2 cz2Var = new cz2(329696715, true, new r8k(list3, (l7k) obj2, z2));
                for (int i2 = 0; i2 < size; i2++) {
                    long id = ((d8k) list3.get(i2)).getId();
                    cz2 cz2Var2 = new cz2(499182208, true, new ln7(cz2Var, i2, b2));
                    if (id != Long.MIN_VALUE && id <= -4611686018427387904L) {
                        ds.i("You may not specify item ids less than -4611686018427387904 in a Glance\nwidget. These are reserved.");
                        return null;
                    }
                    tn7Var.a.add(new k3b(Long.valueOf(id), cz2Var2));
                }
                return woiVar;
        }
    }

    public /* synthetic */ qt0(Object obj, Object obj2, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
    }

    public /* synthetic */ qt0(Object obj, boolean z, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
    }

    public /* synthetic */ qt0(boolean z, gt5 gt5Var, e4a e4aVar) {
        this.q = (byte) 3;
        this.t = z;
        this.v = gt5Var;
        this.u = e4aVar;
    }

    public /* synthetic */ qt0(boolean z, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
        this.v = obj2;
    }
}
