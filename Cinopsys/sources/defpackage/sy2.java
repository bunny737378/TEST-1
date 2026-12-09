package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sy2 implements hgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sy2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.hgc
    public final Object get() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.a;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ty2 ty2Var = (ty2) obj2;
                dw2 dw2Var = (dw2) obj;
                vw2 vw2Var = dw2Var.f;
                v70 v70Var = new v70();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<b14> set = dw2Var.c;
                Set set2 = dw2Var.g;
                for (b14 b14Var : set) {
                    byte b2 = b14Var.c;
                    byte b3 = b14Var.b;
                    boolean z2 = b2 == 0 ? z : false;
                    plc plcVar = b14Var.a;
                    if (z2) {
                        if (b3 == 2) {
                            hashSet4.add(plcVar);
                        } else {
                            hashSet.add(plcVar);
                        }
                    } else if (b2 == 2) {
                        hashSet3.add(plcVar);
                    } else if (b3 == 2) {
                        hashSet5.add(plcVar);
                    } else {
                        hashSet2.add(plcVar);
                    }
                    z = true;
                }
                if (!set2.isEmpty()) {
                    hashSet.add(plc.a(zgc.class));
                }
                v70Var.q = Collections.unmodifiableSet(hashSet);
                v70Var.t = Collections.unmodifiableSet(hashSet2);
                v70Var.u = Collections.unmodifiableSet(hashSet3);
                v70Var.v = Collections.unmodifiableSet(hashSet4);
                v70Var.w = Collections.unmodifiableSet(hashSet5);
                v70Var.x = ty2Var;
                return vw2Var.g(v70Var);
            case 1:
                return new bb6((Context) obj2, (String) obj);
            default:
                nd5 nd5Var = (nd5) obj2;
                String strD = nd5Var.d();
                qn3 qn3Var = new qn3();
                Context contextCreateDeviceProtectedStorageContext = ((Context) obj).createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:".concat(strD), 0);
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    z = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = contextCreateDeviceProtectedStorageContext.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextCreateDeviceProtectedStorageContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                            z = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                qn3Var.a = z;
                return qn3Var;
        }
    }
}
