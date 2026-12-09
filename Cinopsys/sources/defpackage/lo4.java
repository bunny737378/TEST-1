package defpackage;

import android.content.Context;
import android.util.Log;
import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class lo4 implements ho4, vfg {
    public final Context q;

    public lo4(Context context) {
        this.q = context.getApplicationContext();
    }

    public static void c(File file) {
        file.delete();
        new File(file.getParentFile(), bjb.D(file.getName(), "-wal")).delete();
        new File(file.getParentFile(), bjb.D(file.getName(), "-shm")).delete();
        new File(file.getParentFile(), bjb.D(file.getName(), "-journal")).delete();
    }

    public static long d(File file) {
        return new File(file.getParentFile(), bjb.D(file.getName(), "-journal")).length() + new File(file.getParentFile(), bjb.D(file.getName(), "-wal")).length() + file.length();
    }

    public static void i(File file, File file2) {
        if (file.renameTo(file2)) {
            return;
        }
        throw new IllegalStateException(("Failed to rename " + file.getAbsolutePath() + " -> " + file2.getAbsolutePath()).toString());
    }

    public static void j(File file, File file2, String str) {
        File file3 = new File(file.getParentFile(), bjb.D(file.getName(), str));
        File file4 = new File(file2.getParentFile(), bjb.D(file2.getName(), str));
        if (file3.exists()) {
            if (file4.exists()) {
                file4.delete();
            }
            i(file3, file4);
        }
    }

    @Override // defpackage.ho4
    public final void a(yy1 yy1Var) {
        e23 e23Var = new e23("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), e23Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new dy1(this, yy1Var, threadPoolExecutor, (byte) 2));
    }

    public final void b(String str, String str2) throws IOException {
        File fileE = e(str);
        File parentFile = fileE.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(fileE, true);
        try {
            byte[] bytes = str2.getBytes(g52.a);
            bytes.getClass();
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public final File e(String str) {
        File filesDir = this.q.getFilesDir();
        filesDir.getClass();
        return new File(filesDir, str);
    }

    public final void f(String str, gt5 gt5Var) throws IOException {
        u65 u65Var = new u65(gt5Var, (byte) 2);
        try {
            FileInputStream fileInputStream = new FileInputStream(e(str));
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        u65Var.j(bufferedReader);
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            nal.g(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        nal.g(inputStreamReader, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    nal.g(fileInputStream, th5);
                    throw th6;
                }
            }
        } catch (FileNotFoundException unused) {
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "FileHelper: file not found when trying to read: " + str + ". Treating as empty.");
            }
        }
    }

    public final void g(String str, int i, pz4 pz4Var) {
        try {
            StringBuilder sb = new StringBuilder();
            f(str, new ra(i, (Object) sb, (byte) 4));
            e(str).delete();
            b(str, sb.toString());
        } catch (FileNotFoundException e) {
            pz4Var.j(e);
            Log.e("[Purchases] - ERROR", "FileHelper: file not found when trying to remove first lines from file: " + str + ". Ignoring.", e);
        } catch (Throwable th) {
            pz4Var.j(th);
            Log.e("[Purchases] - ERROR", "FileHelper: error removing first lines from file: " + str + ". Ignoring.", th);
            throw th;
        }
    }

    @Override // defpackage.vfg
    public final /* synthetic */ Object get() {
        Object obj = fbl.a;
        return ual.i0(this.q);
    }

    public final void h() {
        Context context = this.q;
        File databasePath = context.getDatabasePath("cinopsys_db");
        String str = CinopsysDatabase.j;
        File databasePath2 = context.getDatabasePath(str);
        if (!databasePath.exists()) {
            Log.i("LegacyDatabaseRenamer", "No legacy DB to rename");
            return;
        }
        if (!databasePath2.exists()) {
            j(databasePath, databasePath2, "-wal");
            j(databasePath, databasePath2, "-shm");
            j(databasePath, databasePath2, "-journal");
            i(databasePath, databasePath2);
            if (!databasePath2.exists()) {
                w46.h(bjb.p("Rename reported success but target file does not exist: ", databasePath2.getAbsolutePath()));
                return;
            }
            Log.i("LegacyDatabaseRenamer", "Renamed cinopsys_db -> " + str);
            return;
        }
        if (d(databasePath) < d(databasePath2)) {
            Log.w("LegacyDatabaseRenamer", "Both DBs exist; target is larger — deleting stale legacy");
            c(databasePath);
            return;
        }
        Log.w("LegacyDatabaseRenamer", "Both DBs exist; legacy is larger — replacing target with legacy");
        c(databasePath2);
        j(databasePath, databasePath2, "-wal");
        j(databasePath, databasePath2, "-shm");
        j(databasePath, databasePath2, "-journal");
        i(databasePath, databasePath2);
        if (databasePath2.exists()) {
            return;
        }
        ds.r("Replacement rename reported success but target does not exist");
    }

    public /* synthetic */ lo4(Context context, boolean z) {
        this.q = context;
    }
}
