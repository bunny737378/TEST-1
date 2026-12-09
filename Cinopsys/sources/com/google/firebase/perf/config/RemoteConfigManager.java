package com.google.firebase.perf.config;

import android.content.Context;
import android.content.pm.PackageManager;
import defpackage.hgc;
import defpackage.me5;
import defpackage.nfl;
import defpackage.o3d;
import defpackage.oe5;
import defpackage.pv;
import defpackage.q33;
import defpackage.r3d;
import defpackage.rra;
import defpackage.ue5;
import defpackage.ve5;
import defpackage.w54;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigManager {
    private static final long FETCH_NEVER_HAPPENED_TIMESTAMP_MS = 0;
    private static final String FIREPERF_FRC_NAMESPACE_NAME = "fireperf";
    private static final long MIN_CONFIG_FETCH_DELAY_MS = 5000;
    private static final int RANDOM_CONFIG_FETCH_DELAY_MS = 25000;
    private final ConcurrentHashMap<String, ue5> allRcConfigMap;
    private final w54 cache;
    private final Executor executor;
    private oe5 firebaseRemoteConfig;
    private long firebaseRemoteConfigLastFetchTimestampMs;
    private hgc firebaseRemoteConfigProvider;
    private final long rcmInitTimestamp;
    private final long remoteConfigFetchDelayInMs;
    private static final pv logger = pv.d();
    private static final RemoteConfigManager instance = new RemoteConfigManager();
    private static final long TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS = 43200000;

    private RemoteConfigManager() {
        this(w54.b(), new ThreadPoolExecutor(0, 1, FETCH_NEVER_HAPPENED_TIMESTAMP_MS, TimeUnit.SECONDS, new LinkedBlockingQueue()), null, ((long) new Random().nextInt(RANDOM_CONFIG_FETCH_DELAY_MS)) + MIN_CONFIG_FETCH_DELAY_MS);
    }

    public static RemoteConfigManager getInstance() {
        return instance;
    }

    private ue5 getRemoteConfigValue(String str) {
        triggerRemoteConfigFetchIfNecessary();
        if (!isFirebaseRemoteConfigAvailable() || !this.allRcConfigMap.containsKey(str)) {
            return null;
        }
        ue5 ue5Var = this.allRcConfigMap.get(str);
        if (((ve5) ue5Var).b != 2) {
            return null;
        }
        logger.b("Fetched value: '%s' for key: '%s' from Firebase Remote Config.", ((ve5) ue5Var).d(), str);
        return ue5Var;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private boolean hasLastFetchBecomeStale(long j) {
        return j - this.firebaseRemoteConfigLastFetchTimestampMs > TIME_AFTER_WHICH_A_FETCH_IS_CONSIDERED_STALE_MS;
    }

    private boolean hasRemoteConfigFetchDelayElapsed(long j) {
        return j - this.rcmInitTimestamp >= this.remoteConfigFetchDelayInMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0(Boolean bool) {
        syncConfigValues(this.firebaseRemoteConfig.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(Exception exc) {
        logger.g("Call to Remote Config failed: %s. This may cause a degraded experience with Firebase Performance. Please reach out to Firebase Support https://firebase.google.com/support/", exc);
        this.firebaseRemoteConfigLastFetchTimestampMs = FETCH_NEVER_HAPPENED_TIMESTAMP_MS;
    }

    private boolean shouldFetchAndActivateRemoteConfigValues() {
        long currentSystemTimeMillis = getCurrentSystemTimeMillis();
        return hasRemoteConfigFetchDelayElapsed(currentSystemTimeMillis) && hasLastFetchBecomeStale(currentSystemTimeMillis);
    }

    private void triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch() {
        this.firebaseRemoteConfigLastFetchTimestampMs = getCurrentSystemTimeMillis();
        oe5 oe5Var = this.firebaseRemoteConfig;
        nfl nflVarK = oe5Var.b().k(oe5Var.c, new me5(oe5Var));
        nflVarK.d(this.executor, new r3d(this));
        nflVarK.c(this.executor, new r3d(this));
    }

    private void triggerRemoteConfigFetchIfNecessary() {
        if (isFirebaseRemoteConfigAvailable()) {
            if (this.allRcConfigMap.isEmpty()) {
                this.allRcConfigMap.putAll(this.firebaseRemoteConfig.c());
            }
            if (shouldFetchAndActivateRemoteConfigValues()) {
                triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch();
            }
        }
    }

    public rra getBoolean(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config boolean value is null.");
            return new rra();
        }
        ue5 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return new rra(Boolean.valueOf(((ve5) remoteConfigValue).a()));
            } catch (IllegalArgumentException unused) {
                ve5 ve5Var = (ve5) remoteConfigValue;
                if (!ve5Var.d().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", ve5Var.d(), str);
                }
            }
        }
        return new rra();
    }

    public long getCurrentSystemTimeMillis() {
        return System.currentTimeMillis();
    }

    public rra getDouble(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config double value is null.");
            return new rra();
        }
        ue5 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return new rra(Double.valueOf(((ve5) remoteConfigValue).b()));
            } catch (IllegalArgumentException unused) {
                ve5 ve5Var = (ve5) remoteConfigValue;
                if (!ve5Var.d().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", ve5Var.d(), str);
                }
            }
        }
        return new rra();
    }

    public rra getLong(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config long value is null.");
            return new rra();
        }
        ue5 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                return new rra(Long.valueOf(((ve5) remoteConfigValue).c()));
            } catch (IllegalArgumentException unused) {
                ve5 ve5Var = (ve5) remoteConfigValue;
                if (!ve5Var.d().isEmpty()) {
                    logger.b("Could not parse value: '%s' for key: '%s'.", ve5Var.d(), str);
                }
            }
        }
        return new rra();
    }

    public <T> T getRemoteConfigValueOrDefault(String str, T t) {
        ue5 remoteConfigValue = getRemoteConfigValue(str);
        if (remoteConfigValue != null) {
            try {
                if (t instanceof Boolean) {
                    return (T) Boolean.valueOf(((ve5) remoteConfigValue).a());
                }
                if (t instanceof Double) {
                    return (T) Double.valueOf(((ve5) remoteConfigValue).b());
                }
                if ((t instanceof Long) || (t instanceof Integer)) {
                    return (T) Long.valueOf(((ve5) remoteConfigValue).c());
                }
                if (t instanceof String) {
                    return (T) ((ve5) remoteConfigValue).d();
                }
                T t2 = (T) ((ve5) remoteConfigValue).d();
                try {
                    logger.b("No matching type found for the defaultValue: '%s', using String.", t);
                    return t2;
                } catch (IllegalArgumentException unused) {
                    t = t2;
                    ve5 ve5Var = (ve5) remoteConfigValue;
                    if (!ve5Var.d().isEmpty()) {
                        logger.b("Could not parse value: '%s' for key: '%s'.", ve5Var.d(), str);
                    }
                    return t;
                }
            } catch (IllegalArgumentException unused2) {
            }
        }
        return t;
    }

    public rra getString(String str) {
        if (str == null) {
            logger.a("The key to get Remote Config String value is null.");
            return new rra();
        }
        ue5 remoteConfigValue = getRemoteConfigValue(str);
        return remoteConfigValue != null ? new rra(((ve5) remoteConfigValue).d()) : new rra();
    }

    public boolean isFirebaseRemoteConfigAvailable() {
        hgc hgcVar;
        o3d o3dVar;
        if (this.firebaseRemoteConfig == null && (hgcVar = this.firebaseRemoteConfigProvider) != null && (o3dVar = (o3d) hgcVar.get()) != null) {
            this.firebaseRemoteConfig = o3dVar.b(FIREPERF_FRC_NAMESPACE_NAME);
        }
        return this.firebaseRemoteConfig != null;
    }

    public boolean isLastFetchFailed() {
        oe5 oe5Var = this.firebaseRemoteConfig;
        return oe5Var == null || oe5Var.e().a == 1 || this.firebaseRemoteConfig.e().a == 2;
    }

    public void setFirebaseRemoteConfigProvider(hgc hgcVar) {
        this.firebaseRemoteConfigProvider = hgcVar;
    }

    public void syncConfigValues(Map<String, ue5> map) {
        this.allRcConfigMap.putAll(map);
        for (String str : this.allRcConfigMap.keySet()) {
            if (!map.containsKey(str)) {
                this.allRcConfigMap.remove(str);
            }
        }
        q33 q33VarK = q33.K();
        ConcurrentHashMap<String, ue5> concurrentHashMap = this.allRcConfigMap;
        q33VarK.getClass();
        ue5 ue5Var = concurrentHashMap.get("fpr_experiment_app_start_ttid");
        if (ue5Var == null) {
            logger.a("ExperimentTTID remote config flag does not exist.");
            return;
        }
        try {
            this.cache.g("com.google.firebase.perf.ExperimentTTID", ((ve5) ue5Var).a());
        } catch (Exception unused) {
            logger.a("ExperimentTTID remote config flag has invalid value, expected boolean.");
        }
    }

    public RemoteConfigManager(w54 w54Var, Executor executor, oe5 oe5Var, long j) {
        ConcurrentHashMap<String, ue5> concurrentHashMap;
        this.rcmInitTimestamp = getCurrentSystemTimeMillis();
        this.firebaseRemoteConfigLastFetchTimestampMs = FETCH_NEVER_HAPPENED_TIMESTAMP_MS;
        this.cache = w54Var;
        this.executor = executor;
        this.firebaseRemoteConfig = oe5Var;
        if (oe5Var == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        } else {
            concurrentHashMap = new ConcurrentHashMap<>(oe5Var.c());
        }
        this.allRcConfigMap = concurrentHashMap;
        this.remoteConfigFetchDelayInMs = j;
    }
}
