package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e94 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ float v;
    public final /* synthetic */ Object w;

    public /* synthetic */ e94(int i, float f, List list, gt5 gt5Var) {
        this.q = (byte) 2;
        this.u = i;
        this.v = f;
        this.w = list;
        this.t = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Integer numValueOf;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                t94.a((lv1) obj3, this.t, this.u, this.v, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                b5a.a((jp2) obj3, this.t, this.u, this.v, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                final xdg xdgVar = (xdg) obj;
                g63 g63Var = (g63) obj2;
                xdgVar.getClass();
                Boolean bool = Boolean.FALSE;
                int i = this.u;
                List<List> listD0 = i > 0 ? ql2.D0(xdgVar.J(new cz2(-223867091, true, new uj3((List) obj3, i, (byte) 2)), bool), i) : mp4.q;
                long j = g63Var.a;
                if (!g63.d(j)) {
                    ds.r("Table must have bounded width");
                    return null;
                }
                final float f = this.v;
                final float fH = (g63.h(j) - ((i + 1) * f)) / i;
                float size = (listD0.size() + 1) * f;
                int iIntValue = 0;
                long jE = h63.e(h63.b(0, ul8.R(fH), 0, 0, 13), j);
                final ArrayList arrayList = new ArrayList(rl2.t0(listD0, 10));
                for (List list : listD0) {
                    ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((sa9) it.next()).I(jE));
                    }
                    arrayList.add(arrayList2);
                }
                final ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    Iterator it2 = ((List) obj4).iterator();
                    if (it2.hasNext()) {
                        numValueOf = Integer.valueOf(((lib) it2.next()).t);
                        while (it2.hasNext()) {
                            Integer numValueOf2 = Integer.valueOf(((lib) it2.next()).t);
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                    } else {
                        numValueOf = null;
                    }
                    arrayList3.add(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
                }
                final int iH = g63.h(j);
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj5 = arrayList3.get(i3);
                    i3++;
                    iIntValue += ((Number) obj5).intValue();
                }
                final int iR = ul8.R(iIntValue + size);
                final gt5 gt5Var = this.t;
                return xdgVar.a0(iH, iR, np4.q, new gt5() { // from class: vrf
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        kib kibVar = (kib) obj6;
                        kibVar.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = arrayList;
                        int size4 = arrayList6.size();
                        float f2 = f;
                        float fFloatValue = f2;
                        int i4 = 0;
                        int i5 = 0;
                        while (i5 < size4) {
                            Object obj7 = arrayList6.get(i5);
                            i5++;
                            int i6 = i4 + 1;
                            if (i4 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            float f3 = f2 / 2.0f;
                            arrayList4.add(Float.valueOf(fFloatValue - f3));
                            float f4 = f2;
                            for (lib libVar : (List) obj7) {
                                if (i4 == 0) {
                                    arrayList5.add(Float.valueOf(f4 - f3));
                                }
                                kibVar.g(libVar, ul8.R(f4), ul8.R(fFloatValue), 0.0f);
                                f4 += fH + f2;
                                arrayList6 = arrayList6;
                                size4 = size4;
                            }
                            ArrayList arrayList7 = arrayList6;
                            int i7 = size4;
                            if (i4 == 0) {
                                arrayList5.add(Float.valueOf(f4 - f3));
                            }
                            fFloatValue += ((Number) arrayList3.get(i4)).floatValue() + f2;
                            i4 = i6;
                            arrayList6 = arrayList7;
                            size4 = i7;
                        }
                        arrayList4.add(Float.valueOf(fFloatValue - (f2 / 2.0f)));
                        sa9 sa9Var = (sa9) ql2.k1(xdgVar.J(new cz2(-1387549559, true, new nge((Object) gt5Var, (Object) new wwg(arrayList4, arrayList5), (byte) 10)), Boolean.TRUE));
                        int i8 = iH;
                        boolean z = i8 >= 0;
                        int i9 = iR;
                        if (!(z & (i9 >= 0))) {
                            l17.a("width(" + i8 + ") and height(" + i9 + ") must be >= 0");
                        }
                        kib.m(kibVar, sa9Var.I(h63.h(i8, i8, i9, i9)), 0, 0);
                        return woi.a;
                    }
                });
        }
    }

    public /* synthetic */ e94(Enum r1, gt5 gt5Var, int i, float f, int i2, byte b) {
        this.q = b;
        this.w = r1;
        this.t = gt5Var;
        this.u = i;
        this.v = f;
    }
}
