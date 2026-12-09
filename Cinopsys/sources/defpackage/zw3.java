package defpackage;

import android.util.Base64OutputStream;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zw3 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final Object a() {
        vfi vfiVar;
        fcd fcdVar = (fcd) this.b;
        try {
            vfiVar = new vfi(fcdVar.e == null ? fcdVar.i(false) : fcdVar.g(true));
        } catch (ufi e) {
            vfiVar = new vfi(e);
        } catch (Throwable th) {
            vfiVar = new vfi(new ufi(6, null, th));
        }
        synchronized (fcdVar) {
            epd epdVar = fcdVar.k;
            if (epdVar != null) {
                iv ivVar = vfiVar.b;
                if (ivVar != null) {
                    epdVar.w(ivVar);
                } else {
                    epdVar.v(vfiVar.a);
                }
            }
        }
        return vfiVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        vfi vfiVar;
        ja3 ja3Var = null;
        switch (this.a) {
            case 0:
                ax3 ax3Var = (ax3) this.b;
                synchronized (ax3Var) {
                    bb6 bb6Var = (bb6) ax3Var.a.get();
                    ArrayList arrayListA = bb6Var.a();
                    synchronized (bb6Var) {
                        try {
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < arrayListA.size(); i++) {
                        nq0 nq0Var = (nq0) arrayListA.get(i);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("agent", nq0Var.a);
                        jSONObject.put("dates", new JSONArray((Collection) nq0Var.b));
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("heartbeats", jSONArray);
                    jSONObject2.put("version", "2");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                    try {
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                        try {
                            gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                            gZIPOutputStream.close();
                            base64OutputStream.close();
                            string = byteArrayOutputStream.toString("UTF-8");
                        } catch (Throwable th2) {
                            try {
                                gZIPOutputStream.close();
                                break;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            base64OutputStream.close();
                            break;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                return string;
            case 1:
                cr6 cr6Var = (cr6) this.b;
                try {
                    iv ivVarF = cr6Var.f();
                    synchronized (cr6Var) {
                        c2i c2iVar = cr6Var.g;
                        if (c2iVar != null) {
                            c2iVar.w(ivVarF);
                        }
                        break;
                    }
                    return new vfi(ivVarF);
                } catch (ufi e) {
                    synchronized (cr6Var) {
                        c2i c2iVar2 = cr6Var.g;
                        if (c2iVar2 != null) {
                            c2iVar2.v(e);
                        }
                        return new vfi(e);
                    }
                }
            case 2:
                r2a r2aVar = (r2a) this.b;
                try {
                    vfiVar = new vfi(r2aVar.d());
                    break;
                } catch (ufi e2) {
                    vfiVar = new vfi(e2);
                } catch (Throwable th6) {
                    vfiVar = new vfi(new ufi(6, null, th6));
                }
                synchronized (r2aVar) {
                    le3 le3Var = r2aVar.e;
                    if (le3Var != null) {
                        iv ivVar = vfiVar.b;
                        if ((ivVar != null ? 1 : 0) != 0) {
                            le3Var.w(ivVar);
                        } else {
                            le3Var.v(vfiVar.a);
                        }
                    }
                    break;
                }
                return vfiVar;
            case 3:
                return a();
            default:
                z23 z23Var = (z23) ((oj8) this.b).u;
                mu5 mu5Var = (mu5) z23Var.e;
                sge sgeVar = (sge) z23Var.b;
                String str = mu5Var.b;
                ai2.r();
                try {
                    HashMap mapB = mu5.b(sgeVar);
                    w1 w1Var = new w1(str, mapB);
                    w1Var.g0("User-Agent", "Crashlytics Android SDK/21.1.0");
                    w1Var.g0("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    mu5.a(w1Var, sgeVar);
                    String strConcat = "Requesting settings from ".concat(str);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", strConcat, null);
                    }
                    String str2 = "Settings query params were: " + mapB;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str2, null);
                    }
                    return mu5Var.c(w1Var.L());
                } catch (IOException e3) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e3);
                    return null;
                }
        }
    }
}
