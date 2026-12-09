package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qdl implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public qdl(iel ielVar, hik hikVar, ts9 ts9Var) {
        this.q = (byte) 2;
        this.t = hikVar;
        this.u = ts9Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0151 A[Catch: CancellationException -> 0x01a9, CancellationException | ExecutionException -> 0x01ab, TryCatch #8 {CancellationException | ExecutionException -> 0x01ab, blocks: (B:52:0x0121, B:54:0x0137, B:61:0x0143, B:63:0x0151, B:65:0x015d, B:69:0x016b, B:71:0x016f, B:56:0x013b, B:74:0x01a6), top: B:94:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x015d A[Catch: CancellationException -> 0x01a9, CancellationException | ExecutionException -> 0x01ab, TRY_LEAVE, TryCatch #8 {CancellationException | ExecutionException -> 0x01ab, blocks: (B:52:0x0121, B:54:0x0137, B:61:0x0143, B:63:0x0151, B:65:0x015d, B:69:0x016b, B:71:0x016f, B:56:0x013b, B:74:0x01a6), top: B:94:0x0121 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        vx vxVar;
        lel lelVar;
        Object[] objArr = 0;
        switch (this.q) {
            case 0:
                xdl xdlVar = (xdl) this.t;
                try {
                    qel qelVar = (qel) leg.o0((u3) this.u);
                    vx vxVar2 = new vx(qelVar, new oel(6, 2, false));
                    boolean z = xdlVar.d;
                    if (z || (vxVar = xdlVar.a) == null) {
                        synchronized (xdlVar) {
                            if (!z) {
                                vxVar = xdlVar.a;
                                if (vxVar != null) {
                                    if (!k2a.A((i2d) vxVar.d, (i2d) vxVar2.d)) {
                                        lelVar = (lel) xdlVar.b.e.get();
                                        if (lelVar != null) {
                                            lelVar.a();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            xdlVar.a = vxVar2;
                            xdlVar.f.a.incrementAndGet();
                        }
                    } else if (!k2a.A((i2d) vxVar.d, (i2d) vxVar2.d)) {
                        lelVar = (lel) xdlVar.b.e.get();
                        if (lelVar != null) {
                            lelVar.a();
                            return;
                        }
                        return;
                    }
                    if (xdlVar.d) {
                        zal zalVar = xdlVar.b;
                        hcl hclVar = (hcl) zalVar.d.get();
                        String strT = qelVar.t();
                        hclVar.getClass();
                        strT.getClass();
                        v vVarB = hcl.b(hclVar.a.c(strT));
                        rdl rdlVar = new rdl(xdlVar, objArr == true ? 1 : 0);
                        ts9 ts9VarA = zalVar.a();
                        w wVar = new w(vVarB, Throwable.class, rdlVar);
                        vVarB.a(wVar, bv3.I(ts9VarA, wVar));
                        return;
                    }
                    return;
                } catch (CancellationException | ExecutionException e) {
                    if (e.getCause() instanceof SecurityException) {
                        return;
                    }
                    String str = xdlVar.c;
                    Log.w("FlagStore", bjb.t(new StringBuilder(String.valueOf(str).length() + 64), "Unable to update local snapshot for ", str, ", may result in stale flags."), e);
                    return;
                }
            case 1:
                Context context = ((zal) this.t).b;
                i2d i2dVar = zdl.u;
                if (i2dVar == null) {
                    synchronized (zdl.t) {
                        i2dVar = zdl.u;
                        if (i2dVar == null) {
                            px6 px6Var = new px6(4);
                            try {
                                String[] list = context.getAssets().list("phenotype");
                                if (list != null) {
                                    for (String str2 : list) {
                                        if (str2.endsWith("_package_metadata.binarypb")) {
                                            try {
                                                AssetManager assets = context.getAssets();
                                                StringBuilder sb = new StringBuilder(str2.length() + 10);
                                                sb.append("phenotype/");
                                                sb.append(str2);
                                                InputStream inputStreamOpen = assets.open(sb.toString());
                                                try {
                                                    aok aokVar = aok.a;
                                                    int i = knk.a;
                                                    ael aelVarV = ael.v(inputStreamOpen, aok.b);
                                                    zdl zdlVar = new zdl();
                                                    zdlVar.q = aelVarV.u() ? val.b(context, aelVarV.t()) : aelVarV.t();
                                                    px6Var.g(zdlVar.q, zdlVar);
                                                    if (inputStreamOpen != null) {
                                                        inputStreamOpen.close();
                                                    }
                                                } catch (Throwable th) {
                                                    if (inputStreamOpen != null) {
                                                        try {
                                                            inputStreamOpen.close();
                                                        } catch (Throwable th2) {
                                                            th.addSuppressed(th2);
                                                        }
                                                        break;
                                                    }
                                                    throw th;
                                                }
                                            } catch (vok e2) {
                                                StringBuilder sb2 = new StringBuilder(str2.length() + 45);
                                                sb2.append("Unable to read Phenotype PackageMetadata for ");
                                                sb2.append(str2);
                                                Log.e("PackageInfo", sb2.toString(), e2);
                                            }
                                        }
                                    }
                                }
                            } catch (IOException e3) {
                                Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata from assets.", e3);
                            }
                            i2d i2dVarB = px6Var.b(true);
                            zdl.u = i2dVarB;
                            i2dVar = i2dVarB;
                        }
                        break;
                    }
                }
                String str3 = (String) this.u;
                if (i2dVar.containsKey(str3)) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(str3.length() + 173);
                sb3.append("Config package ");
                sb3.append(str3);
                sb3.append(" cannot use FILE backing without declarative registration. See go/phenotype-android-integration#phenotype for more information. This will lead to stale flags.");
                Log.e("FilePhenotypeFlags", sb3.toString());
                return;
            default:
                ((hik) this.t).run();
                TimeUnit timeUnit = TimeUnit.MINUTES;
                ts9 ts9Var = (ts9) this.u;
                ts9Var.getClass();
                nji njiVarS = nji.s(this, null);
                nsh.z(new ps9(njiVarS, ts9Var.t.schedule(njiVarS, 10L, timeUnit)));
                return;
        }
    }

    public /* synthetic */ qdl(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
