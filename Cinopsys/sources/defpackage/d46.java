package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d46 {
    public static final ef8 a = new ef8("GoogleDriveManager");

    public static gi4 a(String str) {
        bi4 bi4Var = new bi4(new g9a(), new cc(str, (byte) 6));
        bi4Var.d();
        return bi4Var.a();
    }

    public static void b(String str) {
        ef8 ef8Var = a;
        gi4 gi4VarA = a(str);
        for (ni4 ni4Var : e(gi4VarA)) {
            try {
                gi4VarA.b().t(ni4Var.b()).f();
                ef8Var.getClass();
            } catch (Exception e) {
                leg.g0(ef8Var.a, lra.p("Failed to delete ", ni4Var.d(), " from Drive"), e);
            }
        }
    }

    public static byte[] c(String str, String str2) {
        str2.getClass();
        InputStream inputStreamO = a(str).b().u(str2).o();
        try {
            inputStreamO.getClass();
            byte[] bArrJ = tl8.J(inputStreamO);
            inputStreamO.close();
            return bArrJ;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(inputStreamO, th);
                throw th2;
            }
        }
    }

    public static oi4 d(String str) {
        ni4 ni4VarB0 = sy1.b0(e(a(str)));
        if (ni4VarB0 == null) {
            return null;
        }
        return new oi4(ni4VarB0.c(), ni4VarB0.e(), ni4VarB0.b(), ni4VarB0.a());
    }

    public static List e(gi4 gi4Var) {
        fi4 fi4VarY = gi4Var.b().y();
        fi4VarY.q();
        fi4VarY.o();
        fi4VarY.p();
        List listH = ((bb5) fi4VarY.f()).h();
        if (listH == null) {
            listH = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            String strL = ((va5) obj).l();
            strL.getClass();
            if (yy1.j0(strL)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            va5 va5Var = (va5) obj2;
            va5Var.getClass();
            String strH = va5Var.h();
            strH.getClass();
            String strL2 = va5Var.l();
            strL2.getClass();
            zs3 zs3VarJ = va5Var.j();
            long jB = zs3VarJ != null ? zs3VarJ.b() : 0L;
            Long lN = va5Var.n();
            long jLongValue = lN != null ? lN.longValue() : 0L;
            Map mapM = va5Var.m();
            String str = mapM != null ? (String) mapM.get("appVersion") : null;
            String strL3 = va5Var.l();
            strL3.getClass();
            arrayList2.add(new ni4(strH, strL2, jB, jLongValue, str, yy1.k0(strL3)));
        }
        return sy1.X(arrayList2);
    }
}
