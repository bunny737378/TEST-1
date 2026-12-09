package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j64 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ v70 t;

    public /* synthetic */ j64(v70 v70Var, byte b) {
        this.q = b;
        this.t = v70Var;
    }

    @Override // defpackage.et5
    public final Object b() throws Throwable {
        boolean z;
        byte b = this.q;
        byte b2 = 0;
        v70 v70Var = this.t;
        switch (b) {
            case 0:
                if (((m64) v70Var.u).f.get() == l64.ENABLED) {
                    AtomicBoolean atomicBoolean = (AtomicBoolean) v70Var.x;
                    try {
                        if (atomicBoolean.getAndSet(true)) {
                            se8 se8Var = se8.VERBOSE;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.v("[Purchases] - " + se8Var.name(), "Already syncing diagnostics file.");
                            }
                        } else {
                            List listR = v70Var.r();
                            int size = listR.size();
                            if (size == 0) {
                                se8 se8Var2 = se8.VERBOSE;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.v("[Purchases] - " + se8Var2.name(), "No diagnostics to sync.");
                                }
                                atomicBoolean.set(false);
                            } else {
                                ((vv0) v70Var.v).c(listR, new ra((Object) v70Var, size, (byte) 3), new f6(v70Var, (byte) 23));
                            }
                        }
                    } catch (Exception e) {
                        se8 se8Var3 = se8.VERBOSE;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.v(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), "Error syncing diagnostics file: " + e);
                        }
                        try {
                            ((pe8) v70Var.q).G();
                        } catch (IOException e2) {
                            se8 se8Var4 = se8.VERBOSE;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.v(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), "Error deleting diagnostics file: " + e2);
                            }
                        }
                        atomicBoolean.set(false);
                        break;
                    }
                } else {
                    se8 se8Var5 = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.v("[Purchases] - " + se8Var5.name(), "Diagnostics collection is not enabled. Skipping diagnostics sync.");
                    }
                }
                return woi.a;
            default:
                f64 f64Var = (f64) v70Var.t;
                synchronized (f64Var) {
                    z = ((double) f64Var.x.e("RevenueCat/diagnostics/diagnostic_entries.jsonl").length()) / 1024.0d > 200.0d;
                }
                if (z) {
                    se8 se8Var6 = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        Log.v("[Purchases] - " + se8Var6.name(), "Diagnostics file is big enough to sync. Syncing it.");
                    }
                    ((sc4) v70Var.w).a(new qs(new j64(v70Var, b2), (byte) 2), lz3.NONE);
                }
                return woi.a;
        }
    }
}
