package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import defpackage.axk;
import defpackage.cxk;
import defpackage.jwk;
import defpackage.leg;
import defpackage.ual;
import defpackage.uyk;
import defpackage.v8l;
import defpackage.vd5;
import defpackage.xwk;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics b;
    public final uyk a;

    public FirebaseAnalytics(uyk uykVar) {
        ual.p(uykVar);
        this.a = uykVar;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (b == null) {
            synchronized (FirebaseAnalytics.class) {
                if (b == null) {
                    b = new FirebaseAnalytics(uyk.e(context, null));
                }
            }
        }
        return b;
    }

    public static v8l getScionFrontendApiImplementation(Context context, Bundle bundle) {
        uyk uykVarE = uyk.e(context, bundle);
        if (uykVarE == null) {
            return null;
        }
        return new jwk(uykVarE);
    }

    public final void a(String str, String str2) {
        uyk uykVar = this.a;
        uykVar.getClass();
        uykVar.c(new axk(uykVar, str, str2));
    }

    public String getFirebaseInstanceId() {
        try {
            return (String) leg.P(vd5.d().c(), 30000L);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        xwk xwkVarD = xwk.d(activity);
        uyk uykVar = this.a;
        uykVar.getClass();
        uykVar.c(new cxk(uykVar, xwkVarD, str, str2));
    }
}
