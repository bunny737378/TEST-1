package defpackage;

import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class kaa extends cc0 implements bae {
    public static final pv z = pv.d();
    public final List q;
    public final GaugeManager t;
    public final qhi u;
    public final gaa v;
    public final WeakReference w;
    public String x;
    public boolean y;

    /* JADX WARN: Illegal instructions before constructor call */
    public kaa(qhi qhiVar) {
        bc0 bc0VarA = bc0.a();
        GaugeManager gaugeManager = GaugeManager.getInstance();
        super(bc0VarA);
        this.v = jaa.M();
        this.w = new WeakReference(this);
        this.u = qhiVar;
        this.t = gaugeManager;
        this.q = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }

    @Override // defpackage.bae
    public final void a(sbb sbbVar) {
        if (sbbVar == null) {
            z.f("Unable to add new SessionId to the Network Trace. Continuing without it.");
            return;
        }
        gaa gaaVar = this.v;
        if (!((jaa) gaaVar.t).E() || ((jaa) gaaVar.t).K()) {
            return;
        }
        this.q.add(sbbVar);
    }

    public final void b() {
        List listUnmodifiableList;
        SessionManager.getInstance().unregisterForSessionUpdates(this.w);
        unregisterForAppState();
        synchronized (this.q) {
            ArrayList arrayList = new ArrayList();
            for (sbb sbbVar : this.q) {
                if (sbbVar != null) {
                    arrayList.add(sbbVar);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        rbb[] rbbVarArrB = sbb.b(listUnmodifiableList);
        if (rbbVarArrB != null) {
            gaa gaaVar = this.v;
            List listAsList = Arrays.asList(rbbVarArrB);
            gaaVar.j();
            ((jaa) gaaVar.t).r(listAsList);
        }
        jaa jaaVar = (jaa) this.v.h();
        String str = this.x;
        if (str == null) {
            Pattern pattern = laa.a;
        } else if (laa.a.matcher(str).matches()) {
            z.a("Dropping network request from a 'User-Agent' that is not allowed");
            return;
        }
        if (this.y) {
            return;
        }
        qhi qhiVar = this.u;
        qhiVar.A.execute(new dy1(qhiVar, jaaVar, getAppState(), (byte) 8));
        this.y = true;
    }

    public final void c(String str) {
        iaa iaaVar;
        if (str != null) {
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    iaaVar = iaa.A;
                    break;
                case "GET":
                    iaaVar = iaa.u;
                    break;
                case "PUT":
                    iaaVar = iaa.v;
                    break;
                case "HEAD":
                    iaaVar = iaa.y;
                    break;
                case "POST":
                    iaaVar = iaa.w;
                    break;
                case "PATCH":
                    iaaVar = iaa.z;
                    break;
                case "TRACE":
                    iaaVar = iaa.B;
                    break;
                case "CONNECT":
                    iaaVar = iaa.C;
                    break;
                case "DELETE":
                    iaaVar = iaa.x;
                    break;
                default:
                    iaaVar = iaa.t;
                    break;
            }
            gaa gaaVar = this.v;
            gaaVar.j();
            ((jaa) gaaVar.t).O(iaaVar);
        }
    }

    public final void d(int i) {
        gaa gaaVar = this.v;
        gaaVar.j();
        ((jaa) gaaVar.t).P(i);
    }

    public final void e(long j) {
        gaa gaaVar = this.v;
        gaaVar.j();
        ((jaa) gaaVar.t).R(j);
    }

    public final void f(long j) {
        sbb sbbVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.w);
        gaa gaaVar = this.v;
        gaaVar.j();
        ((jaa) gaaVar.t).N(j);
        a(sbbVarPerfSession);
        if (sbbVarPerfSession.u) {
            this.t.collectGaugeMetricOnce(sbbVarPerfSession.t);
        }
    }

    public final void g(String str) {
        gaa gaaVar = this.v;
        if (str == null) {
            gaaVar.j();
            ((jaa) gaaVar.t).s();
            return;
        }
        if (str.length() <= 128) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt > 31 && cCharAt <= 127) {
                }
            }
            gaaVar.j();
            ((jaa) gaaVar.t).S(str);
            return;
        }
        z.f("The content type of the response is not a valid content-type:".concat(str));
    }

    public final void h(long j) {
        gaa gaaVar = this.v;
        gaaVar.j();
        ((jaa) gaaVar.t).T(j);
    }

    public final void i(long j) {
        gaa gaaVar = this.v;
        gaaVar.j();
        ((jaa) gaaVar.t).V(j);
        if (SessionManager.getInstance().perfSession().u) {
            this.t.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().t);
        }
    }

    public final void j(String str) {
        br6 br6VarA;
        int iLastIndexOf;
        if (str != null) {
            br6 br6VarA2 = null;
            try {
                ar6 ar6Var = new ar6();
                ar6Var.c(null, str);
                br6VarA = ar6Var.a();
            } catch (IllegalArgumentException unused) {
                br6VarA = null;
            }
            if (br6VarA != null) {
                ar6 ar6VarG = br6VarA.g();
                ar6VarG.b = ual.i(0, 0, 123, "", " \"':;<=>@[]^`{}|/\\?#");
                ar6VarG.c = ual.i(0, 0, 123, "", " \"':;<=>@[]^`{}|/\\?#");
                ar6VarG.g = null;
                ar6VarG.h = null;
                str = ar6VarG.toString();
            }
            if (str.length() > 2000) {
                if (str.charAt(2000) == '/') {
                    str = str.substring(0, 2000);
                } else {
                    try {
                        ar6 ar6Var2 = new ar6();
                        ar6Var2.c(null, str);
                        br6VarA2 = ar6Var2.a();
                    } catch (IllegalArgumentException unused2) {
                    }
                    str = (br6VarA2 != null && br6VarA2.b().lastIndexOf(47) >= 0 && (iLastIndexOf = str.lastIndexOf(47, 1999)) >= 0) ? str.substring(0, iLastIndexOf) : str.substring(0, 2000);
                }
            }
            gaa gaaVar = this.v;
            gaaVar.j();
            ((jaa) gaaVar.t).X(str);
        }
    }
}
