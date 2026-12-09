package defpackage;

import android.os.Trace;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zx3 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ zx3(xw2 xw2Var, String str, et5 et5Var, d3a d3aVar, lx1 lx1Var) {
        this.q = (byte) 1;
        this.t = str;
        this.u = et5Var;
        this.v = d3aVar;
        this.w = lx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte b = this.q;
        Object obj = this.w;
        Object obj2 = this.v;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                by3 by3Var = (by3) obj4;
                pr0 pr0Var = (pr0) obj3;
                String str = pr0Var.a;
                shi shiVar = (shi) obj2;
                iq0 iq0Var = (iq0) obj;
                by3Var.getClass();
                Logger logger = by3.f;
                try {
                    lhi lhiVarA = by3Var.c.a(str);
                    if (lhiVarA == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        shiVar.b(new IllegalArgumentException(str2));
                    } else {
                        by3Var.e.p(new c33(by3Var, pr0Var, ((k32) lhiVarA).a(iq0Var), (byte) 2));
                        shiVar.b(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    shiVar.b(e);
                    return;
                }
            case 1:
                String strSubstring = (String) obj4;
                et5 et5Var = (et5) obj3;
                d3a d3aVar = (d3a) obj2;
                lx1 lx1Var = (lx1) obj;
                boolean zC = d26.C();
                if (zC) {
                    try {
                        if (strSubstring.length() > 127) {
                            strSubstring = strSubstring.substring(0, 127);
                        }
                        Trace.beginSection(strSubstring);
                    } catch (Throwable th) {
                        if (zC) {
                            Trace.endSection();
                        }
                        throw th;
                    }
                }
                try {
                    et5Var.b();
                    dra draVar = ehd.v;
                    d3aVar.g(draVar);
                    lx1Var.a(draVar);
                    break;
                } catch (Throwable th2) {
                    d3aVar.g(new cra(th2));
                    lx1Var.b(th2);
                    break;
                }
                if (zC) {
                    Trace.endSection();
                    return;
                }
                return;
            default:
                WorkDatabase workDatabase = (WorkDatabase) obj4;
                bck bckVar = (bck) obj3;
                List list = (List) obj2;
                n33 n33Var = (n33) obj;
                gdk gdkVarW = workDatabase.w();
                String str3 = bckVar.a;
                gdkVarW.getClass();
                str3.getClass();
                if (((Boolean) bki.P(gdkVarW.a, true, false, new e60(str3, (byte) 17))).booleanValue()) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((mod) it.next()).d(bckVar.a);
                }
                pod.b(n33Var, workDatabase, list);
                return;
        }
    }

    public /* synthetic */ zx3(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }
}
