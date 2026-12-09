package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class uwk extends xg1 {
    public final Context F;
    public volatile byte G;
    public volatile htk H;
    public volatile fwk I;
    public volatile ScheduledExecutorService J;

    public uwk(hi2 hi2Var, Context context, lo loVar) {
        super(hi2Var, context, loVar);
        this.G = (byte) 0;
        this.F = context;
    }

    public final synchronized boolean P() {
        return (this.G != 2 || this.H == null || this.I == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gxk Q(int i) {
        if (!P()) {
            nuk.h("BillingClientTesting", "Billing Override Service is not ready.");
            R(94, 28, dxk.a(-1, "Billing Override Service connection is disconnected."));
            return new exk(0);
        }
        ovk ovkVar = new ovk();
        ovkVar.b = this;
        ovkVar.a = i;
        ocl oclVar = new ocl();
        oclVar.c = new kfl();
        uel uelVar = new uel(oclVar);
        oclVar.b = uelVar;
        oclVar.a = ovk.class;
        try {
            ovkVar.a(oclVar);
            oclVar.a = "billingOverrideService.getBillingOverride";
            return uelVar;
        } catch (Exception e) {
            e0l e0lVar = new e0l(e);
            rqh rqhVar = ibl.x;
            cel celVar = uelVar.t;
            if (rqhVar.S(celVar, null, e0lVar)) {
                ibl.d(celVar);
            }
            return uelVar;
        }
    }

    public final void R(int i, int i2, ih1 ih1Var) {
        int i3 = wwk.a;
        y5l y5lVarB = wwk.b(i, i2, ih1Var, null, w6l.t);
        Objects.requireNonNull(y5lVarB, "ApiFailure should not be null");
        this.h.D(y5lVarB);
    }

    public final void S(int i) {
        int i2 = wwk.a;
        d6l d6lVarC = wwk.c(i, w6l.t);
        Objects.requireNonNull(d6lVarC, "ApiSuccess should not be null");
        y9e y9eVar = this.h;
        y9eVar.getClass();
        try {
            y9eVar.Q(d6lVarC, (l7l) y9eVar.t);
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void T(int i, r63 r63Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        gxk gxkVarQ = Q(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.J == null) {
                this.J = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.J;
        }
        if (!gxkVarQ.isDone()) {
            jxk jxkVar = new jxk();
            jxkVar.z = gxkVarQ;
            m70 m70Var = new m70();
            m70Var.t = jxkVar;
            jxkVar.A = scheduledExecutorService.schedule(m70Var, 28500L, timeUnit);
            gxkVarQ.b(m70Var, twk.q);
            gxkVarQ = jxkVar;
        }
        x7 x7Var = new x7(this, i, r63Var, runnable);
        gxkVarQ.b(new zwk((Object) gxkVarQ, (Object) x7Var, (byte) 0), i());
    }

    @Override // defpackage.xg1
    public final void a(v1 v1Var, cc ccVar) {
        T(3, new sn5(ccVar, (byte) 3), new y9d(this, v1Var, ccVar, false, (byte) 5));
    }

    @Override // defpackage.xg1
    public final void b(final cc ccVar, final zdl zdlVar) {
        T(4, new r63() { // from class: lvk
            @Override // defpackage.r63
            public final void accept(Object obj) {
                String str = zdlVar.q;
                ccVar.k((ih1) obj, str);
            }
        }, new y9d(this, zdlVar, ccVar, false, (byte) 4));
    }

    @Override // defpackage.xg1
    public final void c() {
        synchronized (this) {
            S(27);
            try {
                try {
                    if (this.I != null && this.H != null) {
                        nuk.g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.F.unbindService(this.I);
                        this.I = new fwk(this, (byte) 0);
                    }
                    this.H = null;
                    if (this.J != null) {
                        this.J.shutdownNow();
                        this.J = null;
                    }
                } catch (RuntimeException e) {
                    nuk.i("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
                }
                this.G = (byte) 3;
            } catch (Throwable th) {
                this.G = (byte) 3;
                throw th;
            }
        }
        super.c();
    }

    @Override // defpackage.xg1
    public final ih1 d(Activity activity, fh1 fh1Var) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) Q(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            R(102, 28, dxk.u);
            nuk.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            R(95, 28, dxk.u);
            nuk.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (iIntValue > 0) {
            ih1 ih1VarA = dxk.a(iIntValue, "Billing override value was set by a license tester.");
            R(93, 2, ih1VarA);
            L(ih1VarA);
            return ih1VarA;
        }
        try {
            return super.d(activity, fh1Var);
        } catch (Exception e3) {
            ih1 ih1Var = dxk.h;
            R(103, 2, ih1Var);
            nuk.i("BillingClientTesting", "An internal error occurred.", e3);
            return ih1Var;
        }
    }

    @Override // defpackage.xg1
    public final void e(vmb vmbVar, tlc tlcVar) {
        T(7, new sn5(tlcVar, (byte) 2), new y9d(this, vmbVar, tlcVar, false, (byte) 3));
    }

    @Override // defpackage.xg1
    public final void h(j27 j27Var) {
        synchronized (this) {
            if (P()) {
                nuk.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                S(26);
            } else {
                int i = 1;
                if (this.G == 1) {
                    nuk.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.G == 3) {
                    nuk.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    R(38, 26, dxk.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.G = (byte) 1;
                    nuk.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.I = new fwk(this, (byte) 0);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.F;
                    List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                nuk.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.I, 1)) {
                                    nuk.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    nuk.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i = 39;
                        }
                    }
                    this.G = (byte) 0;
                    nuk.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    R(i, 26, dxk.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        G(j27Var);
    }

    public uwk(hi2 hi2Var, Context context, ki1 ki1Var, lo loVar) {
        super(hi2Var, context, ki1Var, loVar);
        this.G = (byte) 0;
        this.F = context;
    }
}
