package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class lb5 implements kgc, igc {
    public final /* synthetic */ byte q;
    public Object t;
    public final Object u;
    public final Object v;
    public final Object w;
    public final Object x;
    public Object y;
    public final Object z;

    public lb5(Context context) {
        String string;
        this.q = (byte) 0;
        String str = ((tp0) ksb.a.b(context)).a;
        this.t = str;
        File filesDir = context.getFilesDir();
        this.u = filesDir;
        if (str.isEmpty()) {
            string = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            sb.append(str.length() > 40 ? iv2.j(str) : str.replaceAll("[^a-zA-Z0-9.]", "_"));
            string = sb.toString();
        }
        File file = new File(filesDir, string);
        f(file);
        this.v = file;
        File file2 = new File(file, "open-sessions");
        f(file2);
        this.w = file2;
        File file3 = new File(file, "reports");
        f(file3);
        this.x = file3;
        File file4 = new File(file, "priority-reports");
        f(file4);
        this.y = file4;
        File file5 = new File(file, "native-reports");
        f(file5);
        this.z = file5;
    }

    public static synchronized void f(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            file.delete();
        }
        if (!file.mkdirs()) {
            Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
        }
    }

    public static boolean g(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                g(file2);
            }
        }
        return file.delete();
    }

    public static List i(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public final void a(gt5 gt5Var, gt5 gt5Var2, String str) {
        ltb ltbVarA0;
        str.getClass();
        synchronized (this) {
            boolean zContainsKey = ((LinkedHashMap) this.z).containsKey(str);
            Collection collection = (List) ((LinkedHashMap) this.z).get(str);
            if (collection == null) {
                collection = mp4.q;
            }
            ((LinkedHashMap) this.z).put(str, ql2.f1(collection, bn1.N(new k3b(gt5Var, gt5Var2))));
            byte b = 1;
            if (zContainsKey) {
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d("[Purchases] - " + se8Var.name(), String.format("Already calculating offline customer info for %s.", Arrays.copyOf(new Object[]{str}, 1)));
                }
                return;
            }
            ai2 ai2Var = (ai2) this.u;
            wla wlaVar = new wla(this, str, (byte) 0);
            wla wlaVar2 = new wla(this, str, b);
            ai2 ai2Var2 = (ai2) ai2Var.t;
            mf mfVar = new mf((Object) ai2Var, (Object) wlaVar2, (Object) str, (Object) wlaVar, (byte) 24);
            fu6 fu6Var = new fu6((Object) ai2Var, (Object) wlaVar2, (byte) 25);
            u54 u54Var = (u54) ai2Var2.t;
            synchronized (u54Var) {
                ltbVarA0 = null;
                String string = u54Var.a.getString((String) u54Var.m.getValue(), null);
                if (string != null) {
                    try {
                        ltbVarA0 = aab.a0(new JSONObject(string), true);
                    } catch (JSONException e) {
                        Log.e("[Purchases] - ERROR", String.format("Error parsing cached product entitlement mapping: %s", Arrays.copyOf(new Object[]{string}, 1)), e);
                        u54Var.a.edit().remove((String) u54Var.m.getValue()).apply();
                    }
                }
            }
            if (ltbVarA0 == null) {
                fu6Var.j(new ujc(wjc.CustomerInfoError, "Product entitlement mapping is required for offline entitlements. Skipping offline customer info calculation."));
            } else {
                ((vg1) ai2Var2.u).p(new qxb((Object) ai2Var2, (Object) mfVar, (Object) ltbVarA0, (byte) 3), fu6Var, str);
            }
        }
    }

    public final void b(String str) {
        File file = new File((File) this.u, str);
        if (file.exists() && g(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public final File c(String str) {
        return new File((File) this.v, str);
    }

    public final File d(String str, String str2) {
        File file = new File((File) this.w, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public final boolean e() {
        k90 k90Var = (k90) this.w;
        return (!k90Var.k || k90Var.f.t || k90Var.c == kag.TEST_STORE) ? false : true;
    }

    @Override // defpackage.kgc
    public final Object get() {
        byte b = this.q;
        Object obj = this.z;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 1:
                return new je5((nd5) ((le5) this.t).get(), (hgc) ((vgl) obj5).get(), (wd5) ((p26) obj4).get(), (hgc) ((le5) obj3).get(), (RemoteConfigManager) ((bg2) obj2).get(), (f33) ((jy1) this.y).get(), (SessionManager) ((hi2) obj).get());
            default:
                return new vpe((xbe) ((igc) this.t).get(), (tae) ((igc) obj5).get(), (sae) ((igc) obj4).get(), (sah) ((igc) obj3).get(), (eo3) ((igc) obj2).get(), (hsb) ((igc) this.y).get(), (yb3) ((w25) obj).q);
        }
    }

    public final synchronized void h() {
        if (((pl3) this.y) != null) {
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d("[Purchases] - " + se8Var.name(), "Resetting offline customer info cache.");
            }
            this.y = null;
        }
    }

    public final void j(String str) {
        bc4 bc4Var = (bc4) this.x;
        synchronized (bc4Var) {
            if (((ce7) ((AtomicMarkableReference) bc4Var.c).getReference()).b(str)) {
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) bc4Var.c;
                atomicMarkableReference.set((ce7) atomicMarkableReference.getReference(), true);
                n0 n0Var = new n0(bc4Var, (byte) 16);
                AtomicReference atomicReference = (AtomicReference) bc4Var.b;
                while (!atomicReference.compareAndSet(null, n0Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                ((eg3) ((ai2) ((lb5) bc4Var.d).v).u).a(n0Var);
            }
        }
    }

    public lb5(vv0 vv0Var, ai2 ai2Var, u54 u54Var, k90 k90Var, m64 m64Var) {
        this.q = (byte) 2;
        this.t = vv0Var;
        this.u = ai2Var;
        this.v = u54Var;
        this.w = k90Var;
        this.x = m64Var;
        this.z = new LinkedHashMap();
    }

    public /* synthetic */ lb5(kgc kgcVar, kgc kgcVar2, kgc kgcVar3, kgc kgcVar4, kgc kgcVar5, kgc kgcVar6, kgc kgcVar7, byte b) {
        this.q = b;
        this.t = kgcVar;
        this.u = kgcVar2;
        this.v = kgcVar3;
        this.w = kgcVar4;
        this.x = kgcVar5;
        this.y = kgcVar6;
        this.z = kgcVar7;
    }

    public lb5(String str, lb5 lb5Var, ai2 ai2Var) {
        this.q = (byte) 4;
        this.w = new bc4(this, false);
        this.x = new bc4(this, true);
        this.y = new wx6();
        this.z = new AtomicMarkableReference(null, false);
        this.t = str;
        this.u = new jl9(lb5Var);
        this.v = ai2Var;
    }
}
