package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface jvk extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(pvk pvkVar);

    void getAppInstanceId(pvk pvkVar);

    void getCachedAppInstanceId(pvk pvkVar);

    void getConditionalUserProperties(String str, String str2, pvk pvkVar);

    void getCurrentScreenClass(pvk pvkVar);

    void getCurrentScreenName(pvk pvkVar);

    void getGmpAppId(pvk pvkVar);

    void getMaxUserProperties(String str, pvk pvkVar);

    void getSessionId(pvk pvkVar);

    void getTestFlag(pvk pvkVar, int i);

    void getUserProperties(String str, String str2, boolean z, pvk pvkVar);

    void initForTests(Map map);

    void initialize(vr6 vr6Var, vwk vwkVar, long j);

    void initializeWithElapsedTime(vr6 vr6Var, vwk vwkVar, long j, long j2);

    void isDataCollectionEnabled(pvk pvkVar);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, pvk pvkVar, long j);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2);

    void logHealthData(int i, String str, vr6 vr6Var, vr6 vr6Var2, vr6 vr6Var3);

    void onActivityCreated(vr6 vr6Var, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(xwk xwkVar, Bundle bundle, long j);

    void onActivityDestroyed(vr6 vr6Var, long j);

    void onActivityDestroyedByScionActivityInfo(xwk xwkVar, long j);

    void onActivityPaused(vr6 vr6Var, long j);

    void onActivityPausedByScionActivityInfo(xwk xwkVar, long j);

    void onActivityResumed(vr6 vr6Var, long j);

    void onActivityResumedByScionActivityInfo(xwk xwkVar, long j);

    void onActivitySaveInstanceState(vr6 vr6Var, pvk pvkVar, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(xwk xwkVar, pvk pvkVar, long j);

    void onActivityStarted(vr6 vr6Var, long j);

    void onActivityStartedByScionActivityInfo(xwk xwkVar, long j);

    void onActivityStopped(vr6 vr6Var, long j);

    void onActivityStoppedByScionActivityInfo(xwk xwkVar, long j);

    void performAction(Bundle bundle, pvk pvkVar, long j);

    void registerOnMeasurementEventListener(ewk ewkVar);

    void resetAnalyticsData(long j);

    void resetAnalyticsDataWithElapsedTime(long j, long j2);

    void retrieveAndUploadBatches(bwk bwkVar);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(vr6 vr6Var, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(xwk xwkVar, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(ewk ewkVar);

    void setInstanceIdProvider(swk swkVar);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, vr6 vr6Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(ewk ewkVar);
}
