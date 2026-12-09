package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class zdk {
    public final zmi a;
    public final p26 b;
    public final gy0 c;
    public final LinkedHashSet d = new LinkedHashSet();

    public zdk(zmi zmiVar, p26 p26Var, gy0 gy0Var) {
        this.a = zmiVar;
        this.b = p26Var;
        this.c = gy0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ja3 ja3Var) {
        xdk xdkVar;
        if (ja3Var instanceof xdk) {
            xdkVar = (xdk) ja3Var;
            int i = xdkVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xdkVar.x = i - Integer.MIN_VALUE;
            } else {
                xdkVar = new xdk(this, ja3Var);
            }
        } else {
            xdkVar = new xdk(this, ja3Var);
        }
        Object objD = xdkVar.v;
        int i2 = xdkVar.x;
        try {
            if (i2 == 0) {
                d26.N(objD);
                zmi zmiVar = this.a;
                xdkVar.x = 1;
                objD = zmiVar.d(xdkVar);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objD);
            }
            return (tmi) objD;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.e("[Purchases] - ERROR", "Failed to load ui_config; skipping workflow asset prewarm.", e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c A[Catch: Exception -> 0x0080, CancellationException -> 0x009f, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x009f, blocks: (B:13:0x002c, B:35:0x0078, B:37:0x007c, B:31:0x0067), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ut5 ut5Var, ja3 ja3Var) {
        ydk ydkVar;
        boolean zContains;
        String str2;
        tmi tmiVar;
        ygc ygcVar;
        if (ja3Var instanceof ydk) {
            ydkVar = (ydk) ja3Var;
            int i = ydkVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ydkVar.z = i - Integer.MIN_VALUE;
            } else {
                ydkVar = new ydk(this, ja3Var);
            }
        } else {
            ydkVar = new ydk(this, ja3Var);
        }
        Object objA = ydkVar.x;
        Object obj = jc3.q;
        int i2 = ydkVar.z;
        try {
            if (i2 == 0) {
                d26.N(objA);
                synchronized (this.d) {
                    zContains = this.d.contains(str);
                }
                if (zContains) {
                    return woi.a;
                }
                ydkVar.v = str;
                ydkVar.w = ut5Var;
                ydkVar.z = 1;
                objA = a(ydkVar);
                if (objA != obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tmiVar = (tmi) ydkVar.w;
                str2 = ydkVar.v;
                try {
                    d26.N(objA);
                    ygcVar = (ygc) objA;
                    if (ygcVar != null) {
                        c(ygcVar, tmiVar);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("[Purchases] - ERROR", "Failed to prewarm assets for workflow '" + str2 + "'.", e);
                }
                return woi.a;
            }
            ut5Var = (ut5) ydkVar.w;
            str = ydkVar.v;
            d26.N(objA);
            tmi tmiVar2 = (tmi) objA;
            if (tmiVar2 == null) {
                return woi.a;
            }
            try {
                ydkVar.v = str;
                ydkVar.w = tmiVar2;
                ydkVar.z = 2;
                Object objP = ut5Var.p(str, ydkVar);
                if (objP != obj) {
                    str2 = str;
                    tmiVar = tmiVar2;
                    objA = objP;
                    ygcVar = (ygc) objA;
                    if (ygcVar != null) {
                        c(ygcVar, tmiVar);
                    }
                    return woi.a;
                }
                return obj;
            } catch (Exception e2) {
                e = e2;
                str2 = str;
                Log.e("[Purchases] - ERROR", "Failed to prewarm assets for workflow '" + str2 + "'.", e);
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    public final void c(ygc ygcVar, tmi tmiVar) throws IOException {
        boolean zAdd;
        tmiVar.getClass();
        synchronized (this.d) {
            zAdd = this.d.add(ygcVar.a());
        }
        if (zAdd) {
            this.b.p();
            this.c.C(tmiVar.a.b.values());
        }
    }
}
