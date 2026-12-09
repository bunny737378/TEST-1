package defpackage;

import android.view.MotionEvent;
import java.util.Date;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class dt implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public dt(i1l i1lVar) {
        this.q = (byte) 6;
        Objects.requireNonNull(i1lVar);
        this.t = i1lVar;
    }

    private final void a() {
        hyg hygVarB;
        long jNanoTime;
        hyg hygVarB2;
        oyg oygVar = (oyg) this.t;
        synchronized (oygVar) {
            oygVar.g++;
            hygVarB = oygVar.b();
        }
        if (hygVarB == null) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        while (true) {
            try {
                threadCurrentThread.setName(hygVarB.a);
                Logger logger = ((oyg) this.t).b;
                nyg nygVar = hygVarB.c;
                nygVar.getClass();
                boolean zIsLoggable = logger.isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = System.nanoTime();
                    c6e.U(logger, hygVarB, nygVar, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    long jA = hygVarB.a();
                    if (zIsLoggable) {
                        c6e.U(logger, hygVarB, nygVar, "finished run in " + c6e.e0(System.nanoTime() - jNanoTime));
                    }
                    oyg oygVar2 = (oyg) this.t;
                    synchronized (oygVar2) {
                        oygVar2.a(hygVarB, jA, true);
                        hygVarB2 = oygVar2.b();
                    }
                    if (hygVarB2 == null) {
                        break;
                    } else {
                        hygVarB = hygVarB2;
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        c6e.U(logger, hygVarB, nygVar, "failed a run in " + c6e.e0(System.nanoTime() - jNanoTime));
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    oyg oygVar3 = (oyg) this.t;
                    synchronized (oygVar3) {
                        oygVar3.a(hygVarB, -1L, false);
                        if (!(th2 instanceof InterruptedException)) {
                            throw th2;
                        }
                        Thread.currentThread().interrupt();
                    }
                } catch (Throwable th3) {
                    threadCurrentThread.setName(name);
                    throw th3;
                }
            }
        }
        threadCurrentThread.setName(name);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01e0  */
    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        int i;
        boolean zA;
        Object obj;
        v vVarB;
        byte b = 2;
        byte b2 = 0;
        switch (this.q) {
            case 0:
                gt gtVar = (gt) this.t;
                gtVar.removeCallbacks(this);
                MotionEvent motionEvent = gtVar.H0;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                if (actionMasked == 2 || actionMasked == 7) {
                    i = 7;
                } else if (actionMasked == 8) {
                    i = 9;
                } else if (actionMasked != 9) {
                    i = 2;
                } else {
                    i = 7;
                }
                gtVar.L(motionEvent, i, gtVar.I0, false);
                return;
            case 1:
                t70 t70Var = (t70) this.t;
                if ((t70Var.p0 & 1) != 0) {
                    t70Var.z(0);
                }
                if ((t70Var.p0 & 4096) != 0) {
                    t70Var.z(108);
                }
                t70Var.o0 = false;
                t70Var.p0 = 0;
                return;
            case 2:
                e33 e33Var = (e33) this.t;
                synchronized (e33Var) {
                    zA = e33Var.a();
                    if (zA) {
                        synchronized (e33Var) {
                            e33Var.b = true;
                        }
                    }
                }
                if (zA) {
                    if (new Date(System.currentTimeMillis()).before((Date) e33Var.p.c().u)) {
                        e33Var.h();
                        return;
                    }
                    vd5 vd5Var = (vd5) e33Var.k;
                    nfl nflVarE = vd5Var.e();
                    nfl nflVarC = vd5Var.c();
                    nfl nflVarF = leg.Z0(nflVarE, nflVarC).f(e33Var.h, new c33(e33Var, nflVarE, nflVarC, b2));
                    leg.Z0(nflVarF).e(e33Var.h, new ww2(e33Var, nflVarF, (byte) 3));
                    return;
                }
                return;
            case 3:
                ((wq5) this.t).y(true);
                return;
            case 4:
                synchronized (((d3a) this.t).a) {
                    obj = ((d3a) this.t).f;
                    ((d3a) this.t).f = d3a.k;
                    break;
                }
                ((d3a) this.t).i(obj);
                return;
            case 5:
                a();
                return;
            case 6:
                ((i1l) this.t).B = null;
                return;
            default:
                final xdl xdlVar = (xdl) this.t;
                final vx vxVarA = xdlVar.a();
                String str = (String) vxVarA.b;
                zal zalVar = xdlVar.b;
                vfg vfgVar = zalVar.d;
                mel melVarB = zalVar.f.b();
                boolean z = melVarB.i;
                if (melVarB.j) {
                    if (ick.A0(str) && !z) {
                        yw6 yw6Var = yw6.t;
                        return;
                    }
                    qbl qblVarU = ubl.u();
                    oel oelVar = (oel) vxVarA.e;
                    rbl rblVarT = tbl.t();
                    byte b3 = oelVar.b;
                    rblVarT.c();
                    ((tbl) rblVarT.t).u(b3);
                    byte b4 = oelVar.c;
                    rblVarT.c();
                    ((tbl) rblVarT.t).v(b4);
                    tbl tblVar = (tbl) rblVarT.e();
                    qblVarU.c();
                    ((ubl) qblVarU.t).w(tblVar);
                    if (!ick.A0(str)) {
                        qblVarU.c();
                        ((ubl) qblVarU.t).v(str);
                    }
                    if (z) {
                        String str2 = xdlVar.c;
                        qblVarU.c();
                        ((ubl) qblVarU.t).x(str2);
                    }
                    hcl hclVar = (hcl) vfgVar.get();
                    ubl ublVar = (ubl) qblVarU.e();
                    y9l y9lVar = hclVar.a;
                    iyg iygVarB = iyg.b();
                    iygVarB.d = new b0l(ublVar, b);
                    iygVarB.a = new a85[]{v76.d};
                    iygVarB.b = false;
                    vVarB = hcl.b(y9lVar.b(0, iygVarB.a()).f(x74.q, new y9e((Object) y9lVar, (Object) ublVar, (byte) 19)));
                } else {
                    if (ick.A0(str)) {
                        yw6 yw6Var2 = yw6.t;
                        return;
                    }
                    hcl hclVar2 = (hcl) vfgVar.get();
                    hclVar2.getClass();
                    str.getClass();
                    vVarB = hcl.b(hclVar2.a.c(str));
                }
                zi0 zi0Var = new zi0() { // from class: odl
                    @Override // defpackage.zi0
                    public final h78 apply(Object obj2) {
                        int i2 = ((dcl) obj2).q;
                        if ((i2 == 29501 || i2 == 29537 || i2 == 29538 || i2 == 29539 || i2 == 29540 || i2 == 29541 || i2 == 29542 || i2 == 29543 || i2 == 29544 || i2 == 29547) && ((oel) vxVarA.e).a) {
                            xdlVar.b();
                        }
                        return yw6.t;
                    }
                };
                ts9 ts9VarA = zalVar.a();
                int i2 = x.D;
                v vVar = new v(vVarB, dcl.class, zi0Var);
                vVarB.a(vVar, bv3.I(ts9VarA, vVar));
                return;
        }
    }

    public /* synthetic */ dt(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
