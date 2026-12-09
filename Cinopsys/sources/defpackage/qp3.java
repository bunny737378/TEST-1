package defpackage;

import android.app.ApplicationExitInfo;
import android.util.Log;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qp3 implements fgi, vw2, ml4, noa, kfg {
    public final /* synthetic */ byte q;

    public /* synthetic */ qp3(zy4 zy4Var) {
        this.q = (byte) 8;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void c() {
        throw new wv2();
    }

    public static void d(int i) {
        throw new yoi(bjb.C(i, "An unknown field for index "));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(int i, int i2, String str) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void i(String str, Object obj) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void j() {
        throw new wv2();
    }

    public static /* synthetic */ void k(String str, Object obj) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    @Override // defpackage.fgi
    public final Object apply(Object obj) {
        switch (this.q) {
            case 0:
                rp3.b.getClass();
                return yf3.a.s((vf3) obj).getBytes(Charset.forName("UTF-8"));
            case 8:
                String strS = nae.b.s((mae) obj);
                strS.getClass();
                Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
                byte[] bytes = strS.getBytes(g52.a);
                bytes.getClass();
                return bytes;
            default:
                nbb nbbVar = (nbb) obj;
                try {
                    int iG = nbbVar.g(null);
                    byte[] bArr = new byte[iG];
                    ij2 ij2Var = new ij2(bArr, iG, (byte) 0);
                    nbbVar.h(ij2Var);
                    int i = iG - ij2Var.c;
                    if (i > 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    if (i >= 0) {
                        return bArr;
                    }
                    throw new IllegalStateException("Wrote more data than expected.");
                } catch (IOException e) {
                    throw new RuntimeException("Serializing " + nbb.class.getName() + " to a byte array threw an IOException (should never happen).", e);
                }
        }
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        switch (this.q) {
            case 2:
                Set setB = v70Var.b(plc.a(sq0.class));
                p26 p26Var = p26.u;
                if (p26Var == null) {
                    synchronized (p26.class) {
                        p26Var = p26.u;
                        if (p26Var == null) {
                            p26Var = new p26((byte) 0);
                            p26.u = p26Var;
                        }
                        break;
                    }
                }
                return new vy3(setB, p26Var);
            case 9:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 10:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 11:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            case 12:
                ak7 ak7Var = ExecutorsRegistrar.a;
                return yni.q;
            case 19:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(v70Var);
            case 20:
                return FirebasePerfRegistrar.providesFirebasePerformance(v70Var);
            case 24:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(v70Var);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(v70Var);
        }
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        switch (this.q) {
            case 21:
                break;
            default:
                break;
        }
        return leg.l0(null);
    }

    @Override // defpackage.noa
    public final void p(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    public /* synthetic */ qp3(byte b) {
        this.q = b;
    }

    @Override // defpackage.ml4
    public final float b(float f) {
        return f;
    }
}
