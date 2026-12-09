package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class pod {
    public static final String a = df8.g("Schedulers");

    public static void a(gdk gdkVar, dvg dvgVar, List list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gdkVar.g(((bdk) it.next()).a, jCurrentTimeMillis);
            }
        }
    }

    public static void b(n33 n33Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gdk gdkVarW = workDatabase.w();
        workDatabase.b();
        try {
            ugd ugdVar = gdkVarW.a;
            ugd ugdVar2 = gdkVarW.a;
            List list2 = (List) bki.P(ugdVar, true, false, new wwi((byte) 8));
            a(gdkVarW, n33Var.d, list2);
            List list3 = (List) bki.P(ugdVar2, true, false, new wwi((byte) 10));
            List list4 = (List) bki.P(ugdVar2, true, false, new wwi((byte) 12));
            a(gdkVarW, n33Var.d, list4);
            list4.addAll(list2);
            workDatabase.p();
            workDatabase.l();
            c(list4, list, true);
            c(list3, list, false);
        } catch (Throwable th) {
            workDatabase.l();
            throw th;
        }
    }

    public static void c(List list, List list2, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        bdk[] bdkVarArr = (bdk[]) list.toArray(new bdk[list.size()]);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            mod modVar = (mod) it.next();
            if (modVar.c() == z) {
                modVar.e(bdkVarArr);
            }
        }
    }
}
