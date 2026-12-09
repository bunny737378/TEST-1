package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u3d implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ u3d(ugd ugdVar) {
        this.q = (byte) 3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        wl2 wl2Var;
        wl2 wl2Var2;
        wl2 wl2Var3;
        byte b = this.q;
        woi woiVar = woi.a;
        wie wieVar = null;
        a5hVar = null;
        a5h a5hVar = null;
        f2gVar = null;
        f2g f2gVar = null;
        wieVar = null;
        int i = 0;
        switch (b) {
            case 0:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 1:
                ((et5) obj).b();
                return woiVar;
            case 2:
                return new ofd();
            case 3:
                ((up3) obj).getClass();
                throw new zca(0);
            case 4:
                obj.getClass();
                return "Unexpected DAO return type converter " + obj + ". Annotate DaoReturnTypeConverter class with @ProvidedDaoReturnTypeConverter annotation or remove this converter from the builder.";
            case 5:
                obj.getClass();
                return "Unexpected column type converter " + obj + ". Annotate ColumnTypeConverter class with @ProvidedColumnTypeConverter annotation or remove this converter from the builder.";
            case 6:
                return woiVar;
            case 7:
                return new ekd((Map) obj);
            case 8:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Boolean bool = Boolean.FALSE;
                e77.i(obj2, bool);
                if (obj2 != null) {
                    wl2Var = obj2.equals(bool) ? new wl2(rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u)) : new wl2(((long) ((Integer) obj2).intValue()) << 32);
                } else {
                    wl2Var = null;
                }
                wl2Var.getClass();
                long j = wl2Var.a;
                Object obj3 = list.get(1);
                gt5 gt5Var = knd.w.t;
                e77.i(obj3, bool);
                e6h e6hVar = obj3 != null ? (e6h) gt5Var.j(obj3) : null;
                e6hVar.getClass();
                long j2 = e6hVar.a;
                Object obj4 = list.get(2);
                po5 po5Var = po5.t;
                po5 po5Var2 = (e77.i(obj4, bool) || obj4 == null) ? null : (po5) ((gt5) knd.n.u).j(obj4);
                Object obj5 = list.get(3);
                fo5 fo5Var = (e77.i(obj5, bool) || obj5 == null) ? null : (fo5) ((gt5) knd.u.u).j(obj5);
                Object obj6 = list.get(4);
                io5 io5Var = (e77.i(obj6, bool) || obj6 == null) ? null : (io5) ((gt5) knd.v.u).j(obj6);
                Object obj7 = list.get(6);
                String str = obj7 != null ? (String) obj7 : null;
                Object obj8 = list.get(7);
                e77.i(obj8, bool);
                e6h e6hVar2 = obj8 != null ? (e6h) gt5Var.j(obj8) : null;
                e6hVar2.getClass();
                long j3 = e6hVar2.a;
                Object obj9 = list.get(8);
                ge1 ge1Var = (e77.i(obj9, bool) || obj9 == null) ? null : (ge1) ((gt5) knd.o.u).j(obj9);
                Object obj10 = list.get(9);
                f4h f4hVar = (e77.i(obj10, bool) || obj10 == null) ? null : (f4h) ((gt5) knd.l.u).j(obj10);
                Object obj11 = list.get(10);
                pd8 pd8Var = pd8.u;
                pd8 pd8Var2 = (e77.i(obj11, bool) || obj11 == null) ? null : (pd8) ((gt5) knd.z.u).j(obj11);
                Object obj12 = list.get(11);
                e77.i(obj12, bool);
                if (obj12 != null) {
                    wl2Var2 = obj12.equals(bool) ? new wl2(rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u)) : new wl2(((long) ((Integer) obj12).intValue()) << 32);
                } else {
                    wl2Var2 = null;
                }
                wl2Var2.getClass();
                long j4 = wl2Var2.a;
                Object obj13 = list.get(12);
                j0h j0hVar = (e77.i(obj13, bool) || obj13 == null) ? null : (j0h) ((gt5) knd.k.u).j(obj13);
                Object obj14 = list.get(13);
                pq6 pq6Var = knd.p;
                if (!e77.i(obj14, bool) && obj14 != null) {
                    wieVar = (wie) ((gt5) pq6Var.u).j(obj14);
                }
                return new f2g(j, j2, po5Var2, fo5Var, io5Var, (gn5) null, str, j3, ge1Var, f4hVar, pd8Var2, j4, j0hVar, wieVar, 49184);
            case 9:
                obj.getClass();
                List list2 = (List) obj;
                Object obj15 = list2.get(1);
                List list3 = (e77.i(obj15, Boolean.FALSE) || obj15 == null) ? null : (List) ((gt5) knd.a.u).j(obj15);
                Object obj16 = list2.get(0);
                String str2 = obj16 != null ? (String) obj16 : null;
                str2.getClass();
                return new b40(list3, str2);
            case 10:
                obj.getClass();
                List list4 = (List) obj;
                Object obj17 = list4.get(0);
                gt5 gt5Var2 = (gt5) knd.i.u;
                Boolean bool2 = Boolean.FALSE;
                f2g f2gVar2 = (e77.i(obj17, bool2) || obj17 == null) ? null : (f2g) gt5Var2.j(obj17);
                Object obj18 = list4.get(1);
                f2g f2gVar3 = (e77.i(obj18, bool2) || obj18 == null) ? null : (f2g) gt5Var2.j(obj18);
                Object obj19 = list4.get(2);
                f2g f2gVar4 = (e77.i(obj19, bool2) || obj19 == null) ? null : (f2g) gt5Var2.j(obj19);
                Object obj20 = list4.get(3);
                if (!e77.i(obj20, bool2) && obj20 != null) {
                    f2gVar = (f2g) gt5Var2.j(obj20);
                }
                return new a5h(f2gVar2, f2gVar3, f2gVar4, f2gVar);
            case 11:
                obj.getClass();
                return new j0h(((Integer) obj).intValue());
            case 12:
                obj.getClass();
                List list5 = (List) obj;
                return new f4h(((Number) list5.get(0)).floatValue(), ((Number) list5.get(1)).floatValue());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                obj.getClass();
                List list6 = (List) obj;
                Object obj21 = list6.get(0);
                gt5 gt5Var3 = knd.w.t;
                Boolean bool3 = Boolean.FALSE;
                e77.i(obj21, bool3);
                e6h e6hVar3 = obj21 != null ? (e6h) gt5Var3.j(obj21) : null;
                e6hVar3.getClass();
                long j5 = e6hVar3.a;
                Object obj22 = list6.get(1);
                e77.i(obj22, bool3);
                e6h e6hVar4 = obj22 != null ? (e6h) gt5Var3.j(obj22) : null;
                e6hVar4.getClass();
                return new h4h(j5, e6hVar4.a);
            case 14:
                obj.getClass();
                return new po5(((Integer) obj).intValue());
            case 15:
                obj.getClass();
                return new ge1(((Float) obj).floatValue());
            case 16:
                obj.getClass();
                List list7 = (List) obj;
                Object obj23 = list7.get(0);
                Integer num = obj23 != null ? (Integer) obj23 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj24 = list7.get(1);
                Integer num2 = obj24 != null ? (Integer) obj24 : null;
                num2.getClass();
                return new h5h(ual.c(iIntValue, num2.intValue()));
            case 17:
                obj.getClass();
                List list8 = (List) obj;
                Object obj25 = list8.get(0);
                Boolean bool4 = Boolean.FALSE;
                e77.i(obj25, bool4);
                if (obj25 != null) {
                    wl2Var3 = obj25.equals(bool4) ? new wl2(rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u)) : new wl2(((long) ((Integer) obj25).intValue()) << 32);
                } else {
                    wl2Var3 = null;
                }
                wl2Var3.getClass();
                long j6 = wl2Var3.a;
                Object obj26 = list8.get(1);
                jnd jndVar = knd.y;
                e77.i(obj26, bool4);
                rma rmaVar = obj26 != null ? (rma) jndVar.t.j(obj26) : null;
                rmaVar.getClass();
                long j7 = rmaVar.a;
                Object obj27 = list8.get(2);
                Float f = obj27 != null ? (Float) obj27 : null;
                f.getClass();
                return new wie(j6, j7, f.floatValue());
            case 18:
                String str3 = obj != null ? (String) obj : null;
                str3.getClass();
                return new qsi(str3);
            case 19:
                obj.getClass();
                return new xyg(((Integer) obj).intValue());
            case 20:
                obj.getClass();
                return new n0h(((Integer) obj).intValue());
            case 21:
                obj.getClass();
                List list9 = (List) obj;
                ArrayList arrayList = new ArrayList(list9.size());
                int size = list9.size();
                while (i < size) {
                    Object obj28 = list9.get(i);
                    a40 a40Var = (e77.i(obj28, Boolean.FALSE) || obj28 == null) ? null : (a40) ((gt5) knd.b.u).j(obj28);
                    a40Var.getClass();
                    arrayList.add(a40Var);
                    i++;
                }
                return arrayList;
            case 22:
                obj.getClass();
                return new fr6(((Integer) obj).intValue());
            case 23:
                obj.getClass();
                return new fo5(((Integer) obj).intValue());
            case 24:
                obj.getClass();
                return new io5(((Integer) obj).intValue());
            case 25:
                Boolean bool5 = Boolean.FALSE;
                if (e77.i(obj, bool5)) {
                    return new e6h(qt.M(Float.NaN, 0L));
                }
                obj.getClass();
                List list10 = (List) obj;
                Object obj29 = list10.get(0);
                Float f2 = obj29 != null ? (Float) obj29 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj30 = list10.get(1);
                jnd jndVar2 = knd.x;
                e77.i(obj30, bool5);
                f6h f6hVar = obj30 != null ? (f6h) jndVar2.t.j(obj30) : null;
                f6hVar.getClass();
                return new e6h(qt.M(fFloatValue, f6hVar.a));
            case 26:
                if (e77.i(obj, 0)) {
                    return new f6h(8589934592L);
                }
                return e77.i(obj, 1) ? new f6h(4294967296L) : new f6h(0L);
            case 27:
                if (e77.i(obj, Boolean.FALSE)) {
                    return new rma(9205357640488583168L);
                }
                obj.getClass();
                List list11 = (List) obj;
                Object obj31 = list11.get(0);
                Float f3 = obj31 != null ? (Float) obj31 : null;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Object obj32 = list11.get(1);
                Float f4 = obj32 != null ? (Float) obj32 : null;
                f4.getClass();
                return new rma((((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
            case 28:
                obj.getClass();
                List list12 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list12.size());
                int size2 = list12.size();
                while (i < size2) {
                    Object obj33 = list12.get(i);
                    kd8 kd8Var = (e77.i(obj33, Boolean.FALSE) || obj33 == null) ? null : (kd8) ((gt5) knd.A.u).j(obj33);
                    kd8Var.getClass();
                    arrayList2.add(kd8Var);
                    i++;
                }
                return new pd8(arrayList2);
            default:
                obj.getClass();
                List list13 = (List) obj;
                Object obj34 = list13.get(0);
                String str4 = obj34 != null ? (String) obj34 : null;
                str4.getClass();
                Object obj35 = list13.get(1);
                pq6 pq6Var2 = knd.j;
                if (!e77.i(obj35, Boolean.FALSE) && obj35 != null) {
                    a5hVar = (a5h) ((gt5) pq6Var2.u).j(obj35);
                }
                return new ov7(str4, a5hVar);
        }
    }

    public /* synthetic */ u3d(byte b) {
        this.q = b;
    }
}
