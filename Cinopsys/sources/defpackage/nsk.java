package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nsk implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public nsk(sbl sblVar, vel velVar) {
        this.a = (byte) 3;
        this.b = velVar;
        Objects.requireNonNull(sblVar);
        this.c = sblVar;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        jsk jskVar;
        File fileCreateTempFile;
        switch (this.a) {
            case 0:
                xg1 xg1Var = (xg1) this.b;
                x23 x23Var = (x23) this.c;
                try {
                    if (!xg1Var.J(xuh.f)) {
                        nuk.h("BillingClient", "Service disconnected.");
                        ih1 ih1Var = dxk.j;
                        xg1Var.u(2, 13, ih1Var);
                        x23Var.d(ih1Var, null);
                    } else if (xg1Var.t) {
                        synchronized (xg1Var.a) {
                            jskVar = xg1Var.i;
                            break;
                        }
                        if (jskVar == null) {
                            xg1Var.A(x23Var, dxk.j, 107, null);
                        } else if (xuh.d && xg1Var.x) {
                            String str = xg1Var.c;
                            nyk nykVarV = qsh.V(xg1Var.g, "getBillingConfig");
                            g4l g4lVarQ = m4l.q();
                            n5l n5lVarQ = p5l.q();
                            n5lVarQ.d(str);
                            g4lVarQ.d("PLAY_BILLING_LIBRARY_VERSION", (p5l) n5lVarQ.a());
                            n5l n5lVarQ2 = p5l.q();
                            n5lVarQ2.d(xg1Var.g.getPackageName());
                            g4lVarQ.d("CALLING_PACKAGE", (p5l) n5lVarQ2.a());
                            Bundle bundleS = qsh.S(nykVarV, (m4l) g4lVarQ.a());
                            uuk uukVar = new uuk(x23Var, xg1Var.h, xg1Var.l, (byte) 1);
                            esk eskVar = (esk) jskVar;
                            Parcel parcelF = eskVar.f();
                            int i = ssk.a;
                            parcelF.writeInt(1);
                            bundleS.writeToParcel(parcelF, 0);
                            parcelF.writeStrongBinder(uukVar);
                            eskVar.I(parcelF, 2001);
                        } else {
                            String packageName = xg1Var.g.getPackageName();
                            String str2 = xg1Var.d;
                            long jLongValue = xg1Var.D.longValue();
                            int i2 = nuk.a;
                            Bundle bundle = new Bundle();
                            nuk.b(bundle, str2, jLongValue);
                            ((esk) jskVar).R(packageName, bundle, new uuk(x23Var, xg1Var.h, xg1Var.l, (byte) 0));
                        }
                    } else {
                        nuk.h("BillingClient", "Current client doesn't support get billing config.");
                        ih1 ih1Var2 = dxk.r;
                        xg1Var.u(32, 13, ih1Var2);
                        x23Var.d(ih1Var2, null);
                    }
                } catch (DeadObjectException e) {
                    xg1Var.A(x23Var, dxk.j, 62, e);
                } catch (Exception e2) {
                    xg1Var.A(x23Var, dxk.h, 62, e2);
                }
                return null;
            case 1:
                sbl sblVar = ((w5l) this.c).f;
                sblVar.X();
                return new ask(sblVar.r0(((vel) this.b).q));
            case 2:
                sbl sblVar2 = ((w5l) this.c).f;
                sblVar2.X();
                wzk wzkVar = sblVar2.u;
                sbl.W(wzkVar);
                return wzkVar.Z0((String) this.b);
            case 3:
                vel velVar = (vel) this.b;
                String str3 = velVar.q;
                ual.p(str3);
                sbl sblVar3 = (sbl) this.c;
                lzk lzkVarA = sblVar3.a(str3);
                kzk kzkVar = kzk.u;
                if (lzkVarA.i(kzkVar) && lzk.c(100, velVar.K).i(kzkVar)) {
                    return sblVar3.e0(velVar).I();
                }
                sblVar3.d().F.a("Analytics storage consent denied. Returning null app instance id");
                return null;
            default:
                fsc fscVar = (fsc) this.b;
                qel qelVar = (qel) this.c;
                try {
                    File file = new File((String) ((vfg) fscVar.u).get());
                    gq4.J(file);
                    fileCreateTempFile = File.createTempFile("snapshot", ".pb", file.getParentFile());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            qelVar.b(fileOutputStream);
                            fileOutputStream.flush();
                            fileOutputStream.getFD().sync();
                            fileOutputStream.close();
                            if (!fileCreateTempFile.renameTo(file)) {
                                String strValueOf = String.valueOf(fileCreateTempFile);
                                String string = file.toString();
                                StringBuilder sb = new StringBuilder(strValueOf.length() + 25 + string.length());
                                sb.append(strValueOf);
                                sb.append(" could not be renamed to ");
                                sb.append(string);
                                throw new IOException(sb.toString());
                            }
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        if (fileCreateTempFile != null) {
                            try {
                                fileCreateTempFile.delete();
                            } catch (SecurityException e4) {
                                e.addSuppressed(e4);
                            }
                        }
                        dtk.J(Level.WARNING, ((zal) fscVar.t).a(), e, "Failed to update snapshot for %s flags may be stale.", (String) fscVar.v);
                        break;
                    } catch (RuntimeException e5) {
                        e = e5;
                        if (fileCreateTempFile != null) {
                            fileCreateTempFile.delete();
                        }
                        dtk.J(Level.WARNING, ((zal) fscVar.t).a(), e, "Failed to update snapshot for %s flags may be stale.", (String) fscVar.v);
                        break;
                    }
                } catch (IOException | RuntimeException e6) {
                    e = e6;
                    fileCreateTempFile = null;
                }
                return null;
        }
    }

    public /* synthetic */ nsk(w5l w5lVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
        this.c = w5lVar;
    }

    public /* synthetic */ nsk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
