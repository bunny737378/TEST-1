package defpackage;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class je3 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ je3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        le3 le3Var;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ne3 ne3Var = (ne3) obj2;
                ncd ncdVar = (ncd) obj;
                String str = ne3Var.h.a;
                String str2 = ncdVar.a;
                String str3 = ncdVar.d;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "About to trigger an upload!", null);
                }
                if (ncdVar.a()) {
                    fpd fpdVar = ne3Var.t;
                    String str4 = ncdVar.c;
                    le3 le3Var2 = new le3(ne3Var, str3, (byte) 0);
                    if (fpdVar.d.isCancelled() || fpdVar.d.isDone()) {
                        File fileA = fpdVar.a(str3);
                        if (fileA.exists()) {
                            try {
                                z8a z8aVar = fpdVar.c;
                                xa5 xa5Var = new xa5(fileA);
                                le3Var2.d = xa5Var;
                                try {
                                    le3Var = le3Var2;
                                    try {
                                        fcd fcdVar = new fcd(str4, "PUT", null, xa5Var, null, (ztk) z8aVar.t, true);
                                        fcdVar.b(le3Var, 1048576, 500);
                                        Log.i("FirebaseCrashlytics", "Resuming a heap dump upload with handle: " + str4, null);
                                        fpdVar.d = fcdVar.a();
                                    } catch (Exception e) {
                                        e = e;
                                        Log.e("FirebaseCrashlytics", "Couldn't upload", e);
                                        le3Var.e0();
                                        le3Var.f0();
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    le3Var = le3Var2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                le3Var = le3Var2;
                            }
                        } else {
                            Log.w("FirebaseCrashlytics", "Heapdump no longer exists, skipping resuming upload; " + str3, null);
                            le3Var2.f0();
                        }
                    }
                    break;
                }
                if (ncdVar.b()) {
                    fpd fpdVar2 = ne3Var.t;
                    int i = ncdVar.b;
                    le3 le3Var3 = new le3(ne3Var, str3, (byte) 1);
                    if (fpdVar2.d.isCancelled() || fpdVar2.d.isDone()) {
                        File fileA2 = fpdVar2.a(str3);
                        if (!fileA2.exists()) {
                            Log.w("FirebaseCrashlytics", "Heapdump does not exist, skipping upload; " + str3, null);
                            le3Var3.f0();
                            return;
                        }
                        try {
                            String strB = fpd.b(i, fpdVar2.a, str, str2);
                            String str5 = str2 + "." + (fileA2.getName().endsWith(".zip") ? "perfetto.zip" : "perfetto");
                            hz3 hz3Var = new hz3((byte) 1);
                            hz3Var.c("Content-Type", "application/octet-stream");
                            hz3Var.c("X-Goog-Upload-File-Name", str5);
                            z8a z8aVar2 = fpdVar2.c;
                            xa5 xa5Var2 = new xa5(fileA2);
                            le3Var3.d = xa5Var2;
                            ztk ztkVar = (ztk) z8aVar2.t;
                            if (!dbg.P("POST", "put") && !dbg.P("POST", "post")) {
                                throw new IllegalArgumentException();
                            }
                            tfi fcdVar2 = (xa5Var2.getSize() == -1 || xa5Var2.getSize() >= 0) ? new fcd(strB, "POST", hz3Var, xa5Var2, "", ztkVar, false) : new r2a(strB, hz3Var, xa5Var2, ztkVar);
                            fcdVar2.b(le3Var3, 1048576, 1000);
                            Log.i("FirebaseCrashlytics", "Triggering a heap dump upload for: " + fileA2.getName() + ", uploaded as: " + str5 + " to " + strB, null);
                            fpdVar2.d = fcdVar2.a();
                            return;
                        } catch (Exception e4) {
                            Log.e("FirebaseCrashlytics", "Couldn't upload", e4);
                            le3Var3.e0();
                            le3Var3.f0();
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                ((ArrayList) obj2).remove((ncd) obj);
                return;
        }
    }
}
