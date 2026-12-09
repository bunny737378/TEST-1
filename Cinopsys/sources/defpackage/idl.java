package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class idl implements vfg {
    public final String q;
    public final u93 t;
    public volatile int u = -1;
    public uk0 v;

    public idl(String str, u93 u93Var) {
        this.q = str;
        this.t = u93Var;
    }

    public /* synthetic */ Object a() {
        return Double.valueOf(-3.0d);
    }

    public /* synthetic */ Object b(String str) {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    public /* synthetic */ Object c(Object obj) {
        return (Boolean) obj;
    }

    public abstract Object d();

    public abstract void e(Object obj);

    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    @Override // defpackage.vfg
    public final Object get() {
        xdl xdlVarA;
        Object objA;
        Uri uri;
        zal zalVar;
        Application application;
        byte b = 1;
        if (e77.e == null) {
            Object obj = zal.i;
            e77.e = new k46((byte) 1);
        }
        Context context = (Context) zal.j.get();
        Object objC = null;
        if (context == null) {
            synchronized (e77.c) {
            }
            ds.r("Must call PhenotypeContext.setContext() first");
            return null;
        }
        zal zalVar2 = zal.k;
        if (zalVar2 == null) {
            Context applicationContext = context.getApplicationContext();
            try {
                applicationContext.getClass();
                Context applicationContext2 = applicationContext.getApplicationContext();
                if (!(applicationContext2 instanceof Application)) {
                    Context baseContext = applicationContext2;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        if (baseContext instanceof Application) {
                            application = (Application) baseContext;
                        }
                    }
                    throw new IllegalStateException("Could not find an Application in the given context: ".concat(String.valueOf(applicationContext2)));
                }
                application = (Application) applicationContext2;
                Class<?> cls = application.getClass();
                new StringBuilder(String.valueOf(cls).length() + 72);
                cls.toString();
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
            } catch (IllegalStateException unused) {
                synchronized (zal.i) {
                    if (zal.k != null) {
                        zalVar = zal.k;
                    } else {
                        zalVar = (zal) new bv(applicationContext, (byte) 2).get();
                        zal.k = zalVar;
                        dtk.J(Level.CONFIG, zalVar.a(), null, "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                    }
                    zalVar2 = zalVar;
                }
            }
        }
        int i = this.u;
        if (i == -1 || i < this.v.a.get()) {
            synchronized (this) {
                try {
                    int i2 = this.u;
                    if (i2 == -1) {
                        zal.b();
                        zalVar2.getClass();
                        xdlVarA = this.t.a(zalVar2);
                        this.v = xdlVarA.f;
                    } else {
                        xdlVarA = null;
                    }
                    int i3 = this.v.a.get();
                    if (i2 < i3) {
                        zal.b();
                        zalVar2.getClass();
                        tra traVarI0 = ual.i0(zalVar2.b);
                        if (traVarI0.b()) {
                            tal talVar = (tal) traVarI0.a();
                            Boolean bool = val.a;
                            synchronized (val.class) {
                                try {
                                    ve0 ve0Var = val.b;
                                    uri = (Uri) ve0Var.get("com.google.android.gms.measurement");
                                    if (uri == null) {
                                        uri = Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.measurement");
                                        ve0Var.put("com.google.android.gms.measurement", uri);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            String strA = talVar.a(uri, this.q);
                            if (strA != null) {
                                try {
                                    objA = b(strA);
                                } catch (IOException | IllegalArgumentException e) {
                                    Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.q), e);
                                    objA = null;
                                }
                            } else {
                                objA = null;
                            }
                        } else {
                            objA = null;
                        }
                        if (xdlVarA == null) {
                            xdlVarA = this.t.a(zalVar2);
                        }
                        String str = xdlVarA.c;
                        if (Build.VERSION.SDK_INT >= 26 && !zalVar2.b.getPackageName().equals("com.android.vending") && !zalVar2.b.getPackageName().equals("com.google.android.wearable.app.cn") && !str.startsWith("com.google.android.gms.measurement#")) {
                            nsh.z(zalVar2.a().c(new qdl(zalVar2, str, b)));
                        }
                        Object obj2 = ((i2d) xdlVarA.a().d).get(this.q);
                        if (obj2 != null) {
                            try {
                                objC = c(obj2);
                            } catch (IOException | ClassCastException e2) {
                                Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.q), e2);
                            }
                        }
                        if (true != traVarI0.b()) {
                            objA = objC;
                        }
                        if (objA == null) {
                            objA = a();
                        }
                        if (objA != null) {
                            e(objA);
                            this.u = i3;
                        }
                    } else {
                        objA = d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            objA = d();
        }
        objA.getClass();
        return objA;
    }
}
