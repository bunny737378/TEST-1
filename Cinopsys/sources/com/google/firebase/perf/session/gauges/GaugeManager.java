package com.google.firebase.perf.session.gauges;

import android.content.Context;
import com.google.firebase.perf.config.RemoteConfigManager;
import defpackage.a43;
import defpackage.ak7;
import defpackage.av5;
import defpackage.b43;
import defpackage.bd0;
import defpackage.bv5;
import defpackage.bvc;
import defpackage.ce3;
import defpackage.cv5;
import defpackage.d43;
import defpackage.dv5;
import defpackage.dy1;
import defpackage.e43;
import defpackage.e9e;
import defpackage.ee3;
import defpackage.ev5;
import defpackage.ey;
import defpackage.f33;
import defpackage.mj9;
import defpackage.pv;
import defpackage.qbh;
import defpackage.qhi;
import defpackage.rra;
import defpackage.rv;
import defpackage.ry2;
import defpackage.sbb;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private bd0 applicationProcessState;
    private final f33 configResolver;
    private final ak7 cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final ak7 gaugeManagerExecutor;
    private cv5 gaugeMetadataManager;
    private final ak7 memoryGaugeCollector;
    private String sessionId;
    private final qhi transportManager;
    private static final pv logger = pv.d();
    private static final GaugeManager instance = new GaugeManager();

    private GaugeManager() {
        this(new ak7(new ry2((byte) 5)), qhi.K, f33.e(), null, new ak7(new ry2((byte) 6)), new ak7(new ry2((byte) 7)));
    }

    private long getCpuGaugeCollectionFrequencyMs(bd0 bd0Var) {
        long jLongValue;
        int iOrdinal = bd0Var.ordinal();
        if (iOrdinal == 1) {
            f33 f33Var = this.configResolver;
            RemoteConfigManager remoteConfigManager = f33Var.a;
            b43 b43VarK = b43.K();
            rra rraVarI = f33Var.i(b43VarK);
            if (rraVarI.b() && f33.m(((Long) rraVarI.a()).longValue())) {
                jLongValue = ((Long) rraVarI.a()).longValue();
            } else {
                rra rraVar = remoteConfigManager.getLong("fpr_session_gauge_cpu_capture_frequency_fg_ms");
                if (rraVar.b() && f33.m(((Long) rraVar.a()).longValue())) {
                    f33Var.c.e("com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs", ((Long) rraVar.a()).longValue());
                    jLongValue = ((Long) rraVar.a()).longValue();
                } else {
                    rra rraVarC = f33Var.c(b43VarK);
                    if (rraVarC.b() && f33.m(((Long) rraVarC.a()).longValue())) {
                        jLongValue = ((Long) rraVarC.a()).longValue();
                    } else {
                        jLongValue = remoteConfigManager.isLastFetchFailed() ? 300L : 100L;
                    }
                }
            }
        } else if (iOrdinal != 2) {
            jLongValue = -1;
        } else {
            f33 f33Var2 = this.configResolver;
            f33Var2.getClass();
            a43 a43VarK = a43.K();
            rra rraVarI2 = f33Var2.i(a43VarK);
            if (rraVarI2.b() && f33.m(((Long) rraVarI2.a()).longValue())) {
                jLongValue = ((Long) rraVarI2.a()).longValue();
            } else {
                rra rraVar2 = f33Var2.a.getLong("fpr_session_gauge_cpu_capture_frequency_bg_ms");
                if (rraVar2.b() && f33.m(((Long) rraVar2.a()).longValue())) {
                    f33Var2.c.e("com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs", ((Long) rraVar2.a()).longValue());
                    jLongValue = ((Long) rraVar2.a()).longValue();
                } else {
                    rra rraVarC2 = f33Var2.c(a43VarK);
                    jLongValue = (rraVarC2.b() && f33.m(((Long) rraVarC2.a()).longValue())) ? ((Long) rraVarC2.a()).longValue() : 0L;
                }
            }
        }
        return ce3.b(jLongValue) ? INVALID_GAUGE_COLLECTION_FREQUENCY : jLongValue;
    }

    private bv5 getGaugeMetadata() {
        av5 av5VarT = bv5.t();
        av5VarT.l(e9e.E(bvc.a(5, this.gaugeMetadataManager.c.totalMem)));
        av5VarT.m(e9e.E(bvc.a(5, this.gaugeMetadataManager.a.maxMemory())));
        av5VarT.n(e9e.E(bvc.a(3, this.gaugeMetadataManager.b.getMemoryClass())));
        return (bv5) av5VarT.h();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(bd0 bd0Var) {
        long jLongValue;
        int iOrdinal = bd0Var.ordinal();
        if (iOrdinal == 1) {
            f33 f33Var = this.configResolver;
            RemoteConfigManager remoteConfigManager = f33Var.a;
            e43 e43VarK = e43.K();
            rra rraVarI = f33Var.i(e43VarK);
            if (rraVarI.b() && f33.m(((Long) rraVarI.a()).longValue())) {
                jLongValue = ((Long) rraVarI.a()).longValue();
            } else {
                rra rraVar = remoteConfigManager.getLong("fpr_session_gauge_memory_capture_frequency_fg_ms");
                if (rraVar.b() && f33.m(((Long) rraVar.a()).longValue())) {
                    f33Var.c.e("com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs", ((Long) rraVar.a()).longValue());
                    jLongValue = ((Long) rraVar.a()).longValue();
                } else {
                    rra rraVarC = f33Var.c(e43VarK);
                    if (rraVarC.b() && f33.m(((Long) rraVarC.a()).longValue())) {
                        jLongValue = ((Long) rraVarC.a()).longValue();
                    } else {
                        jLongValue = remoteConfigManager.isLastFetchFailed() ? 300L : 100L;
                    }
                }
            }
        } else if (iOrdinal != 2) {
            jLongValue = -1;
        } else {
            f33 f33Var2 = this.configResolver;
            f33Var2.getClass();
            d43 d43VarK = d43.K();
            rra rraVarI2 = f33Var2.i(d43VarK);
            if (rraVarI2.b() && f33.m(((Long) rraVarI2.a()).longValue())) {
                jLongValue = ((Long) rraVarI2.a()).longValue();
            } else {
                rra rraVar2 = f33Var2.a.getLong("fpr_session_gauge_memory_capture_frequency_bg_ms");
                if (rraVar2.b() && f33.m(((Long) rraVar2.a()).longValue())) {
                    f33Var2.c.e("com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs", ((Long) rraVar2.a()).longValue());
                    jLongValue = ((Long) rraVar2.a()).longValue();
                } else {
                    rra rraVarC2 = f33Var2.c(d43VarK);
                    jLongValue = (rraVarC2.b() && f33.m(((Long) rraVarC2.a()).longValue())) ? ((Long) rraVarC2.a()).longValue() : 0L;
                }
            }
        }
        return mj9.b(jLongValue) ? INVALID_GAUGE_COLLECTION_FREQUENCY : jLongValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ce3 lambda$new$0() {
        return new ce3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mj9 lambda$new$1() {
        return new mj9();
    }

    private boolean startCollectingCpuMetrics(long j, qbh qbhVar) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        ((ce3) this.cpuGaugeCollector.get()).d(j, qbhVar);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j, qbh qbhVar) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        ((mj9) this.memoryGaugeCollector.get()).d(j, qbhVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncFlush, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$stopCollectingGauges$3(String str, bd0 bd0Var) {
        dv5 dv5VarA = ev5.A();
        while (!((ce3) this.cpuGaugeCollector.get()).a.isEmpty()) {
            dv5VarA.m((ee3) ((ce3) this.cpuGaugeCollector.get()).a.poll());
        }
        while (!((mj9) this.memoryGaugeCollector.get()).b.isEmpty()) {
            dv5VarA.l((rv) ((mj9) this.memoryGaugeCollector.get()).b.poll());
        }
        dv5VarA.o(str);
        qhi qhiVar = this.transportManager;
        qhiVar.A.execute(new ey(qhiVar, (ev5) dv5VarA.h(), bd0Var, (byte) 6));
    }

    public void collectGaugeMetricOnce(qbh qbhVar) {
        collectGaugeMetricOnce((ce3) this.cpuGaugeCollector.get(), (mj9) this.memoryGaugeCollector.get(), qbhVar);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new cv5(context);
    }

    public boolean logGaugeMetadata(String str, bd0 bd0Var) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        dv5 dv5VarA = ev5.A();
        dv5VarA.o(str);
        dv5VarA.n(getGaugeMetadata());
        ev5 ev5Var = (ev5) dv5VarA.h();
        qhi qhiVar = this.transportManager;
        qhiVar.A.execute(new ey(qhiVar, ev5Var, bd0Var, (byte) 6));
        return true;
    }

    public void startCollectingGauges(sbb sbbVar, bd0 bd0Var) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(bd0Var, sbbVar.t);
        if (jStartCollectingGauges == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.f("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        String str = sbbVar.q;
        this.sessionId = str;
        this.applicationProcessState = bd0Var;
        try {
            long j = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).scheduleAtFixedRate(new ey(this, str, bd0Var, (byte) 2), j, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            logger.f("Unable to start collecting Gauges: " + e.getMessage());
        }
    }

    public void stopCollectingGauges() {
        String str = this.sessionId;
        if (str == null) {
            return;
        }
        bd0 bd0Var = this.applicationProcessState;
        ((ce3) this.cpuGaugeCollector.get()).e();
        ((mj9) this.memoryGaugeCollector.get()).e();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).schedule(new dy1(this, str, bd0Var, (byte) 3), 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = bd0.t;
    }

    private static void collectGaugeMetricOnce(ce3 ce3Var, mj9 mj9Var, qbh qbhVar) {
        ce3Var.a(qbhVar);
        mj9Var.a(qbhVar);
    }

    public GaugeManager(ak7 ak7Var, qhi qhiVar, f33 f33Var, cv5 cv5Var, ak7 ak7Var2, ak7 ak7Var3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = bd0.t;
        this.gaugeManagerExecutor = ak7Var;
        this.transportManager = qhiVar;
        this.configResolver = f33Var;
        this.gaugeMetadataManager = cv5Var;
        this.cpuGaugeCollector = ak7Var2;
        this.memoryGaugeCollector = ak7Var3;
    }

    private long startCollectingGauges(bd0 bd0Var, qbh qbhVar) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(bd0Var);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, qbhVar)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(bd0Var);
        if (startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, qbhVar)) {
            return cpuGaugeCollectionFrequencyMs == INVALID_GAUGE_COLLECTION_FREQUENCY ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs);
        }
        return cpuGaugeCollectionFrequencyMs;
    }
}
