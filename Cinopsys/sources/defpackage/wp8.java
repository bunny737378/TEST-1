package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class wp8 implements y84 {
    public final x9i a;
    public final ef8 b;
    public final List c;
    public final ArrayList d;
    public final ArrayList e;
    public final LinkedHashMap f;

    public wp8(x9i x9iVar) {
        x9iVar.getClass();
        this.a = x9iVar;
        this.b = new ef8("MdblistDiscoverCalendar");
        this.c = bn1.O(tv1.q, tv1.u);
        this.d = ql2.d1(ew1.x, ew1.v);
        this.e = ql2.d1(bx1.w, bx1.u);
        this.f = new LinkedHashMap();
    }

    @Override // defpackage.y84
    public final List a() {
        return this.e;
    }

    @Override // defpackage.y84
    public final Object b(ja3 ja3Var) {
        return mp4.q;
    }

    @Override // defpackage.y84
    public final Object c(ii iiVar) {
        return l("shows", iiVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v2 */
    @Override // defpackage.y84
    public final Object d(ew1 ew1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        vp8 vp8Var;
        dx3 dx3Var;
        cw1 cw1Var;
        cw1 cw1Var2;
        ?? A;
        ?? r14;
        if (la3Var instanceof vp8) {
            vp8Var = (vp8) la3Var;
            int i2 = vp8Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vp8Var.y = i2 - Integer.MIN_VALUE;
            } else {
                vp8Var = new vp8(this, la3Var);
            }
        } else {
            vp8Var = new vp8(this, la3Var);
        }
        Object obj = vp8Var.w;
        int i3 = vp8Var.y;
        cw1 cw1Var3 = null;
        if (i3 == 0) {
            d26.N(obj);
            dx3 dx3Var2 = new dx3(str, i);
            String str2 = ew1Var.q;
            String str3 = (String) dx3Var2.d;
            int i4 = dx3Var2.a;
            zi8 zi8VarF = rc5Var.f();
            vp8Var.v = dx3Var2;
            vp8Var.y = 1;
            Object objB = x9i.b(this.a, str2, str3, i4, zi8VarF, vp8Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
            obj = objB;
            dx3Var = dx3Var2;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dx3Var = vp8Var.v;
            d26.N(obj);
        }
        pbd pbdVar = (pbd) obj;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        List list = (List) pbdVar.d;
        mp4 mp4Var = mp4.q;
        if (list == null) {
            list = mp4Var;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String str4 = ((dw1) obj2).a;
            dx3Var.getClass();
            str4.getClass();
            ea8 ea8VarF = gu3.F(str4);
            if (ea8VarF != null) {
                ea8 ea8Var = (ea8) dx3Var.b;
                ea8 ea8Var2 = (ea8) dx3Var.c;
                ea8Var.getClass();
                int i5 = ka8.v;
                if (k2a.B(ea8Var, ea8Var2).contains(ea8VarF)) {
                    arrayList.add(obj2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj3 = arrayList.get(i6);
            i6++;
            dw1 dw1Var = (dw1) obj3;
            l1i l1iVar = dw1Var.b;
            String str5 = dw1Var.a;
            Integer num = l1iVar.c.d;
            if (num != null) {
                String strValueOf = String.valueOf(num.intValue());
                String str6 = l1iVar.a;
                bzh bzhVar = l1iVar.u;
                Integer num2 = l1iVar.b;
                if (bzhVar != null) {
                    String strB = bzhVar.b();
                    A = bzhVar.a();
                    r14 = strB;
                } else {
                    cw1 cw1Var4 = cw1Var3;
                    A = cw1Var4;
                    r14 = cw1Var4;
                }
                String str7 = l1iVar.e;
                String strZ = cz1.Z(str5);
                String str8 = strZ == null ? str5 : strZ;
                cw1Var = cw1Var3;
                Double d = l1iVar.k;
                Integer num3 = l1iVar.f;
                String str9 = l1iVar.z;
                List list2 = l1iVar.r;
                List list3 = list2 == null ? mp4Var : list2;
                vth vthVar = l1iVar.v;
                cw1Var2 = new cw1(strValueOf, num, str6, num2, (String) null, (String) r14, (String) A, str7, str5, str8, d, num3, str9, list3, (List) (vthVar != null ? vthVar.a : cw1Var), 2064);
            } else {
                cw1Var = cw1Var3;
                cw1Var2 = cw1Var;
            }
            if (cw1Var2 != null) {
                arrayList2.add(cw1Var2);
            }
            size = size;
            cw1Var3 = cw1Var;
        }
        return arrayList2;
    }

    @Override // defpackage.y84
    public final Object e(ii iiVar) {
        return l("movies", iiVar);
    }

    @Override // defpackage.y84
    public final List f() {
        return this.c;
    }

    @Override // defpackage.y84
    public final List g() {
        return this.d;
    }

    @Override // defpackage.y84
    public final int h() {
        return 180;
    }

    @Override // defpackage.y84
    public final Object i(String str, tv1 tv1Var, ja3 ja3Var) {
        return null;
    }

    @Override // defpackage.y84
    public final int j() {
        return 180;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r30v2 */
    @Override // defpackage.y84
    public final Object k(tv1 tv1Var, bx1 bx1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        up8 up8Var;
        dx3 dx3Var;
        ev1 ev1Var;
        ev1 ev1Var2;
        ?? A;
        ?? r14;
        if (la3Var instanceof up8) {
            up8Var = (up8) la3Var;
            int i2 = up8Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                up8Var.y = i2 - Integer.MIN_VALUE;
            } else {
                up8Var = new up8(this, la3Var);
            }
        } else {
            up8Var = new up8(this, la3Var);
        }
        Object obj = up8Var.w;
        int i3 = up8Var.y;
        ev1 ev1Var3 = null;
        if (i3 == 0) {
            d26.N(obj);
            dx3 dx3Var2 = new dx3(str, i);
            String str2 = bx1Var.q;
            String str3 = (String) dx3Var2.d;
            int i4 = dx3Var2.a;
            zi8 zi8VarF = rc5Var.f();
            up8Var.v = dx3Var2;
            up8Var.y = 1;
            Object objC = x9i.c(this.a, str2, str3, i4, zi8VarF, up8Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
            obj = objC;
            dx3Var = dx3Var2;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dx3Var = up8Var.v;
            d26.N(obj);
        }
        pbd pbdVar = (pbd) obj;
        if (!pbdVar.a()) {
            w46.g(pbdVar);
            return null;
        }
        List list = (List) pbdVar.d;
        mp4 mp4Var = mp4.q;
        if (list == null) {
            list = mp4Var;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (dx3Var.e(((ax1) obj2).a)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ax1 ax1Var = (ax1) obj3;
            hai haiVar = ax1Var.c;
            String str4 = ax1Var.a;
            zwh zwhVar = ax1Var.b;
            Integer num = haiVar.c.d;
            if (num != null) {
                String strValueOf = String.valueOf(num.intValue());
                String str5 = haiVar.a;
                bzh bzhVar = haiVar.u;
                Integer num2 = haiVar.b;
                if (bzhVar != null) {
                    String strB = bzhVar.b();
                    A = bzhVar.a();
                    r14 = strB;
                } else {
                    ev1 ev1Var4 = ev1Var3;
                    A = ev1Var4;
                    r14 = ev1Var4;
                }
                String str6 = haiVar.e;
                ev1Var = ev1Var3;
                int i6 = zwhVar.a;
                int i7 = zwhVar.b;
                String str7 = zwhVar.d;
                String strA0 = cz1.a0(str4);
                String str8 = strA0 == null ? str4 : strA0;
                Double d = haiVar.k;
                vw1 vw1VarB0 = cz1.b0(str4);
                Integer num3 = haiVar.f;
                String str9 = haiVar.y;
                List list2 = haiVar.r;
                List list3 = list2 == null ? mp4Var : list2;
                Integer num4 = haiVar.x;
                String str10 = haiVar.A;
                vth vthVar = haiVar.v;
                ev1Var2 = new ev1(strValueOf, num, str5, num2, (String) null, (String) r14, (String) A, str6, i6, i7, str7, (String) null, str4, str8, d, vw1VarB0, num3, str9, list3, num4, str10, (List) (vthVar != null ? vthVar.a : ev1Var), zwhVar.n, 32784);
            } else {
                ev1Var = ev1Var3;
                ev1Var2 = ev1Var;
            }
            if (ev1Var2 != null) {
                arrayList2.add(ev1Var2);
            }
            size = size;
            ev1Var3 = ev1Var;
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, la3 la3Var) {
        tp8 tp8Var;
        Object obj;
        wp8 wp8Var;
        Exception e;
        String str2;
        if (la3Var instanceof tp8) {
            tp8Var = (tp8) la3Var;
            int i = tp8Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                tp8Var.z = i - Integer.MIN_VALUE;
            } else {
                tp8Var = new tp8(this, la3Var);
            }
        } else {
            tp8Var = new tp8(this, la3Var);
        }
        Object obj2 = tp8Var.x;
        int i2 = tp8Var.z;
        mp4 mp4Var = mp4.q;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                try {
                    List list = (List) this.f.get(str);
                    if (list != null) {
                        return list;
                    }
                    x9i x9iVar = this.a;
                    tp8Var.v = str;
                    tp8Var.w = this;
                    tp8Var.z = 1;
                    Object objD = x9iVar.d(str, tp8Var);
                    jc3 jc3Var = jc3.q;
                    if (objD == jc3Var) {
                        return jc3Var;
                    }
                    obj = objD;
                    wp8Var = this;
                } catch (Exception e2) {
                    str2 = str;
                    e = e2;
                    leg.X0(this.b.a, null, cg5.n("Calendar ", str2, " genres failed: ", e.getMessage()), false);
                    return mp4Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wp8 wp8Var2 = tp8Var.w;
                str2 = tp8Var.v;
                try {
                    d26.N(obj2);
                    wp8Var = wp8Var2;
                    str = str2;
                    obj = obj2;
                } catch (Exception e3) {
                    e = e3;
                    leg.X0(this.b.a, null, cg5.n("Calendar ", str2, " genres failed: ", e.getMessage()), false);
                    return mp4Var;
                }
            }
            List<oyh> list2 = (List) ((pbd) obj).d;
            if (list2 == null) {
                list2 = mp4Var;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(list2, 10));
            for (oyh oyhVar : list2) {
                arrayList.add(new ha4(oyhVar.b, oyhVar.a));
            }
            wp8Var.f.put(str, arrayList);
            return arrayList;
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}
