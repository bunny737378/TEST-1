package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class un5 {
    public static final ch8 a = new ch8(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final rrf d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new iad());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new rrf(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((on5) list.get(i2)).g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[EDGE_INSN: B:21:0x0040->B:26:0x004a BREAK  A[LOOP:0: B:17:0x0036->B:23:0x0044]] */
    public static tn5 b(String str, Context context, List list, int i) {
        tn5 tn5Var;
        int i2;
        Typeface typefaceY;
        ch8 ch8Var = a;
        Trace.beginSection("getFontSync");
        try {
            Typeface typeface = (Typeface) ch8Var.c(str);
            if (typeface != null) {
                tn5Var = new tn5(typeface);
            } else {
                try {
                    b13 b13VarA = nn5.a(context, list);
                    List list2 = (List) b13VarA.b;
                    boolean z = b13VarA.a;
                    if (!z) {
                        to5[] to5VarArr = (to5[]) list2.get(0);
                        if (to5VarArr == null || to5VarArr.length == 0) {
                            i2 = 1;
                        } else {
                            int length = to5VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length) {
                                    i2 = 0;
                                    break;
                                }
                                int i4 = to5VarArr[i3].f;
                                if (i4 != 0) {
                                    if (i4 >= 0) {
                                        i2 = i4;
                                        break;
                                    }
                                    i2 = -3;
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        if (!z) {
                            i2 = -3;
                            break;
                        }
                        i2 = -2;
                    }
                    if (i2 != 0) {
                        tn5Var = new tn5(i2);
                    } else {
                        if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                            to5[] to5VarArr2 = (to5[]) list2.get(0);
                            s06 s06Var = gki.a;
                            Trace.beginSection("TypefaceCompat.createFromFontInfo");
                            try {
                                typefaceY = gki.a.y(context, to5VarArr2, i);
                                Trace.endSection();
                            } finally {
                                Trace.endSection();
                            }
                        } else {
                            s06 s06Var2 = gki.a;
                            Trace.beginSection("TypefaceCompat.createFromFontInfoWithFallback");
                            try {
                                typefaceY = gki.a.z(context, list2, i);
                                Trace.endSection();
                            } finally {
                                Trace.endSection();
                            }
                        }
                        if (typefaceY != null) {
                            ch8Var.d(str, typefaceY);
                            tn5Var = new tn5(typefaceY);
                        } else {
                            tn5Var = new tn5(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    tn5Var = new tn5(-1);
                }
            }
            return tn5Var;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static Typeface c(Context context, List list, int i, oj8 oj8Var) {
        String strA = a(i, list);
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            ((g76) oj8Var.u).execute(new zwk(oj8Var.t, (Object) typeface, (byte) 5));
            return typeface;
        }
        sn5 sn5Var = new sn5(oj8Var, (byte) 0);
        synchronized (c) {
            rrf rrfVar = d;
            ArrayList arrayList = (ArrayList) rrfVar.get(strA);
            if (arrayList != null) {
                arrayList.add(sn5Var);
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(sn5Var);
            rrfVar.put(strA, arrayList2);
            rn5 rn5Var = new rn5(strA, context, list, i, (byte) 1);
            ThreadPoolExecutor threadPoolExecutor = b;
            sn5 sn5Var2 = new sn5(strA, (byte) 1);
            Handler handler = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
            y9d y9dVar = new y9d();
            y9dVar.t = rn5Var;
            y9dVar.u = sn5Var2;
            y9dVar.v = handler;
            threadPoolExecutor.execute(y9dVar);
            return null;
        }
    }

    public static Typeface d(Context context, on5 on5Var, oj8 oj8Var, int i, int i2) {
        z8a z8aVar = (z8a) oj8Var.t;
        g76 g76Var = (g76) oj8Var.u;
        ArrayList arrayList = new ArrayList(1);
        byte b2 = 0;
        Object obj = new Object[]{on5Var}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        String strA = a(i, Collections.unmodifiableList(arrayList));
        Typeface typeface = (Typeface) a.c(strA);
        if (typeface != null) {
            g76Var.execute(new zwk((Object) z8aVar, (Object) typeface, (byte) 5));
            return typeface;
        }
        if (i2 == -1) {
            ArrayList arrayList2 = new ArrayList(1);
            Object obj2 = new Object[]{on5Var}[0];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
            tn5 tn5VarB = b(strA, context, Collections.unmodifiableList(arrayList2), i);
            oj8Var.E0(tn5VarB);
            return tn5VarB.a;
        }
        try {
            try {
                try {
                    tn5 tn5Var = (tn5) b.submit(new rn5(strA, context, on5Var, i, (byte) 0)).get(i2, TimeUnit.MILLISECONDS);
                    oj8Var.E0(tn5Var);
                    return tn5Var.a;
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }
            } catch (InterruptedException e2) {
                throw e2;
            } catch (TimeoutException unused) {
                throw new InterruptedException("timeout");
            }
        } catch (InterruptedException unused2) {
            g76Var.execute(new px1(z8aVar, -3, b2));
            return null;
        }
    }
}
