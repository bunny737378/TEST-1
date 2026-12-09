package com.google.firebase.perf.session;

import android.content.Context;
import com.google.firebase.perf.session.gauges.GaugeManager;
import defpackage.bae;
import defpackage.bc0;
import defpackage.bd0;
import defpackage.cc0;
import defpackage.dy1;
import defpackage.sbb;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class SessionManager extends cc0 {
    private static final SessionManager instance = new SessionManager();
    private final bc0 appStateMonitor;
    private final Set<WeakReference<bae>> clients;
    private final GaugeManager gaugeManager;
    private sbb perfSession;
    private Future syncInitFuture;

    public SessionManager(GaugeManager gaugeManager, sbb sbbVar, bc0 bc0Var) {
        super(bc0.a());
        this.clients = new HashSet();
        this.gaugeManager = gaugeManager;
        this.perfSession = sbbVar;
        this.appStateMonitor = bc0Var;
        registerForAppState();
    }

    public static SessionManager getInstance() {
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setApplicationContext$0(Context context, sbb sbbVar) {
        this.gaugeManager.initializeGaugeMetadataManager(context);
        if (sbbVar.u) {
            this.gaugeManager.logGaugeMetadata(sbbVar.q, bd0.u);
        }
    }

    private void logGaugeMetadataIfCollectionEnabled(bd0 bd0Var) {
        sbb sbbVar = this.perfSession;
        if (sbbVar.u) {
            this.gaugeManager.logGaugeMetadata(sbbVar.q, bd0Var);
        }
    }

    private void startOrStopCollectingGauges(bd0 bd0Var) {
        sbb sbbVar = this.perfSession;
        boolean z = sbbVar.u;
        GaugeManager gaugeManager = this.gaugeManager;
        if (z) {
            gaugeManager.startCollectingGauges(sbbVar, bd0Var);
        } else {
            gaugeManager.stopCollectingGauges();
        }
    }

    public Future getSyncInitFuture() {
        return this.syncInitFuture;
    }

    public void initializeGaugeCollection() {
        bd0 bd0Var = bd0.u;
        logGaugeMetadataIfCollectionEnabled(bd0Var);
        startOrStopCollectingGauges(bd0Var);
    }

    @Override // defpackage.cc0, defpackage.ac0
    public void onUpdateAppState(bd0 bd0Var) {
        super.onUpdateAppState(bd0Var);
        if (this.appStateMonitor.H) {
            return;
        }
        if (bd0Var == bd0.u) {
            updatePerfSession(sbb.c(UUID.randomUUID().toString()));
        } else if (this.perfSession.d()) {
            updatePerfSession(sbb.c(UUID.randomUUID().toString()));
        } else {
            startOrStopCollectingGauges(bd0Var);
        }
    }

    public final sbb perfSession() {
        return this.perfSession;
    }

    public void registerForSessionUpdates(WeakReference<bae> weakReference) {
        synchronized (this.clients) {
            this.clients.add(weakReference);
        }
    }

    public void setApplicationContext(Context context) {
        this.syncInitFuture = Executors.newSingleThreadExecutor().submit(new dy1(this, context, this.perfSession, (byte) 6));
    }

    public void setPerfSession(sbb sbbVar) {
        this.perfSession = sbbVar;
    }

    public void stopGaugeCollectionIfSessionRunningTooLong() {
        if (this.perfSession.d()) {
            this.gaugeManager.stopCollectingGauges();
        }
    }

    public void unregisterForSessionUpdates(WeakReference<bae> weakReference) {
        synchronized (this.clients) {
            this.clients.remove(weakReference);
        }
    }

    public void updatePerfSession(sbb sbbVar) {
        if (sbbVar.q == this.perfSession.q) {
            return;
        }
        this.perfSession = sbbVar;
        synchronized (this.clients) {
            Iterator<WeakReference<bae>> it = this.clients.iterator();
            while (it.hasNext()) {
                bae baeVar = it.next().get();
                if (baeVar != null) {
                    baeVar.a(sbbVar);
                } else {
                    it.remove();
                }
            }
        }
        logGaugeMetadataIfCollectionEnabled(this.appStateMonitor.F);
        startOrStopCollectingGauges(this.appStateMonitor.F);
    }

    private SessionManager() {
        this(GaugeManager.getInstance(), sbb.c(UUID.randomUUID().toString()), bc0.a());
    }
}
