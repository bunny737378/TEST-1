package defpackage;

import android.content.res.AssetFileDescriptor;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q23 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q23(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final Object a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        ax3 ax3Var = (ax3) this.b;
        synchronized (ax3Var) {
            bb6 bb6Var = (bb6) ax3Var.a.get();
            long jCurrentTimeMillis = System.currentTimeMillis();
            vy3 vy3Var = (vy3) ax3Var.c.get();
            p26 p26Var = vy3Var.b;
            synchronized (((HashSet) p26Var.t)) {
                try {
                    setUnmodifiableSet = Collections.unmodifiableSet((HashSet) p26Var.t);
                } catch (Throwable th) {
                    throw th;
                }
            }
            boolean zIsEmpty = setUnmodifiableSet.isEmpty();
            String string = vy3Var.a;
            if (zIsEmpty) {
                synchronized (bb6Var) {
                    String strB = bb6.b(jCurrentTimeMillis);
                    qpb qpbVar = new qpb(string);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(' ');
                synchronized (((HashSet) p26Var.t)) {
                    setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) p26Var.t);
                }
                sb.append(vy3.a(setUnmodifiableSet2));
                string = sb.toString();
                synchronized (bb6Var) {
                    String strB2 = bb6.b(jCurrentTimeMillis);
                    qpb qpbVar2 = new qpb(string);
                }
            }
            throw th;
        }
        return null;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Throwable th;
        FileInputStream fileInputStreamOpenFileInput;
        u23 u23VarA = null;
        boolean z = false;
        int i = 0;
        z = false;
        byte b = 1;
        switch (this.a) {
            case 0:
                h33 h33Var = (h33) this.b;
                synchronized (h33Var) {
                    try {
                        try {
                            fileInputStreamOpenFileInput = h33Var.a.openFileInput(h33Var.b);
                            try {
                                int iAvailable = fileInputStreamOpenFileInput.available();
                                byte[] bArr = new byte[iAvailable];
                                fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                                u23VarA = u23.a(new JSONObject(new String(bArr, "UTF-8")));
                                fileInputStreamOpenFileInput.close();
                            } catch (FileNotFoundException | JSONException unused) {
                                if (fileInputStreamOpenFileInput != null) {
                                    fileInputStreamOpenFileInput.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileInputStreamOpenFileInput != null) {
                                    fileInputStreamOpenFileInput.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    } catch (FileNotFoundException | JSONException unused2) {
                        fileInputStreamOpenFileInput = null;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStreamOpenFileInput = null;
                    }
                }
                return u23VarA;
            case 1:
                ne3 ne3Var = ((qe3) this.b).g;
                ne3Var.getClass();
                ai2.q();
                pe8 pe8Var = ne3Var.c;
                lb5 lb5Var = (lb5) pe8Var.q;
                String str = (String) pe8Var.t;
                if (!lb5Var.c(str).exists()) {
                    String strE = ne3Var.e();
                    if (strE != null && ne3Var.j.c(strE)) {
                    }
                    return Boolean.valueOf(z);
                }
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                }
                ((lb5) pe8Var.q).c(str).delete();
                z = true;
                return Boolean.valueOf(z);
            case 2:
                return a();
            case 3:
                WorkDatabase workDatabase = ((vs6) this.b).a;
                Long lA = workDatabase.s().a("next_job_scheduler_id");
                int iLongValue = lA != null ? (int) lA.longValue() : 0;
                int i2 = iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1;
                npb npbVarS = workDatabase.s();
                bki.P(npbVarS.a, false, true, new i2b(npbVarS, new mpb(Long.valueOf(i2), "next_job_scheduler_id"), b));
                if (iLongValue < 0 || iLongValue > Integer.MAX_VALUE) {
                    npb npbVarS2 = workDatabase.s();
                    bki.P(npbVarS2.a, false, true, new i2b(npbVarS2, new mpb(1L, "next_job_scheduler_id"), b));
                } else {
                    i = iLongValue;
                }
                return Integer.valueOf(i);
            case 4:
                return ((o3d) this.b).b("firebase");
            default:
                return (AssetFileDescriptor) this.b;
        }
    }
}
