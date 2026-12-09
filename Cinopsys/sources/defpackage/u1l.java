package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u1l {
    public static final vjk a = dq4.v();
    public static volatile boolean b = false;

    public static void a(int i, String str, List list) {
        if (list.size() == i) {
            return;
        }
        ds.i(lra.n(i, list.size(), str, " operation requires ", " parameters found "));
    }

    public static void b(int i, String str, List list) {
        if (list.size() >= i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i + " parameters found " + list.size());
    }

    public static void c(int i, String str, ArrayList arrayList) {
        if (arrayList.size() <= i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i + " parameters found " + arrayList.size());
    }

    public static boolean d(dsk dskVar) {
        if (dskVar == null) {
            return false;
        }
        Double dE = dskVar.e();
        return !dE.isNaN() && dE.doubleValue() >= 0.0d && dE.equals(Double.valueOf(Math.floor(dE.doubleValue())));
    }

    public static otk e(String str) {
        otk otkVar;
        if (str == null || str.isEmpty()) {
            otkVar = null;
        } else {
            otkVar = (otk) otk.D0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (otkVar != null) {
            return otkVar;
        }
        ds.i(bjb.p("Unsupported commandId ", str));
        return null;
    }

    public static boolean f(dsk dskVar, dsk dskVar2) {
        if (!dskVar.getClass().equals(dskVar2.getClass())) {
            return false;
        }
        if ((dskVar instanceof osk) || (dskVar instanceof bsk)) {
            return true;
        }
        if (dskVar instanceof cpk) {
            if (Double.isNaN(dskVar.e().doubleValue()) || Double.isNaN(dskVar2.e().doubleValue())) {
                return false;
            }
            return dskVar.e().equals(dskVar2.e());
        }
        if (dskVar instanceof lsk) {
            return dskVar.f().equals(dskVar2.f());
        }
        if (dskVar instanceof unk) {
            return dskVar.b().equals(dskVar2.b());
        }
        return dskVar == dskVar2;
    }

    public static int g(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    public static double h(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == 0.0d) {
            return d;
        }
        return ((double) (d > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d));
    }

    public static Object i(dsk dskVar) {
        if (dsk.j.equals(dskVar)) {
            return null;
        }
        if (dsk.i.equals(dskVar)) {
            return "";
        }
        if (dskVar instanceof yrk) {
            return j((yrk) dskVar);
        }
        if (!(dskVar instanceof fnk)) {
            return !dskVar.e().isNaN() ? dskVar.e() : dskVar.f();
        }
        ArrayList arrayList = new ArrayList();
        fnk fnkVar = (fnk) dskVar;
        int i = 0;
        while (i < fnkVar.s()) {
            if (i >= fnkVar.s()) {
                vbd.m(bjb.s(new StringBuilder(String.valueOf(i).length() + 21), "Out of bounds index: ", i));
                return null;
            }
            int i2 = i + 1;
            Object objI = i(fnkVar.t(i));
            if (objI != null) {
                arrayList.add(objI);
            }
            i = i2;
        }
        return arrayList;
    }

    public static HashMap j(yrk yrkVar) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList(yrkVar.q.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            Object objI = i(yrkVar.i(str));
            if (objI != null) {
                map.put(str, objI);
            }
        }
        return map;
    }

    public static void k(gi giVar) {
        int iG = g(giVar.l("runtime.counter").e().doubleValue() + 1.0d);
        if (iG <= 1000000) {
            giVar.j("runtime.counter", new cpk(Double.valueOf(iG)));
        } else {
            ds.r("Instructions allowed exceeded");
        }
    }
}
