package defpackage;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class nz3 implements Runnable {
    public final /* synthetic */ byte q;
    public Object t;
    public final Object u;

    public nz3(eal ealVar, v0l v0lVar) {
        this.q = (byte) 14;
        this.t = v0lVar;
        Objects.requireNonNull(ealVar);
        this.u = ealVar;
    }

    private final void a() {
        bdk bdkVar;
        ssb ssbVar = ((lvg) this.u).q.f;
        String str = (String) this.t;
        synchronized (ssbVar.k) {
            vdk vdkVarC = ssbVar.c(str);
            bdkVar = vdkVarC != null ? vdkVarC.a : null;
        }
        if (bdkVar == null || e77.i(f63.j, bdkVar.j)) {
            return;
        }
        synchronized (((lvg) this.u).u) {
            ((lvg) this.u).x.put(ual.F(bdkVar), bdkVar);
            lvg lvgVar = (lvg) this.u;
            ((lvg) this.u).y.put(ual.F(bdkVar), tbk.a(lvgVar.z, bdkVar, lvgVar.t.b, lvgVar));
        }
    }

    private final void b() {
        x1l x1lVar = (x1l) this.u;
        synchronized (x1lVar.u) {
            ((koa) x1lVar.v).e((nfl) this.t);
        }
    }

    private final void c() {
        x1l x1lVar = (x1l) this.u;
        synchronized (x1lVar.u) {
            noa noaVar = (noa) x1lVar.v;
            Exception excG = ((nfl) this.t).g();
            ual.p(excG);
            noaVar.p(excG);
        }
    }

    private final void d() {
        x1l x1lVar = (x1l) this.u;
        synchronized (x1lVar.u) {
            ((zoa) x1lVar.v).d(((nfl) this.t).h());
        }
    }

    private final void e() {
        aal aalVar = (aal) this.u;
        synchronized (aalVar) {
            aalVar.q = false;
            eal ealVar = aalVar.u;
            if (!ealVar.r0()) {
                k2l k2lVar = ((f4l) ealVar.q).x;
                f4l.m(k2lVar);
                k2lVar.E.a("Connected to remote service");
                f1l f1lVar = (f1l) this.t;
                ealVar.P();
                ealVar.v = f1lVar;
                ealVar.n0();
                ealVar.p0();
            }
        }
        eal ealVar2 = ((aal) this.u).u;
        ScheduledExecutorService scheduledExecutorService = ealVar2.y;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            ealVar2.y = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r1 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        ((java.lang.Runnable) r10.t).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        defpackage.h9e.x.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.t), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r10.t = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.u     // Catch: java.lang.Throwable -> L7b
            h9e r2 = (defpackage.h9e) r2     // Catch: java.lang.Throwable -> L7b
            java.util.ArrayDeque r2 = r2.t     // Catch: java.lang.Throwable -> L7b
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L7b
            r3 = 1
            if (r0 != 0) goto L23
            java.lang.Object r0 = r10.u     // Catch: java.lang.Throwable -> L79
            h9e r0 = (defpackage.h9e) r0     // Catch: java.lang.Throwable -> L79
            int r4 = r0.u     // Catch: java.lang.Throwable -> L79
            r5 = 4
            if (r4 != r5) goto L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L43
            goto L3c
        L19:
            long r6 = r0.v     // Catch: java.lang.Throwable -> L79
            r8 = 1
            long r6 = r6 + r8
            r0.v = r6     // Catch: java.lang.Throwable -> L79
            r0.u = r5     // Catch: java.lang.Throwable -> L79
            r0 = r3
        L23:
            java.lang.Object r4 = r10.u     // Catch: java.lang.Throwable -> L79
            h9e r4 = (defpackage.h9e) r4     // Catch: java.lang.Throwable -> L79
            java.util.ArrayDeque r4 = r4.t     // Catch: java.lang.Throwable -> L79
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L79
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L79
            r10.t = r4     // Catch: java.lang.Throwable -> L79
            if (r4 != 0) goto L44
            java.lang.Object r10 = r10.u     // Catch: java.lang.Throwable -> L79
            h9e r10 = (defpackage.h9e) r10     // Catch: java.lang.Throwable -> L79
            r10.u = r3     // Catch: java.lang.Throwable -> L79
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L43
        L3c:
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
        L43:
            return
        L44:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L7b
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.t     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L73
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L73
            r3.run()     // Catch: java.lang.RuntimeException -> L53 java.lang.Throwable -> L73
            goto L70
        L53:
            r3 = move-exception
            java.util.logging.Logger r4 = defpackage.h9e.x     // Catch: java.lang.Throwable -> L73
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L73
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L73
            r6.<init>()     // Catch: java.lang.Throwable -> L73
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L73
            java.lang.Object r7 = r10.t     // Catch: java.lang.Throwable -> L73
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L73
            r6.append(r7)     // Catch: java.lang.Throwable -> L73
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L73
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L73
        L70:
            r10.t = r2     // Catch: java.lang.Throwable -> L7b
            goto L2
        L73:
            r0 = move-exception
            r10.t = r2     // Catch: java.lang.Throwable -> L7b
            throw r0     // Catch: java.lang.Throwable -> L7b
        L77:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            throw r10     // Catch: java.lang.Throwable -> L7b
        L79:
            r10 = move-exception
            goto L77
        L7b:
            r10 = move-exception
            if (r1 == 0) goto L85
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L85:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz3.f():void");
    }

    /* JADX WARN: Type inference failed for: r3v38, types: [n8l] */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v3 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instruction units count: 3032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz3.run():void");
    }

    public final String toString() {
        switch (this.q) {
            case 2:
                Runnable runnable = (Runnable) this.t;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                return "SequentialExecutorWorker{state=" + bvc.E(((h9e) this.u).u) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ nz3(Object obj, Object obj2, boolean z, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    public /* synthetic */ nz3(Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    public nz3(h9e h9eVar) {
        this.q = (byte) 2;
        this.u = h9eVar;
    }
}
