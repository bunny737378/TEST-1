package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class se3 {
    public static final bg2 c = new bg2((byte) 4);
    public final wra a;
    public final AtomicReference b = new AtomicReference(null);

    public se3(wra wraVar) {
        this.a = wraVar;
        wraVar.a(new bh(this, (byte) 2));
    }

    public final bg2 a(String str) {
        se3 se3Var = (se3) this.b.get();
        return se3Var == null ? c : se3Var.a(str);
    }

    public final boolean b() {
        se3 se3Var = (se3) this.b.get();
        return se3Var != null && se3Var.b();
    }

    public final boolean c(String str) {
        se3 se3Var = (se3) this.b.get();
        return se3Var != null && se3Var.c(str);
    }

    public final void d(String str, long j, ir0 ir0Var) {
        String strP = bjb.p("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strP, null);
        }
        this.a.a(new v23(str, j, ir0Var));
    }
}
