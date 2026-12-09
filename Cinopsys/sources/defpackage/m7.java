package defpackage;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m7 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ m7(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v0, types: [mp4] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        lcc lccVar;
        v2 v2VarK0;
        v2 v2VarK1;
        v2 v2VarK2;
        v2 v2VarK3;
        v2 v2VarK4;
        v2 v2VarK5;
        v2 v2VarK6;
        v2 v2VarK7;
        v2 v2VarK8;
        ?? arrayList;
        ?? arrayList2;
        ?? arrayList3;
        ?? arrayList4;
        ?? arrayList5;
        ?? arrayList6;
        ?? arrayList7;
        ?? arrayList8;
        int i;
        Object value2;
        Object value3;
        zfa zfaVarA;
        sh9 sh9VarL;
        ja3 ja3Var2 = null;
        int i2 = 0;
        switch (this.q) {
            case 0:
                ((Boolean) obj).getClass();
                ((w7) this.t).c(w7.o, null);
                return woi.a;
            case 1:
                j27 j27Var = (j27) this.t;
                if (Build.VERSION.SDK_INT >= 34) {
                    x4.l(j27Var.u(), (View) j27Var.t);
                }
                return woi.a;
            case 2:
                ((j27) this.t).S();
                return woi.a;
            case 3:
                Object objF = ((yz) this.t).f(ja3Var, new Float(dv0.a.b(((tu0) obj).c)));
                return objF != jc3.q ? woi.a : objF;
            case 4:
                ((et5) this.t).b();
                return woi.a;
            case 5:
                Object objK = ml7.k((ml7) this.t, 0, ja3Var);
                return objK != jc3.q ? woi.a : objK;
            case 6:
                j27 j27Var2 = ((yh3) this.t).c;
                j27Var2.H().updateCursorAnchorInfo((View) j27Var2.t, (CursorAnchorInfo) obj);
                return woi.a;
            case 7:
                do7 do7Var = (do7) this.t;
                pq6 pq6Var = do7.w;
                do7Var.j(0, 0);
                return woi.a;
            case 8:
                ((ArrayList) this.t).add(obj);
                return woi.a;
            case 9:
                vf7 vf7Var = (vf7) this.t;
                ri2 ri2Var = vf7Var.a;
                n5g n5gVar = vf7Var.b;
                ?? arrayList9 = mp4.q;
                p4g p4gVar = vf7Var.k;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                p4g p4gVar2 = vf7Var.l;
                if (p4gVar2 != null) {
                    p4gVar2.l(null);
                }
                p4g p4gVar3 = vf7Var.m;
                if (p4gVar3 != null) {
                    p4gVar3.l(null);
                }
                do {
                    value = n5gVar.getValue();
                    lccVar = (lcc) value;
                    mx6 mx6Var = lccVar.b;
                    if (mx6Var != null) {
                        ArrayList arrayList10 = new ArrayList(rl2.t0(mx6Var, 10));
                        Iterator it = mx6Var.iterator();
                        while (it.hasNext()) {
                            arrayList10.add(q0a.f((q0a) it.next(), null, null, null, null, null, null, null, false, 262143));
                        }
                        v2VarK0 = ayc.k0(arrayList10);
                    } else {
                        v2VarK0 = null;
                    }
                    mx6 mx6Var2 = lccVar.c;
                    if (mx6Var2 != null) {
                        ArrayList arrayList11 = new ArrayList(rl2.t0(mx6Var2, 10));
                        Iterator it2 = mx6Var2.iterator();
                        while (it2.hasNext()) {
                            arrayList11.add(q0a.f((q0a) it2.next(), null, null, null, null, null, null, null, false, 262143));
                        }
                        v2VarK1 = ayc.k0(arrayList11);
                    } else {
                        v2VarK1 = null;
                    }
                    mx6 mx6Var3 = lccVar.E;
                    if (mx6Var3 != null) {
                        ArrayList arrayList12 = new ArrayList(rl2.t0(mx6Var3, 10));
                        Iterator it3 = mx6Var3.iterator();
                        while (it3.hasNext()) {
                            arrayList12.add(jk4.a((jk4) it3.next(), null, null, null, null, null, null, null, null, false, 65535));
                        }
                        v2VarK2 = ayc.k0(arrayList12);
                    } else {
                        v2VarK2 = null;
                    }
                    mx6 mx6Var4 = lccVar.d;
                    if (mx6Var4 != null) {
                        ArrayList arrayList13 = new ArrayList(rl2.t0(mx6Var4, 10));
                        Iterator it4 = mx6Var4.iterator();
                        while (it4.hasNext()) {
                            arrayList13.add(l1f.j((l1f) it4.next(), null, null, null, null, null, null, null, null, false, 130023423));
                        }
                        v2VarK3 = ayc.k0(arrayList13);
                    } else {
                        v2VarK3 = null;
                    }
                    mx6 mx6Var5 = lccVar.f;
                    if (mx6Var5 != null) {
                        ArrayList arrayList14 = new ArrayList(rl2.t0(mx6Var5, 10));
                        Iterator it5 = mx6Var5.iterator();
                        while (it5.hasNext()) {
                            arrayList14.add(m0f.f((m0f) it5.next(), null, null, null, null, null, null, null, false, 132120575));
                        }
                        v2VarK4 = ayc.k0(arrayList14);
                    } else {
                        v2VarK4 = null;
                    }
                    mx6 mx6Var6 = lccVar.e;
                    if (mx6Var6 != null) {
                        ArrayList arrayList15 = new ArrayList(rl2.t0(mx6Var6, 10));
                        Iterator it6 = mx6Var6.iterator();
                        while (it6.hasNext()) {
                            arrayList15.add(k1f.a((k1f) it6.next(), null, null, null, null, null, null, null, false, 393215));
                        }
                        v2VarK5 = ayc.k0(arrayList15);
                    } else {
                        v2VarK5 = null;
                    }
                    mx6 mx6Var7 = lccVar.i;
                    if (mx6Var7 != null) {
                        ArrayList arrayList16 = new ArrayList(rl2.t0(mx6Var7, 10));
                        Iterator it7 = mx6Var7.iterator();
                        while (it7.hasNext()) {
                            arrayList16.add(m0f.f((m0f) it7.next(), null, null, null, null, null, null, null, false, 132120575));
                        }
                        v2VarK6 = ayc.k0(arrayList16);
                    } else {
                        v2VarK6 = null;
                    }
                    mx6 mx6Var8 = lccVar.F;
                    if (mx6Var8 != null) {
                        ArrayList arrayList17 = new ArrayList(rl2.t0(mx6Var8, 10));
                        Iterator it8 = mx6Var8.iterator();
                        while (it8.hasNext()) {
                            arrayList17.add(pk4.a((pk4) it8.next(), null, null, null, null, null, null, null, null, null, false, 131071));
                        }
                        v2VarK7 = ayc.k0(arrayList17);
                    } else {
                        v2VarK7 = null;
                    }
                    mx6 mx6Var9 = lccVar.G;
                    if (mx6Var9 != null) {
                        ArrayList arrayList18 = new ArrayList(rl2.t0(mx6Var9, 10));
                        Iterator it9 = mx6Var9.iterator();
                        while (it9.hasNext()) {
                            arrayList18.add(lk4.a((lk4) it9.next(), null, null, null, null, null, false, null, 7167));
                        }
                        v2VarK8 = ayc.k0(arrayList18);
                    } else {
                        v2VarK8 = null;
                    }
                } while (!n5gVar.i(value, lcc.b(lccVar, false, v2VarK0, v2VarK1, v2VarK3, v2VarK5, v2VarK4, false, false, v2VarK6, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, v2VarK2, v2VarK7, v2VarK8, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741505, -2, -1, -1, 7)));
                lcc lccVar2 = (lcc) n5gVar.getValue();
                mx6 mx6Var10 = lccVar2.b;
                if (mx6Var10 != null) {
                    arrayList = new ArrayList(rl2.t0(mx6Var10, 10));
                    Iterator it10 = mx6Var10.iterator();
                    while (it10.hasNext()) {
                        arrayList.add(((q0a) it10.next()).a);
                    }
                } else {
                    arrayList = arrayList9;
                }
                mx6 mx6Var11 = lccVar2.c;
                if (mx6Var11 != null) {
                    arrayList2 = new ArrayList(rl2.t0(mx6Var11, 10));
                    Iterator it11 = mx6Var11.iterator();
                    while (it11.hasNext()) {
                        arrayList2.add(((q0a) it11.next()).a);
                    }
                } else {
                    arrayList2 = arrayList9;
                }
                ArrayList arrayListF1 = ql2.f1(arrayList, arrayList2);
                mx6 mx6Var12 = lccVar2.E;
                if (mx6Var12 != null) {
                    arrayList3 = new ArrayList(rl2.t0(mx6Var12, 10));
                    Iterator it12 = mx6Var12.iterator();
                    while (it12.hasNext()) {
                        arrayList3.add(((jk4) it12.next()).a);
                    }
                } else {
                    arrayList3 = arrayList9;
                }
                ArrayList arrayListF2 = ql2.f1(arrayListF1, arrayList3);
                mx6 mx6Var13 = lccVar2.d;
                if (mx6Var13 != null) {
                    arrayList4 = new ArrayList(rl2.t0(mx6Var13, 10));
                    Iterator it13 = mx6Var13.iterator();
                    while (it13.hasNext()) {
                        arrayList4.add(((l1f) it13.next()).a);
                    }
                } else {
                    arrayList4 = arrayList9;
                }
                mx6 mx6Var14 = lccVar2.f;
                if (mx6Var14 != null) {
                    arrayList5 = new ArrayList(rl2.t0(mx6Var14, 10));
                    Iterator it14 = mx6Var14.iterator();
                    while (it14.hasNext()) {
                        arrayList5.add(((m0f) it14.next()).a);
                    }
                } else {
                    arrayList5 = arrayList9;
                }
                ArrayList arrayListF3 = ql2.f1(arrayList4, arrayList5);
                mx6 mx6Var15 = lccVar2.e;
                if (mx6Var15 != null) {
                    arrayList6 = new ArrayList(rl2.t0(mx6Var15, 10));
                    Iterator it15 = mx6Var15.iterator();
                    while (it15.hasNext()) {
                        arrayList6.add(((k1f) it15.next()).a);
                    }
                } else {
                    arrayList6 = arrayList9;
                }
                ArrayList arrayListF4 = ql2.f1(arrayListF3, arrayList6);
                mx6 mx6Var16 = lccVar2.i;
                if (mx6Var16 != null) {
                    arrayList7 = new ArrayList(rl2.t0(mx6Var16, 10));
                    Iterator it16 = mx6Var16.iterator();
                    while (it16.hasNext()) {
                        arrayList7.add(((m0f) it16.next()).a);
                    }
                } else {
                    arrayList7 = arrayList9;
                }
                ArrayList arrayListF5 = ql2.f1(arrayListF4, arrayList7);
                mx6 mx6Var17 = lccVar2.F;
                if (mx6Var17 != null) {
                    arrayList8 = new ArrayList(rl2.t0(mx6Var17, 10));
                    Iterator it17 = mx6Var17.iterator();
                    while (it17.hasNext()) {
                        arrayList8.add(((pk4) it17.next()).a);
                    }
                } else {
                    arrayList8 = arrayList9;
                }
                ArrayList arrayListF6 = ql2.f1(arrayListF5, arrayList8);
                mx6 mx6Var18 = lccVar2.G;
                if (mx6Var18 != null) {
                    arrayList9 = new ArrayList(rl2.t0(mx6Var18, 10));
                    Iterator it18 = mx6Var18.iterator();
                    while (it18.hasNext()) {
                        arrayList9.add(((lk4) it18.next()).a);
                    }
                }
                ArrayList arrayListF7 = ql2.f1(arrayListF6, arrayList9);
                byte b = 1;
                boolean z = (arrayListF2.isEmpty() && arrayListF7.isEmpty()) ? false : true;
                if (z) {
                    vf7Var.i.n(null, Boolean.TRUE);
                    vf7Var.n++;
                }
                int i3 = vf7Var.n;
                if (arrayListF2.isEmpty()) {
                    i = 3;
                } else {
                    i = 3;
                    vf7Var.k = i53.A(ri2Var, null, null, new tf7(vf7Var, arrayListF2, null, (byte) 0), 3);
                }
                if (!arrayListF7.isEmpty()) {
                    vf7Var.l = i53.A(ri2Var, null, null, new tf7(vf7Var, arrayListF7, null, (byte) 1), i);
                }
                if (z) {
                    i53.A(ri2Var, null, null, new fl0(vf7Var, i3, null, (byte) 6), i);
                }
                if (vf7Var.e.i() && !arrayListF7.isEmpty()) {
                    vf7Var.m = i53.A(ri2Var, null, null, new uf7(vf7Var, ja3Var2, b), i);
                }
                return woi.a;
            case 10:
                List list = (List) obj;
                n5g n5gVar2 = ((f5a) this.t).e;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, c5a.a((c5a) value2, ayc.h0(list), null, null, null, false, null, null, null, false, null, false, false, null, false, null, 65532)));
                return woi.a;
            case 11:
                mx6 mx6Var19 = (mx6) obj;
                ega egaVar = (ega) this.t;
                n5g n5gVar3 = egaVar.g;
                do {
                    value3 = n5gVar3.getValue();
                    zfaVarA = zfa.a((zfa) value3, mx6Var19, null, null, false, null, null, 0, null, false, 1018);
                } while (!n5gVar3.i(value3, zfa.a(zfaVarA, null, ega.e(zfaVarA), null, false, null, null, 0, null, false, 1021)));
                ArrayList arrayList19 = new ArrayList();
                for (Object obj2 : mx6Var19) {
                    if (((bea) obj2).h == null) {
                        arrayList19.add(obj2);
                    }
                }
                ArrayList arrayList20 = new ArrayList();
                int size = arrayList19.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj3 = arrayList19.get(i4);
                    i4++;
                    wh9 wh9Var = ((bea) obj3).b;
                    if (wh9Var != wh9.t && wh9Var != wh9.z) {
                        arrayList20.add(obj3);
                    }
                }
                ArrayList arrayList21 = new ArrayList(rl2.t0(arrayList20, 10));
                int size2 = arrayList20.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj4 = arrayList20.get(i5);
                    i5++;
                    arrayList21.add(((bea) obj4).c);
                }
                ArrayList arrayList22 = new ArrayList();
                int size3 = arrayList19.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj5 = arrayList19.get(i6);
                    i6++;
                    if (((bea) obj5).b == wh9.t) {
                        arrayList22.add(obj5);
                    }
                }
                ArrayList arrayList23 = new ArrayList(rl2.t0(arrayList22, 10));
                int size4 = arrayList22.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList22.get(i7);
                    i7++;
                    arrayList23.add(((bea) obj6).c);
                }
                ArrayList arrayList24 = new ArrayList();
                for (Object obj7 : mx6Var19) {
                    bea beaVar = (bea) obj7;
                    if (beaVar.b == wh9.z && beaVar.f == null) {
                        arrayList24.add(obj7);
                    }
                }
                ArrayList arrayList25 = new ArrayList(rl2.t0(arrayList24, 10));
                int size5 = arrayList24.size();
                while (i2 < size5) {
                    Object obj8 = arrayList24.get(i2);
                    i2++;
                    arrayList25.add(((bea) obj8).c);
                }
                if (!arrayList21.isEmpty() || !arrayList23.isEmpty() || !arrayList25.isEmpty()) {
                    i53.A(e9e.r(egaVar), null, null, new y7a((Object) egaVar, (Object) arrayList21, (Object) arrayList23, (Object) arrayList25, (ja3) null, (byte) 1), 3);
                }
                return woi.a;
            case 12:
                th9 th9Var = (th9) obj;
                if (th9Var != null && (sh9VarL = h9c.L(th9Var)) != null) {
                    ((gt5) this.t).j(sh9VarL);
                }
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ck5.b((ck5) this.t);
                return woi.a;
            case 14:
                ((gw0) this.t).a = ((Boolean) obj).booleanValue();
                return woi.a;
            case 15:
                ((h1h) this.t).a0.setValue(Boolean.FALSE);
                return woi.a;
            default:
                ((m7j) this.t).a.j(null);
                return woi.a;
        }
    }
}
