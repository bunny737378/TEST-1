package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Trace;
import androidx.work.impl.WorkDatabase;
import com.cinopsys.movieshows.CinopsysApp;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gck {
    public static gck k;
    public static gck l;
    public static final Object m;
    public final Context a;
    public final n33 b;
    public final WorkDatabase c;
    public final pck d;
    public final List e;
    public final ssb f;
    public final vs6 g;
    public boolean h = false;
    public BroadcastReceiver.PendingResult i;
    public final frh j;

    static {
        df8.g("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public gck(Context context, final n33 n33Var, pck pckVar, final WorkDatabase workDatabase, final List list, ssb ssbVar, frh frhVar) {
        byte b = 0;
        Context applicationContext = context.getApplicationContext();
        ja3 ja3Var = null;
        if (applicationContext.isDeviceProtectedStorage()) {
            ds.r("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        df8 df8Var = new df8(4);
        synchronized (df8.b) {
            if (df8.c == null) {
                df8.c = df8Var;
            }
        }
        this.a = applicationContext;
        this.d = pckVar;
        this.c = workDatabase;
        this.f = ssbVar;
        this.j = frhVar;
        this.b = n33Var;
        this.e = list;
        da3 da3Var = pckVar.c;
        this.g = new vs6(workDatabase);
        final l9e l9eVar = pckVar.a;
        String str = pod.a;
        ssbVar.a(new h05() { // from class: ood
            @Override // defpackage.h05
            public final void b(bck bckVar, boolean z) {
                l9eVar.execute(new zx3((Object) workDatabase, (Object) bckVar, (Object) list, (Object) n33Var, (byte) 2));
            }
        });
        pckVar.a.execute(new wo5(applicationContext, this));
        String str2 = qoi.a;
        da3Var.getClass();
        if (qsb.a(applicationContext, n33Var)) {
            ual.Q(new kh5(leg.a0(qgl.l(new ph5(d26.r(workDatabase.w().a, false, new String[]{"workspec"}, new wwi((byte) 9)), new poi(4, null), b), -1)), new x40(applicationContext, ja3Var, (byte) 22), (byte) 2), da3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gck e(Context context) {
        gck gckVarE;
        Object obj = m;
        synchronized (obj) {
            synchronized (obj) {
                try {
                    gckVarE = k;
                    if (gckVarE == null) {
                        gckVarE = l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return gckVarE;
        }
        if (gckVarE == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof m33)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            CinopsysApp cinopsysApp = (CinopsysApp) ((m33) applicationContext);
            cinopsysApp.getClass();
            p26 p26Var = new p26((byte) 7, false);
            p26Var.t = new uc0((ew0) ((fa0) cinopsysApp.q.getValue()).W0.getValue());
            g(applicationContext, new n33(p26Var));
            gckVarE = e(applicationContext);
        }
        return gckVarE;
    }

    public static void g(Context context, n33 n33Var) {
        synchronized (m) {
            if (k == null) {
                Context applicationContext = context.getApplicationContext();
                gck gckVarH = l;
                if (gckVarH == null) {
                    gckVarH = ick.H(applicationContext, n33Var);
                    l = gckVarH;
                }
                k = gckVarH;
            } else if (l != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
        }
    }

    public final ehd a(String str) {
        str.getClass();
        xw2 xw2Var = this.b.g;
        String strConcat = "CancelWorkByName_".concat(str);
        l9e l9eVar = this.d.a;
        l9eVar.getClass();
        return bf3.O(xw2Var, strConcat, l9eVar, new tt(str, this, (byte) 5));
    }

    public final void b(yck yckVar) {
        yckVar.getClass();
        List listN = bn1.N(yckVar);
        if (listN.isEmpty()) {
            ds.i("enqueue needs at least one WorkRequest.");
        } else {
            new ubk(this, null, y05.t, listN, 0).a();
        }
    }

    public final ehd c(String str, x05 x05Var, ncb ncbVar) {
        if (x05Var != x05.t) {
            return new ubk(this, str, x05Var == x05.q ? y05.t : y05.q, Collections.singletonList(ncbVar), 0).a();
        }
        ncbVar.getClass();
        xw2 xw2Var = this.b.g;
        String strConcat = "enqueueUniquePeriodic_".concat(str);
        l9e l9eVar = this.d.a;
        l9eVar.getClass();
        return bf3.O(xw2Var, strConcat, l9eVar, new ma0((Object) this, (Object) str, (Object) ncbVar, (byte) 14));
    }

    public final ehd d(String str, y05 y05Var, mpa mpaVar) {
        str.getClass();
        y05Var.getClass();
        mpaVar.getClass();
        return new ubk(this, str, y05Var, bn1.N(mpaVar), 0).a();
    }

    public final rg5 f(String str) {
        gdk gdkVarW = this.c.w();
        ac3 ac3Var = this.d.b;
        gdkVarW.getClass();
        ac3Var.getClass();
        str.getClass();
        return qgl.K(leg.a0(new ba0(d26.r(gdkVarW.a, true, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, new i2b(str, gdkVarW, (byte) 23)), (byte) 14)), ac3Var);
    }

    public final void h() {
        synchronized (m) {
            this.h = true;
            BroadcastReceiver.PendingResult pendingResult = this.i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.i = null;
            }
        }
    }

    public final void i() throws Throwable {
        xw2 xw2Var = this.b.g;
        p5h p5hVar = new p5h(this, (byte) 5);
        boolean zC = d26.C();
        if (zC) {
            try {
                Trace.beginSection("ReschedulingWork");
            } finally {
                if (zC) {
                    Trace.endSection();
                }
            }
        }
        p5hVar.b();
    }
}
