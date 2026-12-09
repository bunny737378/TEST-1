package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class afl {
    public static final Object i = new Object();
    public static final Object j = new Object();
    public final Context a;
    public final vfg b;
    public final vfg c;
    public final vfg d;
    public final vfg e;
    public final vfg f;
    public volatile ucl g;
    public final vfg h;

    public afl(Context context, vfg vfgVar, vfg vfgVar2) {
        this.a = context;
        this.c = vfgVar;
        this.b = vfgVar2;
        byte b = 25;
        this.f = d26.F(new y9e(context, "storage-info.pb", b));
        this.h = d26.F(new y9e(context.isDeviceProtectedStorage() ? context : context.createDeviceProtectedStorageContext(), "device-encrypted-storage-info.pb", b));
        this.d = d26.F(new mxi((Object) this, (byte) 9));
        this.e = d26.F(new exi((Object) vfgVar, (byte) 6));
    }

    public static void c(String str, gok gokVar, String str2) throws IOException {
        File file = new File(str);
        gq4.J(file);
        File fileCreateTempFile = File.createTempFile(str2, ".pb", file.getParentFile());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                gokVar.b(fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (fileCreateTempFile.renameTo(file)) {
                    return;
                }
                String strValueOf = String.valueOf(fileCreateTempFile);
                String string = file.toString();
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25 + string.length());
                sb.append(strValueOf);
                sb.append(" could not be renamed to ");
                sb.append(string);
                throw new IOException(sb.toString());
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            fileCreateTempFile.delete();
            throw e;
        }
    }

    public final void a() {
        if (!nal.P(this.a) || d().x() + 86400000 >= System.currentTimeMillis()) {
            yw6 yw6Var = yw6.t;
            return;
        }
        ts9 ts9Var = (ts9) this.c.get();
        ts9Var.getClass();
        h78 h78VarD0 = leg.D0((h78) this.e.get());
        int i2 = cj5.z;
        v3.s(h78VarD0 instanceof cj5 ? (cj5) h78VarD0 : new yp5(h78VarD0), new wdl(this, (byte) 1), ts9Var);
    }

    public final mel b() {
        ucl uclVarD = d();
        return new mel(uclVarD.v(), nx6.o(uclVarD.A()), uclVarD.u(), uclVarD.w(), (uclVarD.B() && uclVarD.C().u() == ((long) Build.VERSION.SDK_INT)) ? uclVarD.C().t() : "", nx6.o(uclVarD.y()), nx6.o(uclVarD.z()), uclVarD.t(), uclVarD.E(), uclVarD.D(), uclVarD.F());
    }

    public final ucl d() {
        ucl uclVarJ;
        ucl uclVarJ2;
        ucl uclVar = this.g;
        if (uclVar != null) {
            return uclVar;
        }
        synchronized (i) {
            uclVarJ = this.g;
            if (uclVarJ == null) {
                if (nal.P(this.a)) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                    try {
                        try {
                            FileInputStream fileInputStream = new FileInputStream((String) this.f.get());
                            try {
                                aok aokVar = aok.a;
                                int i2 = knk.a;
                                uclVarJ2 = ucl.H(fileInputStream, aok.b);
                                fileInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException | IllegalStateException unused) {
                            uclVarJ2 = ucl.J();
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        uclVarJ = uclVarJ2;
                        this.g = uclVarJ;
                    } catch (Throwable th3) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        throw th3;
                    }
                } else {
                    uclVarJ = ucl.J();
                }
            }
        }
        return uclVarJ;
    }
}
