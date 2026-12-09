package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class nr9 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public nr9(w5l w5lVar, itk itkVar, String str) {
        this.a = (byte) 3;
        this.b = w5lVar;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0175 A[Catch: Exception -> 0x0198, TryCatch #6 {Exception -> 0x0198, blocks: (B:58:0x0104, B:60:0x0117, B:63:0x0127, B:67:0x012e, B:69:0x0132, B:71:0x013d, B:73:0x0150, B:74:0x0169, B:75:0x016c, B:77:0x0175, B:78:0x017e, B:61:0x0123), top: B:113:0x0104 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        jsk jskVar;
        int i;
        int i2 = 1;
        switch (this.a) {
            case 0:
                oj0 oj0Var = (oj0) this.b;
                oj0Var.v.set(true);
                try {
                    Process.setThreadPriority(10);
                    oj0Var.w.b();
                    Binder.flushPendingCommands();
                    oj0Var.a(null);
                    return null;
                } catch (Throwable th) {
                    try {
                        oj0Var.u.set(true);
                        throw th;
                    } catch (Throwable th2) {
                        oj0Var.a(null);
                        throw th2;
                    }
                }
            case 1:
                duk dukVar = (duk) this.b;
                xg1 xg1Var = dukVar.v;
                synchronized (xg1Var.a) {
                    if (xg1Var.b != 3) {
                        int i3 = 0;
                        boolean z = xg1Var.b == 1;
                        synchronized (xg1Var.a) {
                            jskVar = xg1Var.i;
                            break;
                        }
                        xg1 xg1Var2 = dukVar.v;
                        if (jskVar == null) {
                            xg1Var2.F(0);
                            ih1 ih1Var = dxk.j;
                            xg1Var2.E(107, ih1Var);
                            dukVar.d(ih1Var);
                        } else {
                            String packageName = xg1Var2.g.getPackageName();
                            try {
                                esk eskVar = (esk) jskVar;
                                if (eskVar.J(25, packageName, "inapp") == 0) {
                                    xg1 xg1Var3 = dukVar.v;
                                    synchronized (pyk.class) {
                                    }
                                    synchronized (pyk.class) {
                                    }
                                    synchronized (pyk.class) {
                                    }
                                    synchronized (pyk.class) {
                                    }
                                    long jMin = 100;
                                    Exception e = null;
                                    while (true) {
                                        long j = i3;
                                        if (j <= 3) {
                                            try {
                                                Boolean boolValueOf = Boolean.valueOf(z);
                                                Bundle bundle = new Bundle();
                                                bundle.putString("callingPackage", xg1Var3.g.getPackageName());
                                                nuk.b(bundle, xg1Var3.d, xg1Var3.D.longValue());
                                                if (xg1Var3.A != null) {
                                                    bundle.putBoolean("enablePendingPurchases", true);
                                                }
                                                eskVar.S(xg1Var3.g.getPackageName(), bundle, new yuk(xg1Var3, dukVar, boolValueOf, i3));
                                            } catch (SecurityException e2) {
                                                dukVar.e(e2, z, i3);
                                            } catch (Exception e3) {
                                                e = e3;
                                                if (j != 3) {
                                                    nuk.i("BillingClient", bjb.k(jMin, "Transient error during initialize(), retrying in ", "ms"), e);
                                                    try {
                                                        Thread.sleep(jMin);
                                                        jMin = (long) Math.min(jMin * 2.0d, 60000.0d);
                                                        i3++;
                                                    } catch (InterruptedException e4) {
                                                        Thread.currentThread().interrupt();
                                                        dukVar.e(e4, z, i3);
                                                    }
                                                } else {
                                                    dukVar.e(e, z, i3);
                                                }
                                            }
                                        }
                                    }
                                    dukVar.e(e, z, i3);
                                } else {
                                    int i4 = 29;
                                    int iJ = 3;
                                    while (true) {
                                        if (i4 >= 3) {
                                            try {
                                                nuk.g("BillingClient", bjb.C(i4, "trying subs apiVersion: "));
                                                iJ = eskVar.J(i4, packageName, "subs");
                                                if (iJ == 0) {
                                                    nuk.g("BillingClient", bjb.C(i4, "highestLevelSupportedForSubs: "));
                                                } else {
                                                    i4--;
                                                }
                                            } catch (Exception e5) {
                                                dukVar.f(e5, z);
                                            }
                                        } else {
                                            i4 = 0;
                                        }
                                    }
                                    xg1 xg1Var4 = dukVar.v;
                                    xg1Var4.k = i4 >= 3;
                                    if (i4 < 3) {
                                        nuk.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                        i2 = 9;
                                    }
                                    for (int i5 = 29; i5 >= 3; i5--) {
                                        nuk.g("BillingClient", bjb.C(i5, "trying inapp apiVersion: "));
                                        iJ = eskVar.J(i5, packageName, "inapp");
                                        if (iJ == 0) {
                                            xg1Var4.l = i5;
                                            nuk.g("BillingClient", "mHighestLevelSupportedForInApp: " + i5);
                                            xg1.q(xg1Var4, xg1Var4.l);
                                            if (xg1Var4.l < 3) {
                                                nuk.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                                i2 = 36;
                                            }
                                            i = i2;
                                            xg1.r(xg1Var4, iJ);
                                            if (iJ == 0) {
                                                dukVar.c(0, z);
                                                dukVar.d(dxk.i);
                                            } else {
                                                ih1 ih1Var2 = dxk.b;
                                                dukVar.b(ih1Var2, i, null, z, 0);
                                                dukVar.d(ih1Var2);
                                            }
                                        }
                                    }
                                    xg1.q(xg1Var4, xg1Var4.l);
                                    if (xg1Var4.l < 3) {
                                        nuk.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                        i2 = 36;
                                    }
                                    i = i2;
                                    xg1.r(xg1Var4, iJ);
                                    if (iJ == 0) {
                                        dukVar.c(0, z);
                                        dukVar.d(dxk.i);
                                    } else {
                                        ih1 ih1Var3 = dxk.b;
                                        dukVar.b(ih1Var3, i, null, z, 0);
                                        dukVar.d(ih1Var3);
                                    }
                                }
                            } catch (Exception e6) {
                                dukVar.f(e6, z);
                            }
                        }
                    }
                }
                return null;
            case 2:
                return new x6l(((c4l) this.b).D);
            default:
                sbl sblVar = ((w5l) this.b).f;
                sblVar.X();
                u2l u2lVar = sblVar.z;
                sbl.W(u2lVar);
                u2lVar.P();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public /* synthetic */ nr9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
