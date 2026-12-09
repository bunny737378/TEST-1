package defpackage;

import com.google.android.play.core.install.zza;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jy6 {
    public final /* synthetic */ ny6 a;

    public /* synthetic */ jy6(ny6 ny6Var) {
        this.a = ny6Var;
    }

    public final void a(zza zzaVar) {
        ny6 ny6Var = this.a;
        int i = zzaVar.a;
        if (i == 2) {
            long j = zzaVar.b;
            long j2 = zzaVar.c;
            n5g n5gVar = ny6Var.c;
            wri wriVar = new wri(j, j2);
            n5gVar.getClass();
            n5gVar.n(null, wriVar);
            vc7 vc7Var = ef8.b;
            return;
        }
        if (i == 3) {
            n5g n5gVar2 = ny6Var.c;
            bsi bsiVar = bsi.a;
            n5gVar2.getClass();
            n5gVar2.n(null, bsiVar);
            vc7 vc7Var2 = ef8.b;
            return;
        }
        if (i == 4) {
            n5g n5gVar3 = ny6Var.c;
            asi asiVar = asi.a;
            n5gVar3.getClass();
            n5gVar3.n(null, asiVar);
            ny6Var.e = null;
            jy6 jy6Var = ny6Var.f;
            if (jy6Var != null) {
                g0l g0lVar = ny6Var.b;
                synchronized (g0lVar) {
                    euk eukVar = g0lVar.b;
                    synchronized (eukVar) {
                        try {
                            eukVar.a.f("unregisterListener", new Object[0]);
                            eukVar.d.remove(jy6Var);
                            eukVar.a();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                ny6Var.f = null;
                vc7 vc7Var3 = ef8.b;
            }
            vc7 vc7Var4 = ef8.b;
            return;
        }
        if (i == 5) {
            n5g n5gVar4 = ny6Var.c;
            zri zriVar = new zri(new Exception("Update installation failed"));
            n5gVar4.getClass();
            n5gVar4.n(null, zriVar);
            vc7 vc7Var5 = ef8.b;
            leg.g0("InAppUpdateManager", "Update failed", null);
            return;
        }
        if (i == 6) {
            n5g n5gVar5 = ny6Var.c;
            asi asiVar2 = asi.a;
            n5gVar5.getClass();
            n5gVar5.n(null, asiVar2);
            vc7 vc7Var6 = ef8.b;
            return;
        }
        if (i != 11) {
            return;
        }
        n5g n5gVar6 = ny6Var.c;
        xri xriVar = xri.a;
        n5gVar6.getClass();
        n5gVar6.n(null, xriVar);
        vc7 vc7Var7 = ef8.b;
    }
}
