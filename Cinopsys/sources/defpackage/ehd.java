package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ehd implements b73, zoa, noa, joa, lg, rcd, am7, lvb, igc, jg5, wgg, k30 {
    public static ehd t;
    public static final fhd u = new fhd(0, false, false, 0, 0);
    public static final dra v = new dra(1);
    public static final dra w = new dra(0);
    public Object q;

    public ehd(byte b) {
        switch (b) {
            case 6:
                this.q = new CountDownLatch(1);
                break;
            case 9:
                this.q = new ra3();
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ui8 ui8Var = new ui8();
                this.q = ui8Var;
                if (!ui8Var.t) {
                    if (ui8Var.u) {
                        hpb.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    ui8Var.a();
                    ui8Var.u = true;
                }
                break;
            case 14:
                vdb vdbVar = vdb.v;
                vdbVar.getClass();
                this.q = new AtomicReference(vdbVar);
                break;
            case 17:
                this.q = new jg8();
                break;
            case 28:
                Object obj = d36.c;
                this.q = new SparseIntArray();
                break;
            default:
                if (Build.VERSION.SDK_INT < 26) {
                    this.q = new c5(this);
                } else {
                    this.q = new d5(this);
                }
                break;
        }
    }

    public static synchronized ehd w() {
        ehd ehdVar;
        ehdVar = t;
        if (ehdVar == null) {
            ehdVar = new ehd();
            t = ehdVar;
        }
        return ehdVar;
    }

    public boolean A(int i, int i2, Bundle bundle) {
        return false;
    }

    public final q67 B(w1 w1Var, gt gtVar) {
        long jC;
        boolean zA;
        long J;
        jg8 jg8Var = (jg8) this.q;
        jg8 jg8Var2 = new jg8(((ArrayList) w1Var.a0()).size());
        ArrayList arrayList = (ArrayList) w1Var.a0();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lmb lmbVar = (lmb) arrayList.get(i);
            kmb kmbVar = (kmb) jg8Var.b(lmbVar.c());
            if (kmbVar == null) {
                zA = false;
                jC = lmbVar.l();
                J = lmbVar.f();
            } else {
                jC = kmbVar.c();
                zA = kmbVar.a();
                J = gtVar.J(kmbVar.b());
            }
            jg8Var2.d(lmbVar.c(), new jmb(lmbVar.c(), lmbVar.l(), lmbVar.f(), lmbVar.a(), lmbVar.h(), jC, J, zA, false, lmbVar.k(), lmbVar.b(), lmbVar.j(), lmbVar.i(), lmbVar.e(), lmbVar.d(), 0));
            if (lmbVar.a()) {
                jg8Var.d(lmbVar.c(), new kmb(lmbVar.l(), lmbVar.g(), lmbVar.a()));
            } else {
                jg8Var.e(lmbVar.c());
            }
        }
        return new q67(jg8Var2, w1Var);
    }

    public final void C(jy1 jy1Var) {
        jy1Var.getClass();
        lra.z(((ra3) this.q).a(jy1Var));
    }

    public final JSONObject D() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.q;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(iv2.k(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        iv2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    iv2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            iv2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            iv2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public final void E(String str, Object obj) {
        tdb tdbVar;
        tdb tdbVarI;
        AtomicReference atomicReference = (AtomicReference) this.q;
        str.getClass();
        obj.getClass();
        do {
            tdbVar = (tdb) atomicReference.get();
            tdbVarI = tdbVar.e(str).i(str, obj);
            while (true) {
                l2 l2Var = (l2) tdbVarI;
                if (l2Var.c() <= 5) {
                    break;
                } else {
                    tdbVarI = tdbVarI.e(ql2.J0(l2Var.b()));
                }
            }
        } while (!ee6.y(atomicReference, tdbVar, tdbVarI));
    }

    public final void F(int i, Object obj, rod rodVar) throws kj2 {
        o2 o2Var = (o2) obj;
        ij2 ij2Var = (ij2) this.q;
        ij2Var.m(i, 2);
        ij2Var.o(o2Var.g(rodVar));
        rodVar.f(o2Var, this);
    }

    public final void G(int i, Object obj, mpk mpkVar) {
        znk znkVar = (znk) this.q;
        ink inkVar = (ink) obj;
        znkVar.D(i, 2);
        znkVar.V(inkVar.c(mpkVar));
        mpkVar.i(inkVar, this);
    }

    @Override // defpackage.lvb
    public final void a(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.q).setResultCode(i);
    }

    @Override // defpackage.jg5
    public final float b() {
        return 0.0f;
    }

    @Override // defpackage.lg
    public final void c(Object obj) {
        kg kgVar = (kg) obj;
        wq5 wq5Var = (wq5) this.q;
        tq5 tq5Var = (tq5) wq5Var.C.pollFirst();
        if (tq5Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = tq5Var.q;
        int i = tq5Var.t;
        iq5 iq5VarS = wq5Var.c.s(str);
        if (iq5VarS != null) {
            iq5VarS.D(i, kgVar.q, kgVar.t);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        ((CountDownLatch) this.q).countDown();
    }

    @Override // defpackage.am7
    public final boolean e() {
        return false;
    }

    @Override // defpackage.jg5
    public final float f(float f, long j) {
        return ((ef0) this.q).a(f).b(j / 1000000);
    }

    @Override // defpackage.lvb
    public final void g() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.kgc
    public final Object get() {
        return new vbe((vpe) ((igc) this.q).get());
    }

    @Override // defpackage.jg5
    public final float h(float f, float f2, long j) {
        return ((ef0) this.q).a(f2).a(j / 1000000) + f;
    }

    @Override // defpackage.am7
    public final int i(w04 w04Var, int i) {
        return 0;
    }

    @Override // defpackage.wgg
    public final String j() {
        return ((zgg) this.q).u;
    }

    @Override // defpackage.am7
    public final int k(w04 w04Var, int i) {
        return ((u2b) this.q).p;
    }

    @Override // defpackage.joa
    public final void l() {
        ((CountDownLatch) this.q).countDown();
    }

    @Override // defpackage.jg5
    public final long m(float f) {
        ef0 ef0Var = (ef0) this.q;
        float[] fArr = av.a;
        return ((long) (Math.exp(av.a(f, ef0Var.a * ef0Var.b) / 1.3582017421722412d) * 1000.0d)) * 1000000;
    }

    @Override // defpackage.wgg
    public final void n(vgg vggVar) {
        zgg zggVar = (zgg) this.q;
        int length = zggVar.w.length;
        for (int i = 1; i < length; i++) {
            int i2 = zggVar.w[i];
            if (i2 == 1) {
                vggVar.e(i, zggVar.x[i]);
            } else if (i2 == 2) {
                vggVar.h(zggVar.y[i], i);
            } else if (i2 == 3) {
                String str = zggVar.z[i];
                str.getClass();
                vggVar.o(i, str);
            } else if (i2 == 4) {
                byte[] bArr = zggVar.A[i];
                bArr.getClass();
                vggVar.f(i, bArr);
            } else if (i2 == 5) {
                vggVar.j(i);
            }
        }
    }

    @Override // defpackage.jg5
    public final float o(float f, float f2) {
        ef0 ef0Var = (ef0) this.q;
        float[] fArr = av.a;
        float f3 = ef0Var.a;
        float f4 = ef0Var.b;
        return (Math.signum(f2) * ((float) (Math.exp(1.7362676463664735d * av.a(f2, f3 * f4)) * f3 * f4))) + f;
    }

    @Override // defpackage.noa
    public final void p(Exception exc) {
        ((CountDownLatch) this.q).countDown();
    }

    public b5 r(int i) {
        return null;
    }

    public final String s(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            sa7 sa7Var = (sa7) this.q;
            rc7 rc7Var = new rc7(stringWriter, sa7Var.a, sa7Var.b, sa7Var.c, sa7Var.d);
            rc7Var.h(obj);
            rc7Var.j();
            rc7Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public b5 t(int i) {
        return null;
    }

    public final Object u(String str) {
        tdb tdbVar;
        Object obj;
        AtomicReference atomicReference = (AtomicReference) this.q;
        str.getClass();
        do {
            tdbVar = (tdb) atomicReference.get();
            obj = tdbVar.get(str);
        } while (!ee6.y(atomicReference, tdbVar, obj != null ? tdbVar.e(str).i(str, obj) : tdbVar));
        return obj;
    }

    public final synchronized y9b v(List list, Long l) {
        list.getClass();
        y9b y9bVar = (y9b) this.q;
        if (y9bVar != null) {
            boolean z = false;
            if (l != null) {
                if (y9bVar.b().a().getTime() <= l.longValue()) {
                    z = true;
                }
            }
            if (y9bVar.d() == cab.PURCHASE_INITIATED && ql2.E0(list, y9bVar.c().l()) && z) {
                y9b y9bVar2 = (y9b) this.q;
                this.q = null;
                return y9bVar2;
            }
        }
        return null;
    }

    public final void x() {
        ((kq5) this.q).x.K();
    }

    public final void y() {
        vkc vkcVar = (vkc) this.q;
        it6 it6Var = vkcVar.w;
        mkc mkcVar = new mkc(vkcVar, (byte) 1);
        it6Var.getClass();
        mkcVar.j(Boolean.FALSE);
        vkcVar.u.l(new mkc(vkcVar, (byte) 2), new jac((byte) 27));
    }

    public final void z(z23 z23Var, Thread thread, Throwable th) {
        ne3 ne3Var = (ne3) this.q;
        synchronized (ne3Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            ez1.M();
            try {
                try {
                    vvi.a(((eg3) ne3Var.e.t).b(new ke3(ne3Var, System.currentTimeMillis(), th, thread, z23Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    @Override // defpackage.k30
    public final fg5 get(int i) {
        return (fg5) this.q;
    }

    public ehd(w04 w04Var) {
        this.q = new ef0(r2g.a, w04Var);
    }

    public /* synthetic */ ehd(Object obj) {
        this.q = obj;
    }

    public void q(int i, b5 b5Var, String str, Bundle bundle) {
    }
}
