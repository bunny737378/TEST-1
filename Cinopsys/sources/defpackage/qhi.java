package defpackage;

import android.content.Context;
import java.text.DecimalFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class qhi implements ac0 {
    public static final pv J = pv.d();
    public static final qhi K = new qhi();
    public Context B;
    public f33 C;
    public rqc D;
    public bc0 E;
    public xc0 F;
    public String G;
    public String H;
    public final ConcurrentHashMap q;
    public nd5 v;
    public je5 w;
    public wd5 x;
    public hgc y;
    public zf5 z;
    public final ConcurrentLinkedQueue t = new ConcurrentLinkedQueue();
    public final AtomicBoolean u = new AtomicBoolean(false);
    public boolean I = false;
    public final ThreadPoolExecutor A = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public qhi() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.q = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    public static String a(obb obbVar) {
        if (obbVar.b()) {
            arh arhVarC = obbVar.c();
            long jA = arhVarC.A();
            Locale locale = Locale.ENGLISH;
            return bjb.q("trace metric: ", arhVarC.B(), " (duration: ", new DecimalFormat("#.####").format(jA / 1000.0d), "ms)");
        }
        if (obbVar.d()) {
            jaa jaaVarE = obbVar.e();
            long jB = jaaVarE.K() ? jaaVarE.B() : 0L;
            String strValueOf = jaaVarE.G() ? String.valueOf(jaaVarE.w()) : "UNKNOWN";
            Locale locale2 = Locale.ENGLISH;
            return tb2.q(tb2.t("network request trace: ", jaaVarE.D(), " (responseCode: ", strValueOf, ", responseTime: "), new DecimalFormat("#.####").format(jB / 1000.0d), "ms)");
        }
        if (!obbVar.a()) {
            return "log";
        }
        ev5 ev5VarF = obbVar.f();
        Locale locale3 = Locale.ENGLISH;
        boolean zY = ev5VarF.y();
        int iV = ev5VarF.v();
        int iU = ev5VarF.u();
        StringBuilder sb = new StringBuilder("gauges (hasMetadata: ");
        sb.append(zY);
        sb.append(", cpuGaugeCount: ");
        sb.append(iV);
        sb.append(", memoryGaugeCount: ");
        return bjb.r(sb, iU, ")");
    }

    public final void b(nbb nbbVar) {
        if (nbbVar.b()) {
            this.E.b("_fstec");
        } else if (nbbVar.d()) {
            this.E.b("_fsntc");
        }
    }

    public final void c(arh arhVar, bd0 bd0Var) {
        this.A.execute(new dy1(this, arhVar, bd0Var, (byte) 7));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:120:0x0322  */
    /* JADX WARN: Code duplicated, block: B:125:0x035c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0366  */
    /* JADX WARN: Code duplicated, block: B:130:0x0381  */
    /* JADX WARN: Code duplicated, block: B:135:0x0397  */
    /* JADX WARN: Code duplicated, block: B:137:0x039d  */
    /* JADX WARN: Code duplicated, block: B:141:0x03a9 A[Catch: all -> 0x0443, TRY_LEAVE, TryCatch #2 {, blocks: (B:139:0x03a5, B:141:0x03a9), top: B:205:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:148:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:150:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:153:0x0410  */
    /* JADX WARN: Code duplicated, block: B:155:0x0418  */
    /* JADX WARN: Code duplicated, block: B:158:0x041f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0450  */
    /* JADX WARN: Code duplicated, block: B:173:0x047a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0488  */
    /* JADX WARN: Code duplicated, block: B:180:0x0490  */
    /* JADX WARN: Code duplicated, block: B:182:0x0496  */
    /* JADX WARN: Code duplicated, block: B:184:0x049f  */
    /* JADX WARN: Code duplicated, block: B:185:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:187:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:189:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:190:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:192:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:195:0x0509  */
    /* JADX WARN: Code duplicated, block: B:197:0x0513  */
    /* JADX WARN: Code duplicated, block: B:198:0x052c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0535  */
    /* JADX WARN: Code duplicated, block: B:202:0x0547  */
    /* JADX WARN: Code duplicated, block: B:205:0x03a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x042b, code lost:
    
        if (defpackage.rqc.a(r14.e().x()) == false) goto L160;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(defpackage.mbb r14, defpackage.bd0 r15) {
        /*
            Method dump skipped, instruction units count: 1364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qhi.d(mbb, bd0):void");
    }

    @Override // defpackage.ac0
    public final void onUpdateAppState(bd0 bd0Var) {
        this.I = bd0Var == bd0.u;
        if (this.u.get()) {
            this.A.execute(new cf(this, (byte) 11));
        }
    }
}
