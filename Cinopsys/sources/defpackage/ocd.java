package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final class ocd {
    public final Context a;
    public final lb5 b;
    public final ArrayList c;
    public final ReentrantLock d = new ReentrantLock(false);

    public ocd(Context context, lb5 lb5Var) {
        Collection arrayList;
        this.a = context;
        this.b = lb5Var;
        if (Build.VERSION.SDK_INT < 37) {
            this.c = new ArrayList();
            return;
        }
        File fileC = lb5Var.c("out-of-band-uploads");
        if (fileC.exists()) {
            try {
                Stream<String> streamLines = Files.lines(fileC.toPath());
                try {
                    arrayList = (List) streamLines.map(new t17((byte) 2)).flatMap(new t17((byte) 3)).collect(Collectors.toList());
                    streamLines.close();
                } catch (Throwable th) {
                    if (streamLines != null) {
                        try {
                            streamLines.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException unused) {
                Log.e("FirebaseCrashlytics", "Unable to read in-progress upload file", null);
                arrayList = new ArrayList();
            }
        } else {
            arrayList = new ArrayList();
        }
        this.c = new ArrayList(arrayList);
    }

    public static boolean b(lb5 lb5Var, ArrayList arrayList) {
        boolean zCreateNewFile;
        File fileC = lb5Var.c("out-of-band-uploads");
        try {
            if (!fileC.exists()) {
                try {
                    zCreateNewFile = lb5Var.c("out-of-band-uploads").createNewFile();
                } catch (IOException unused) {
                    Log.e("FirebaseCrashlytics", "Unable to create the in progress upload metadata file!", null);
                    zCreateNewFile = false;
                }
                if (!zCreateNewFile) {
                    return false;
                }
            }
            Files.write(fileC.toPath(), ((String) arrayList.stream().map(new t17((byte) 1)).collect(Collectors.joining("\n"))).getBytes(), new OpenOption[0]);
            return true;
        } catch (IOException unused2) {
            Log.e("FirebaseCrashlytics", "Unable to flush the in progress upload metadata file!", null);
            return false;
        }
    }

    public final void a(final int i, final String str, final String str2) {
        if (Build.VERSION.SDK_INT >= 37) {
            String processName = Application.getProcessName();
            Context context = this.a;
            String str3 = context.getApplicationInfo().processName;
            if (str3 != null ? processName.equals(str3) : processName.equals(context.getPackageName())) {
                ((Boolean) f(new Supplier() { // from class: kcd
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        String str4 = str;
                        return this.a.d(i, str2, str4);
                    }
                })).getClass();
            }
        }
    }

    public final Optional c() {
        if (Build.VERSION.SDK_INT >= 37) {
            String processName = Application.getProcessName();
            Context context = this.a;
            String str = context.getApplicationInfo().processName;
            if (str != null ? processName.equals(str) : processName.equals(context.getPackageName())) {
                return (Optional) f(new Supplier() { // from class: lcd
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.a.e();
                    }
                });
            }
        }
        return Optional.empty();
    }

    public final Boolean d(int i, String str, String str2) {
        ArrayList arrayList = this.c;
        if (!arrayList.stream().noneMatch(new gcd(str, (byte) 2))) {
            return Boolean.FALSE;
        }
        ncd ncdVar = new ncd(i, str2, str);
        if (arrayList.size() > 10) {
            Optional optionalFindFirst = arrayList.reversed().stream().filter(new icd((byte) 1)).findFirst();
            if (!optionalFindFirst.isPresent()) {
                optionalFindFirst = arrayList.reversed().stream().filter(new icd((byte) 0)).findFirst();
                Objects.requireNonNull(optionalFindFirst);
            }
            optionalFindFirst.ifPresent(new je3(arrayList, (byte) 1));
        }
        arrayList.add(0, ncdVar);
        if (b(this.b, arrayList)) {
            return Boolean.TRUE;
        }
        Log.e("FirebaseCrashlytics", "Unable to add a new in progress upload and flush", null);
        arrayList.remove(ncdVar);
        return Boolean.FALSE;
    }

    public final Optional e() {
        ArrayList arrayList = this.c;
        Optional optionalFindFirst = arrayList.reversed().stream().filter(new icd((byte) 0)).findFirst();
        if (optionalFindFirst.isPresent()) {
            return optionalFindFirst;
        }
        Optional optionalEmpty = arrayList.isEmpty() ? Optional.empty() : Optional.of((ncd) arrayList.getLast());
        Objects.requireNonNull(optionalEmpty);
        return optionalEmpty;
    }

    public final Object f(Supplier supplier) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return supplier.get();
        } finally {
            reentrantLock.unlock();
        }
    }
}
