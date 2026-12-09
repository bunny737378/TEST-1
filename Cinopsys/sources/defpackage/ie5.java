package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ie5 extends pbb {
    public static final pv d = pv.d();
    public final arh c;

    public ie5(arh arhVar) {
        this.c = arhVar;
    }

    public static boolean d(arh arhVar, int i) {
        if (arhVar != null) {
            pv pvVar = d;
            if (i > 1) {
                pvVar.f("Exceed MAX_SUBTRACE_DEEP:1");
                return false;
            }
            for (Map.Entry entry : arhVar.x().entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    String strTrim = str.trim();
                    if (strTrim.isEmpty()) {
                        pvVar.f("counterId is empty");
                    } else if (strTrim.length() > 100) {
                        pvVar.f("counterId exceeded max length 100");
                    } else if (((Long) entry.getValue()) == null) {
                        pvVar.f("invalid CounterValue:" + entry.getValue());
                        return false;
                    }
                }
                pvVar.f("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            }
            Iterator it = arhVar.D().iterator();
            while (it.hasNext()) {
                if (!d((arh) it.next(), i + 1)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e(arh arhVar, int i) {
        Long l;
        pv pvVar = d;
        if (arhVar == null) {
            pvVar.f("TraceMetric is null");
            return false;
        }
        if (i > 1) {
            pvVar.f("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        String strB = arhVar.B();
        if (strB != null) {
            String strTrim = strB.trim();
            if (!strTrim.isEmpty() && strTrim.length() <= 100) {
                if (arhVar.A() <= 0) {
                    pvVar.f("invalid TraceDuration:" + arhVar.A());
                    return false;
                }
                if (!arhVar.E()) {
                    pvVar.f("clientStartTimeUs is null.");
                    return false;
                }
                if (arhVar.B().startsWith("_st_") && ((l = (Long) arhVar.x().get("_fr_tot")) == null || l.compareTo((Long) 0L) <= 0)) {
                    pvVar.f("non-positive totalFrames in screen trace " + arhVar.B());
                    return false;
                }
                Iterator it = arhVar.D().iterator();
                while (it.hasNext()) {
                    if (!e((arh) it.next(), i + 1)) {
                        return false;
                    }
                }
                for (Map.Entry entry : arhVar.y().entrySet()) {
                    try {
                        pbb.b((String) entry.getKey(), (String) entry.getValue());
                    } catch (IllegalArgumentException e) {
                        pvVar.f(e.getLocalizedMessage());
                        return false;
                    }
                }
                return true;
            }
        }
        pvVar.f("invalid TraceId:" + arhVar.B());
        return false;
    }

    @Override // defpackage.pbb
    public final boolean a() {
        arh arhVar = this.c;
        boolean zE = e(arhVar, 0);
        pv pvVar = d;
        if (!zE) {
            pvVar.f("Invalid Trace:" + arhVar.B());
            return false;
        }
        if (arhVar.w() <= 0) {
            Iterator it = arhVar.D().iterator();
            while (it.hasNext()) {
                if (((arh) it.next()).w() > 0) {
                }
            }
            return true;
        }
        if (d(arhVar, 0)) {
            return true;
        }
        pvVar.f("Invalid Counters for Trace:" + arhVar.B());
        return false;
    }
}
