package defpackage;

import java.util.Collections;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class r2a implements tfi {
    public final String a;
    public final hz3 b;
    public final xa5 c;
    public final ztk d;
    public le3 e;
    public int f;
    public short g;

    public r2a(String str, hz3 hz3Var, xa5 xa5Var, ztk ztkVar) {
        this.a = str;
        this.b = hz3Var;
        this.d = ztkVar;
        this.c = xa5Var;
    }

    @Override // defpackage.tfi
    public final g78 a() {
        ns9 ss9Var;
        zw3 zw3Var = new zw3(this, (byte) 2);
        Locale locale = Locale.ROOT;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new x7h(Executors.defaultThreadFactory(), "Scotty-Uploader-MultipartTransfer-%d", new AtomicLong(0L)));
        if (executorServiceNewSingleThreadExecutor instanceof ns9) {
            ss9Var = (ns9) executorServiceNewSingleThreadExecutor;
        } else {
            ss9Var = executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new ss9((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new ns9(executorServiceNewSingleThreadExecutor);
        }
        g78 g78VarC = ss9Var.c(zw3Var);
        ss9Var.q.shutdown();
        return g78VarC;
    }

    @Override // defpackage.tfi
    public final synchronized void b(c2i c2iVar, int i, int i2) {
        this.e = (le3) c2iVar;
        this.f = 1048576;
        this.g = (short) 1000;
    }

    @Override // defpackage.tfi
    public final long c() {
        return this.c.c0();
    }

    public final iv d() throws ufi {
        Future futureA;
        String strValueOf;
        synchronized (this) {
        }
        synchronized (this) {
        }
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        byte b = 0;
        for (int i = 0; i < 70; i++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyz".charAt(random.nextInt(36)));
        }
        String string = sb.toString();
        hz3 hz3Var = new hz3((byte) 1);
        hz3 hz3Var2 = new hz3((byte) 1);
        for (String str : Collections.unmodifiableSet(this.b.b.keySet())) {
            int length = str.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    strValueOf = str;
                    break;
                }
                char cCharAt = str.charAt(i2);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    char[] charArray = str.toCharArray();
                    while (i2 < length) {
                        char c = charArray[i2];
                        if (c >= 'A' && c <= 'Z') {
                            charArray[i2] = (char) (c ^ ' ');
                        }
                        i2++;
                    }
                    strValueOf = String.valueOf(charArray);
                    break;
                }
                i2++;
            }
            boolean zStartsWith = strValueOf.startsWith("content-");
            hz3 hz3Var3 = this.b;
            if (zStartsWith) {
                hz3Var.c(str, hz3Var3.b(str));
            } else {
                hz3Var2.c(str, hz3Var3.b(str));
            }
        }
        j2a j2aVar = new j2a(string, hz3Var, this.c);
        hz3Var2.c("X-Goog-Upload-Protocol", "multipart");
        hz3Var2.c("Content-Type", "multipart/related; boundary=".concat(string));
        cr6 cr6VarT = this.d.t(this.a, "POST", hz3Var2, j2aVar);
        if (this.e != null) {
            synchronized (this) {
                cr6VarT.b(new q2a(this, this.e, b), this.f, this.g);
            }
        }
        synchronized (this) {
            futureA = cr6VarT.a();
        }
        try {
            vfi vfiVar = (vfi) ((FutureTask) futureA).get();
            ufi ufiVar = vfiVar.a;
            if (ufiVar != null) {
                if (ufiVar.q != 2) {
                    throw ufiVar;
                }
                synchronized (this) {
                }
            }
            return vfiVar.b;
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(bjb.p("Unexpected error occurred: ", e.getMessage()));
        }
    }
}
