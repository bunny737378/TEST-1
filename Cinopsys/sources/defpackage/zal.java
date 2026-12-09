package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class zal {
    public static final Object i = new Object();
    public static final AtomicReference j = new AtomicReference();
    public static volatile zal k = null;
    public static final vfg l = d26.F(dyk.H);
    public final fsc a = new fsc((byte) 18);
    public final Context b;
    public final vfg c;
    public final vfg d;
    public final vfg e;
    public final afl f;
    public final vfg g;
    public final hel h;

    public zal(Context context, vfg vfgVar, vfg vfgVar2, b0l b0lVar, vfg vfgVar3, exi exiVar) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        vfgVar.getClass();
        vfgVar2.getClass();
        b0lVar.getClass();
        vfgVar3.getClass();
        exiVar.getClass();
        vfg vfgVarF = d26.F(vfgVar);
        vfg vfgVarF2 = d26.F(vfgVar2);
        vfg vfgVarF3 = d26.F(new mxi((Object) b0lVar, (byte) 7));
        d26.F(vfgVar3);
        vfg vfgVarF4 = d26.F(exiVar);
        this.b = applicationContext;
        this.c = vfgVarF;
        this.d = vfgVarF2;
        this.e = vfgVarF3;
        this.f = new afl(applicationContext, vfgVarF, vfgVarF2);
        this.g = vfgVarF4;
        this.h = new hel(applicationContext, vfgVarF, vfgVarF3, vfgVarF2);
    }

    public static void b() {
        synchronized (e77.c) {
        }
        if (j.get() == null && e77.d == null) {
            e77.d = new k46((byte) 1);
        }
    }

    public final ts9 a() {
        return (ts9) this.c.get();
    }
}
