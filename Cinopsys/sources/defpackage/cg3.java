package defpackage;

import android.os.Build;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class cg3 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final byte f = 15;
    public static final yf3 g = new yf3();
    public static final xw h = new xw((byte) 2);
    public static final fe3 i = new fe3((byte) 2);
    public final AtomicInteger a = new AtomicInteger(0);
    public final lb5 b;
    public final z23 c;
    public final ge3 d;

    public cg3(lb5 lb5Var, z23 z23Var, ge3 ge3Var) {
        this.b = lb5Var;
        this.c = z23Var;
        this.d = ge3Var;
    }

    public static void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String f(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void g(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final rf3 a(String str, final ip0 ip0Var) {
        String str2 = ip0Var.b;
        return (Build.VERSION.SDK_INT < 37 || !(str2.equals("crash") || str2.equals("ndk-crash"))) ? ip0Var : (rf3) Optional.of(this.b.d(str, "profiling-manager-info")).filter(new zf3()).flatMap(new ag3()).map(new Function() { // from class: bg3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                af3 af3Var = (af3) obj;
                ip0 ip0Var2 = ip0Var;
                hp0 hp0VarA = ip0Var2.a();
                kp0 kp0Var = ip0Var2.c;
                jp0 jp0VarA = kp0Var.a();
                lp0 lp0Var = kp0Var.a;
                List list = lp0Var.a;
                np0 np0Var = lp0Var.b;
                ve3 ve3Var = lp0Var.c;
                op0 op0Var = lp0Var.e;
                List list2 = lp0Var.f;
                if (list2 != null) {
                    jp0VarA.a = new lp0(list, np0Var, ve3Var, af3Var, op0Var, list2);
                    hp0VarA.c = jp0VarA.a();
                    return hp0VarA.a();
                }
                StringBuilder sb = new StringBuilder();
                if (list2 == null) {
                    sb.append(" binaries");
                }
                ds.r(tb2.o("Missing required properties:", sb));
                return null;
            }
        }).orElse(ip0Var);
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        lb5 lb5Var = this.b;
        arrayList.addAll(lb5.i(((File) lb5Var.y).listFiles()));
        arrayList.addAll(lb5.i(((File) lb5Var.z).listFiles()));
        xw xwVar = h;
        Collections.sort(arrayList, xwVar);
        List listI = lb5.i(((File) lb5Var.x).listFiles());
        Collections.sort(listI, xwVar);
        arrayList.addAll(listI);
        return arrayList;
    }

    public final NavigableSet d() {
        return new TreeSet(lb5.i(((File) this.b.w).list())).descendingSet();
    }

    public final void e(rf3 rf3Var, String str, boolean z) {
        lb5 lb5Var = this.b;
        int i2 = this.c.e().a.a;
        g.getClass();
        try {
            g(lb5Var.d(str, lra.p("event", String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), yf3.a.s(rf3Var));
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e2);
        }
        fe3 fe3Var = new fe3((byte) 3);
        File file = new File((File) lb5Var.w, str);
        file.mkdirs();
        List<File> listI = lb5.i(file.listFiles(fe3Var));
        Collections.sort(listI, new xw((byte) 3));
        int size = listI.size();
        for (File file2 : listI) {
            if (size <= i2) {
                return;
            }
            lb5.g(file2);
            size--;
        }
    }
}
