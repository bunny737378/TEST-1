package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class p23 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Serializable h;
    public Object i;

    public p23(AssetManager assetManager, Executor executor, lvb lvbVar, String str, File file) {
        byte[] bArr;
        this.a = false;
        this.b = assetManager;
        this.c = executor;
        this.d = lvbVar;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 24:
                case 25:
                    bArr = d77.y0;
                    break;
                case 26:
                    bArr = d77.x0;
                    break;
                case 27:
                    bArr = d77.w0;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = d77.v0;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = d77.u0;
        }
        this.e = bArr;
    }

    public final void a(int i, long j) {
        if (i == 0) {
            f(new te5("Unable to fetch the latest version of the template.", 4));
        } else {
            ((ScheduledExecutorService) this.g).schedule(new o23(this, i, j), ((Random) this.h).nextInt(4), TimeUnit.SECONDS);
        }
    }

    public final boolean b() {
        File file = (File) this.f;
        if (((byte[]) this.e) == null) {
            h(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    h(4, null);
                    return false;
                }
            } catch (IOException unused) {
                h(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            h(4, null);
            return false;
        }
        this.a = true;
        return true;
    }

    public final void c(InputStream inputStream) throws IOException {
        boolean zIsEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        String strConcat = "";
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            strConcat = strConcat.concat(line);
            if (line.contains("}")) {
                int iIndexOf = strConcat.indexOf(123);
                int iLastIndexOf = strConcat.lastIndexOf(125);
                strConcat = (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : strConcat.substring(iIndexOf, iLastIndexOf + 1);
                if (strConcat.isEmpty()) {
                    continue;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(strConcat);
                        if (!jSONObject.has("featureDisabled") || !jSONObject.getBoolean("featureDisabled")) {
                            synchronized (this) {
                                zIsEmpty = ((CopyOnWriteArraySet) this.b).isEmpty();
                            }
                            if (zIsEmpty) {
                                break;
                            }
                            if (jSONObject.has("latestTemplateVersionNumber")) {
                                long j = ((g33) ((z23) this.d).g).a.getLong("last_template_version", 0L);
                                long j2 = jSONObject.getLong("latestTemplateVersionNumber");
                                if (j2 > j) {
                                    a(3, j2);
                                }
                            }
                            if (jSONObject.has("retryIntervalSeconds")) {
                                k(jSONObject.getInt("retryIntervalSeconds"));
                            }
                            strConcat = "";
                        } else {
                            ((d33) this.f).b(new te5("The server is temporarily unavailable. Try again in a few minutes.", 5));
                            break;
                        }
                    } catch (JSONException e) {
                        f(new pe5(e.getCause()));
                        Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e);
                    }
                }
            }
        }
        bufferedReader.close();
    }

    public final void d() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.c;
        if (httpURLConnection != null) {
            InputStream inputStream = null;
            try {
                try {
                    try {
                        inputStream = httpURLConnection.getInputStream();
                        c(inputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (IOException e) {
                        if (!this.a) {
                            Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e);
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    }
                } catch (IOException e2) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e2);
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e3) {
                        Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e3);
                    }
                }
                throw th;
            }
        }
    }

    public final FileInputStream e(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((lvb) this.d).g();
            return null;
        }
    }

    public final synchronized void f(qe5 qe5Var) {
        Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
        while (it.hasNext()) {
            ((l33) it.next()).b(qe5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [a64[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.Serializable] */
    public final p23 g() {
        FileInputStream fileInputStreamE;
        ?? r9;
        int i;
        AssetManager assetManager = (AssetManager) this.b;
        lvb lvbVar = (lvb) this.d;
        p23 p23Var = null;
        if (!this.a) {
            ds.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return null;
        }
        byte[] bArr = (byte[]) this.e;
        if (bArr != null) {
            try {
                fileInputStreamE = e(assetManager, "dexopt/baseline.prof");
            } catch (FileNotFoundException e) {
                lvbVar.a(6, e);
                fileInputStreamE = null;
            } catch (IOException e2) {
                lvbVar.a(7, e2);
                fileInputStreamE = null;
            }
            try {
                if (fileInputStreamE != null) {
                    try {
                        if (!Arrays.equals(f81.c0, jz1.M(fileInputStreamE, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        a64[] a64VarArrT = f81.t(fileInputStreamE, jz1.M(fileInputStreamE, 4), (String) this.g);
                        try {
                            fileInputStreamE.close();
                            r9 = a64VarArrT;
                        } catch (IOException e3) {
                            lvbVar.a(7, e3);
                            r9 = a64VarArrT;
                        }
                        this.h = r9;
                    } catch (IOException e4) {
                        lvbVar.a(7, e4);
                        try {
                            fileInputStreamE.close();
                        } catch (IOException e5) {
                            lvbVar.a(7, e5);
                        }
                        r9 = 0;
                    } catch (IllegalStateException e6) {
                        lvbVar.a(8, e6);
                        fileInputStreamE.close();
                        r9 = 0;
                    }
                }
                a64[] a64VarArr = (a64[]) this.h;
                if (a64VarArr != null && ((i = Build.VERSION.SDK_INT) >= 31 || i == 24 || i == 25)) {
                    try {
                        FileInputStream fileInputStreamE2 = e(assetManager, "dexopt/baseline.profm");
                        if (fileInputStreamE2 != null) {
                            try {
                                if (!Arrays.equals(f81.d0, jz1.M(fileInputStreamE2, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                this.h = f81.q(fileInputStreamE2, jz1.M(fileInputStreamE2, 4), bArr, a64VarArr);
                                fileInputStreamE2.close();
                                p23Var = this;
                            } catch (Throwable th) {
                                try {
                                    fileInputStreamE2.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } else if (fileInputStreamE2 != null) {
                            fileInputStreamE2.close();
                        }
                    } catch (FileNotFoundException e7) {
                        lvbVar.a(9, e7);
                    } catch (IOException e8) {
                        lvbVar.a(7, e8);
                    } catch (IllegalStateException e9) {
                        this.h = null;
                        lvbVar.a(8, e9);
                    }
                    if (p23Var != null) {
                        return p23Var;
                    }
                }
            } catch (Throwable th3) {
                try {
                    fileInputStreamE.close();
                } catch (IOException e10) {
                    lvbVar.a(7, e10);
                }
                throw th3;
            }
        }
        return this;
    }

    public final void h(int i, Serializable serializable) {
        ((Executor) this.c).execute(new y54(this, i, serializable, (byte) 0));
    }

    public final void i(boolean z) {
        this.a = z;
    }

    public final void j() {
        lvb lvbVar = (lvb) this.d;
        a64[] a64VarArr = (a64[]) this.h;
        byte[] bArr = (byte[]) this.e;
        if (a64VarArr == null || bArr == null) {
            return;
        }
        if (!this.a) {
            ds.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(f81.c0);
                byteArrayOutputStream.write(bArr);
                if (f81.w(byteArrayOutputStream, bArr, a64VarArr)) {
                    this.i = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.h = null;
                } else {
                    lvbVar.a(5, null);
                    this.h = null;
                    byteArrayOutputStream.close();
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            lvbVar.a(7, e);
        } catch (IllegalStateException e2) {
            lvbVar.a(8, e2);
        }
    }

    public final synchronized void k(int i) {
        Date date = new Date(new Date(System.currentTimeMillis()).getTime() + (((long) i) * 1000));
        g33 g33Var = (g33) this.i;
        synchronized (g33Var.d) {
            try {
                g33Var.a.edit().putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean l() {
        byte[] bArr = (byte[]) this.i;
        if (bArr != null) {
            if (!this.a) {
                ds.r("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                return false;
            }
            try {
                try {
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream((File) this.f);
                            try {
                                FileChannel channel = fileOutputStream.getChannel();
                                try {
                                    FileLock fileLockTryLock = channel.tryLock();
                                    if (fileLockTryLock != null) {
                                        try {
                                            if (fileLockTryLock.isValid()) {
                                                byte[] bArr2 = new byte[512];
                                                while (true) {
                                                    int i = byteArrayInputStream.read(bArr2);
                                                    if (i <= 0) {
                                                        h(1, null);
                                                        fileLockTryLock.close();
                                                        channel.close();
                                                        fileOutputStream.close();
                                                        byteArrayInputStream.close();
                                                        this.i = null;
                                                        this.h = null;
                                                        return true;
                                                    }
                                                    fileOutputStream.write(bArr2, 0, i);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            if (fileLockTryLock != null) {
                                                try {
                                                    fileLockTryLock.close();
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                } catch (Throwable th3) {
                                    if (channel != null) {
                                        try {
                                            channel.close();
                                        } catch (Throwable th4) {
                                            th3.addSuppressed(th4);
                                        }
                                    }
                                    throw th3;
                                }
                            } catch (Throwable th5) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                                throw th5;
                            }
                        } catch (Throwable th7) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th8) {
                                th7.addSuppressed(th8);
                            }
                            throw th7;
                        }
                    } catch (Throwable th9) {
                        this.i = null;
                        this.h = null;
                        throw th9;
                    }
                } catch (IOException e) {
                    h(7, e);
                    this.i = null;
                    this.h = null;
                    return false;
                }
            } catch (FileNotFoundException e2) {
                h(6, e2);
                this.i = null;
                this.h = null;
                return false;
            }
        }
        return false;
    }

    public p23(HttpURLConnection httpURLConnection, z23 z23Var, s23 s23Var, CopyOnWriteArraySet copyOnWriteArraySet, d33 d33Var, ScheduledExecutorService scheduledExecutorService, g33 g33Var) {
        this.c = httpURLConnection;
        this.d = z23Var;
        this.e = s23Var;
        this.b = copyOnWriteArraySet;
        this.f = d33Var;
        this.g = scheduledExecutorService;
        this.h = new Random();
        this.a = false;
        this.i = g33Var;
    }
}
