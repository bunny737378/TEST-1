package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class vx {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public vx(qel qelVar, oel oelVar) {
        this.a = false;
        qel.B().equals(qelVar);
        this.b = qelVar.t();
        this.c = qelVar.u();
        int i = rx6.u;
        Object[] objArr = j2d.A;
        int iY = qelVar.y() + 3;
        qgl.v(iY, "expectedSize");
        px6 px6Var = new px6(iY);
        for (sel selVar : qelVar.x()) {
            int iH = selVar.H();
            int i2 = iH - 1;
            if (iH == 0) {
                throw null;
            }
            if (i2 == 0) {
                px6Var.g(selVar.t(), Long.valueOf(selVar.u()));
            } else if (i2 == 1) {
                px6Var.g(selVar.t(), Boolean.valueOf(selVar.v()));
            } else if (i2 == 2) {
                px6Var.g(selVar.t(), Double.valueOf(selVar.w()));
            } else if (i2 == 3) {
                px6Var.g(selVar.t(), selVar.x());
            } else if (i2 == 4) {
                px6Var.g(selVar.t(), selVar.y().p());
            }
        }
        px6Var.g("__phenotype_server_token", qelVar.v());
        px6Var.g("__phenotype_snapshot_token", qelVar.t());
        px6Var.g("__phenotype_configuration_version", Long.valueOf(qelVar.w()));
        this.d = px6Var.b(false);
        this.e = oelVar;
    }

    public final void a() {
        synchronized (((hu1) this.e)) {
            if (this.a) {
                return;
            }
            this.a = true;
            mhk.b((ssf) this.c);
            try {
                ((bc4) this.b).a();
            } catch (IOException unused) {
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            this.d = null;
            this.a = true;
            try {
                File fileG = g();
                File file = new File(fileG.getPath() + ".new");
                File file2 = new File(fileG.getPath() + ".bak");
                fileG.delete();
                file.delete();
                file2.delete();
            } catch (SecurityException e) {
                Log.e("[Purchases] - ERROR", "Failed to clear remote config from disk.", e);
            }
        }
    }

    public final int c(w1 w1Var, gt gtVar, boolean z) {
        boolean z2;
        boolean z3;
        gf6 gf6Var = (gf6) this.c;
        jf6 jf6Var = (jf6) this.e;
        if (this.a) {
            return dbb.f(false, false, false);
        }
        boolean z4 = true;
        try {
            this.a = true;
            q67 q67VarB = ((ehd) this.d).B(w1Var, gtVar);
            int iF = q67VarB.c().f();
            int i = 0;
            while (true) {
                if (i >= iF) {
                    z2 = true;
                    break;
                }
                jmb jmbVar = (jmb) q67VarB.c().g(i);
                if (jmbVar.h() || jmbVar.k()) {
                    z2 = false;
                    break;
                }
                i++;
            }
            if (q67VarB.b() == amb.w) {
                z2 = true;
            }
            int iF2 = q67VarB.c().f();
            for (int i2 = 0; i2 < iF2; i2++) {
                jmb jmbVar2 = (jmb) q67VarB.c().g(i2);
                if (z2 || q7b.C(jmbVar2)) {
                    ((ci7) this.b).B(jmbVar2.g(), jf6Var, jmbVar2.o(), true);
                    if (!jf6Var.q.j()) {
                        gf6Var.a(jmbVar2.d(), jf6Var, q7b.C(jmbVar2));
                        jf6Var.clear();
                    }
                }
            }
            boolean zB = gf6Var.b(q67VarB, z);
            if (q67VarB.e()) {
                z3 = false;
                break;
            }
            int iF3 = q67VarB.c().f();
            int i3 = 0;
            while (true) {
                if (i3 >= iF3) {
                    z3 = false;
                    break;
                }
                jmb jmbVar3 = (jmb) q67VarB.c().g(i3);
                if (q7b.f0(jmbVar3) && jmbVar3.q()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            int iF4 = q67VarB.c().f();
            int i4 = 0;
            while (true) {
                if (i4 >= iF4) {
                    z4 = false;
                    break;
                }
                if (((jmb) q67VarB.c().g(i4)).q()) {
                    break;
                }
                i4++;
            }
            return dbb.f(zB, z3, z4);
        } finally {
            this.a = false;
        }
    }

    public final qcb d() {
        qcb qcbVar;
        synchronized (this.c) {
            if (!this.a) {
                this.d = e();
                this.a = true;
            }
            qcbVar = (qcb) this.d;
        }
        return qcbVar;
    }

    public final qcb e() {
        File fileG = g();
        if (!fileG.exists()) {
            return null;
        }
        try {
            return (qcb) ((hb7) this.b).b(qcb.Companion.serializer(), new String(new ai2(fileG).a0(), g52.a));
        } catch (IOException e) {
            Log.e("[Purchases] - ERROR", "Failed to read remote config from disk.", e);
            return null;
        } catch (o9e e2) {
            Log.e("[Purchases] - ERROR", "Failed to deserialize remote config from disk.", e2);
            return null;
        }
    }

    public final synchronized void f() {
        if (this.a) {
            return;
        }
        this.a = true;
        Context context = (Context) this.e;
        if (context != null) {
            ((tx) this.c).b(context);
            context.unregisterComponentCallbacks((ux) this.d);
        }
        ((WeakReference) this.b).clear();
    }

    public final File g() {
        return new File(new File(new File(((Context) this.e).getNoBackupFilesDir(), "RevenueCat"), "remote_config"), "remote_config.json");
    }

    public final void h(int i, int i2) {
        if (i < 0.0f) {
            m17.a("Index should be non-negative");
        }
        ((c4b) this.b).i(i);
        ((qm7) this.e).b(i);
        ((c4b) this.c).i(i2);
    }

    public final boolean i(qcb qcbVar) {
        try {
            try {
                File fileG = g();
                File parentFile = fileG.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
                String strC = ((hb7) this.b).c(qcb.Companion.serializer(), qcbVar);
                ai2 ai2Var = new ai2(fileG);
                FileOutputStream fileOutputStreamK0 = ai2Var.k0();
                try {
                    byte[] bytes = strC.getBytes(g52.a);
                    bytes.getClass();
                    fileOutputStreamK0.write(bytes);
                    ai2Var.G(fileOutputStreamK0);
                    return true;
                } catch (IOException e) {
                    ai2Var.F(fileOutputStreamK0);
                    throw e;
                }
            } catch (o9e e2) {
                Log.e("[Purchases] - ERROR", "Failed to serialize remote config for disk persistence.", e2);
                return false;
            }
        } catch (IOException e3) {
            Log.e("[Purchases] - ERROR", "Failed to persist remote config to disk.", e3);
            return false;
        }
    }

    public vx(rcl rclVar, oel oelVar) {
        this.a = true;
        rclVar.i();
        this.b = rclVar.d();
        this.c = rclVar.g();
        rclVar.e();
        rclVar.f();
        Map mapH = rclVar.h();
        if (mapH != null) {
            Set setKeySet = mapH.keySet();
            if (!(setKeySet instanceof rx6) || (setKeySet instanceof SortedSet) || ((rx6) setKeySet).k()) {
                Object[] array = setKeySet.toArray();
                rx6.o(array.length, array);
            }
        } else {
            int i = rx6.u;
            Object[] objArr = j2d.A;
        }
        lcl lclVarC = rclVar.c();
        int iC = lclVarC.c() + 3;
        qgl.v(iC, "expectedSize");
        px6 px6Var = new px6(iC);
        lclVarC.a(px6Var);
        px6Var.g("__phenotype_server_token", rclVar.e());
        px6Var.g("__phenotype_snapshot_token", rclVar.d());
        px6Var.g("__phenotype_configuration_version", Long.valueOf(rclVar.f()));
        this.d = px6Var.b(false);
        this.e = oelVar;
    }

    public vx(Context context) {
        this.e = context;
        this.b = dc7.a;
        this.c = new Object();
    }
}
