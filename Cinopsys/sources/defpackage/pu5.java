package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pu5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ pu5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                uu5 uu5Var = (uu5) this.t;
                o32 o32Var = (o32) this.u;
                yuf yufVar = (yuf) this.v;
                ut9 ut9Var = (ut9) this.w;
                c13 c13Var = uu5Var.N;
                o32 o32Var2 = c13Var.b;
                try {
                    c13Var.b = o32Var;
                    yuf yufVar2 = uu5Var.H;
                    int[] iArr = uu5Var.o;
                    a3a a3aVar = uu5Var.v;
                    uu5Var.o = null;
                    uu5Var.v = null;
                    try {
                        uu5Var.H = yufVar;
                        boolean z = c13Var.e;
                        try {
                            c13Var.e = false;
                            uu5Var.J(ut9Var.a, ut9Var.g, ut9Var.b, true);
                            c13Var.e = z;
                            uu5Var.H = yufVar2;
                            uu5Var.o = iArr;
                            uu5Var.v = a3aVar;
                            c13Var.b = o32Var2;
                            return woi.a;
                        } catch (Throwable th) {
                            c13Var.e = z;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        uu5Var.H = yufVar2;
                        uu5Var.o = iArr;
                        uu5Var.v = a3aVar;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    c13Var.b = o32Var2;
                    throw th3;
                }
            case 1:
                Object obj = this.t;
                m07 m07Var = (m07) this.u;
                Object obj2 = this.v;
                l07 l07Var = (l07) this.w;
                if (!obj.equals(m07Var.q) || !obj2.equals(m07Var.t)) {
                    m07Var.q = obj;
                    m07Var.t = obj2;
                    m07Var.w = new cyg(l07Var, m07Var.u, obj, obj2, null);
                    m07Var.A.b.setValue(Boolean.TRUE);
                    m07Var.x = false;
                    m07Var.y = true;
                }
                return woi.a;
            default:
                ack ackVar = (ack) this.t;
                UUID uuid = (UUID) this.u;
                kp5 kp5Var = (kp5) this.v;
                Context context = (Context) this.w;
                String string = uuid.toString();
                bdk bdkVarE = ackVar.c.e(string);
                if (bdkVarE == null || bdkVarE.b.a()) {
                    ds.r("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                } else {
                    ssb ssbVar = ackVar.b;
                    synchronized (ssbVar.k) {
                        df8.e().f(ssb.l, "Moving WorkSpec (" + string + ") to the foreground");
                        vdk vdkVar = (vdk) ssbVar.g.remove(string);
                        if (vdkVar != null) {
                            if (ssbVar.a == null) {
                                PowerManager.WakeLock wakeLockA = w0j.a(ssbVar.b);
                                ssbVar.a = wakeLockA;
                                wakeLockA.acquire();
                            }
                            ssbVar.f.put(string, vdkVar);
                            Intent intentC = lvg.c(ssbVar.b, ual.F(vdkVar.a), kp5Var);
                            Context context2 = ssbVar.b;
                            if (Build.VERSION.SDK_INT >= 26) {
                                p37.t(context2, intentC);
                            } else {
                                context2.startService(intentC);
                            }
                        }
                        break;
                    }
                    bck bckVarF = ual.F(bdkVarE);
                    String str = lvg.B;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_NOTIFY");
                    intent.putExtra("KEY_NOTIFICATION_ID", kp5Var.a);
                    intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kp5Var.b);
                    intent.putExtra("KEY_NOTIFICATION", kp5Var.c);
                    intent.putExtra("KEY_WORKSPEC_ID", bckVarF.a);
                    intent.putExtra("KEY_GENERATION", bckVarF.b);
                    context.startService(intent);
                }
                return null;
        }
    }
}
