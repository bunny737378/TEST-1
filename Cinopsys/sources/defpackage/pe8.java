package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.google.firebase.perf.metrics.Trace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class pe8 implements gi2, kfg, igc {
    public static final bg2 u = new bg2(17);
    public Object q;
    public Object t;

    public pe8(byte b) {
        switch (b) {
            case 17:
                this.q = xm3.z;
                this.t = o5g.a(0L);
                break;
            case 24:
                this.q = new LinkedHashMap();
                this.t = new LinkedHashMap();
                break;
            case 29:
                this.q = tl8.B(new rma(9205357640488583168L));
                this.t = tl8.B(new rma(9205357640488583168L));
                break;
            default:
                this.q = new v4a();
                this.t = new LinkedHashMap();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static pe8 a(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new pe8(channel, fileLockLock);
                } catch (IOException e) {
                    e = e;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e2) {
                    e = e2;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e3) {
                    e = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e4) {
                e = e4;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e5) {
            e = e5;
            channel = null;
            fileLockLock = null;
        }
    }

    public static void g(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!xcg.K0(message, "unique", true) && !xcg.K0(message, "2067", false) && !xcg.K0(message, "1555", false)) {
            throw sQLException;
        }
    }

    public static ss7 x(kv6 kv6Var) {
        gi2 gi2Var = kv6Var.c;
        Object context = gi2Var instanceof l0j ? ((l0j) gi2Var).getView().getContext() : kv6Var.a;
        while (!(context instanceof ns7)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return ((ns7) context).h();
    }

    public static boolean z(kv6 kv6Var, Bitmap.Config config) {
        if (!p37.i(config)) {
            return true;
        }
        if (!((Boolean) leg.p0(kv6Var, ov6.g)).booleanValue()) {
            return false;
        }
        gi2 gi2Var = kv6Var.c;
        if (!(gi2Var instanceof l0j)) {
            return true;
        }
        View view = ((l0j) gi2Var).getView();
        return !view.isAttachedToWindow() || view.isHardwareAccelerated();
    }

    public final void A() throws IOException {
        String str = (String) this.q;
        if (((FileChannel) this.t) == null) {
            try {
                File file = new File(str);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                this.t = channel;
                if (channel != null) {
                    channel.lock();
                }
            } catch (Throwable th) {
                FileChannel fileChannel = (FileChannel) this.t;
                if (fileChannel != null) {
                    fileChannel.close();
                }
                this.t = null;
                throw new IllegalStateException(lra.p("Unable to lock file: '", str, "'."), th);
            }
        }
    }

    public final void B(int i, Bundle bundle) {
        Locale locale = Locale.US;
        String str = "Analytics listener received message. ID: " + i + ", Extras: " + bundle;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            iq iqVar = "clx".equals(bundle2.getString("_o")) ? (ai2) this.q : (p26) this.t;
            if (iqVar != null) {
                iqVar.i(string, bundle2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc  */
    public final yra C(kv6 kv6Var, wsf wsfVar) {
        Context context;
        wsf wsfVar2;
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap;
        Context context2 = kv6Var.a;
        vnd vndVar = kv6Var.n;
        bpb bpbVar = kv6Var.o;
        mb5 mb5Var = kv6Var.e;
        ru1 ru1Var = kv6Var.i;
        ru1 ru1Var2 = kv6Var.j;
        ru1 ru1Var3 = kv6Var.k;
        w25 w25Var = ov6.b;
        Bitmap.Config config = (Bitmap.Config) leg.p0(kv6Var, w25Var);
        w25 w25Var2 = ov6.h;
        boolean zBooleanValue = ((Boolean) leg.p0(kv6Var, w25Var2)).booleanValue();
        w25 w25Var3 = mv6.a;
        boolean z3 = ((List) leg.p0(kv6Var, w25Var3)).isEmpty() || ze0.v0(ewi.a, (Bitmap.Config) leg.p0(kv6Var, w25Var));
        if (p37.i((Bitmap.Config) leg.p0(kv6Var, w25Var))) {
            if (z(kv6Var, (Bitmap.Config) leg.p0(kv6Var, w25Var))) {
                context = context2;
                wsfVar2 = wsfVar;
                if (((o76) this.t).f(wsfVar2)) {
                }
                if (z3 || !z) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (zBooleanValue || !((List) leg.p0(kv6Var, w25Var3)).isEmpty() || config == Bitmap.Config.ALPHA_8) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                linkedHashMap = new LinkedHashMap(jk8.W(kv6Var.r.e.a, kv6Var.p.a));
                if (config != ((Bitmap.Config) leg.p0(kv6Var, w25Var))) {
                    if (config != null) {
                        linkedHashMap.put(w25Var, config);
                    } else {
                        linkedHashMap.remove(w25Var);
                    }
                }
                if (z2 != ((Boolean) leg.p0(kv6Var, w25Var2)).booleanValue()) {
                    linkedHashMap.put(w25Var2, Boolean.valueOf(z2));
                }
                return new yra(context, wsfVar2, vndVar, bpbVar, mb5Var, ru1Var, ru1Var2, ru1Var3, new x25(i53.Q(linkedHashMap)));
            }
            context = context2;
            wsfVar2 = wsfVar;
            z = false;
            if (z3) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            if (zBooleanValue) {
                z2 = false;
            } else {
                z2 = false;
            }
            linkedHashMap = new LinkedHashMap(jk8.W(kv6Var.r.e.a, kv6Var.p.a));
            if (config != ((Bitmap.Config) leg.p0(kv6Var, w25Var))) {
                if (config != null) {
                    linkedHashMap.put(w25Var, config);
                } else {
                    linkedHashMap.remove(w25Var);
                }
            }
            if (z2 != ((Boolean) leg.p0(kv6Var, w25Var2)).booleanValue()) {
                linkedHashMap.put(w25Var2, Boolean.valueOf(z2));
            }
            return new yra(context, wsfVar2, vndVar, bpbVar, mb5Var, ru1Var, ru1Var2, ru1Var3, new x25(i53.Q(linkedHashMap)));
        }
        context = context2;
        wsfVar2 = wsfVar;
        z = true;
        if (z3) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        if (zBooleanValue) {
            z2 = false;
        } else {
            z2 = false;
        }
        linkedHashMap = new LinkedHashMap(jk8.W(kv6Var.r.e.a, kv6Var.p.a));
        if (config != ((Bitmap.Config) leg.p0(kv6Var, w25Var))) {
            if (config != null) {
                linkedHashMap.put(w25Var, config);
            } else {
                linkedHashMap.remove(w25Var);
            }
        }
        if (z2 != ((Boolean) leg.p0(kv6Var, w25Var2)).booleanValue()) {
            linkedHashMap.put(w25Var2, Boolean.valueOf(z2));
        }
        return new yra(context, wsfVar2, vndVar, bpbVar, mb5Var, ru1Var, ru1Var2, ru1Var3, new x25(i53.Q(linkedHashMap)));
    }

    public final void D() {
        try {
            ((FileLock) this.t).release();
            ((FileChannel) this.q).close();
        } catch (IOException e) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
        }
    }

    public final long E() {
        long jLongValue = ((Number) ((n5g) this.t).getValue()).longValue() - ((Number) ((et5) this.q).b()).longValue();
        if (jLongValue <= 0) {
            return 0L;
        }
        return (jLongValue + 999999999) / 1000000000;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object F(int i, la3 la3Var, String str, String str2) {
        di3 di3Var;
        v4a v4aVar;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.t;
        if (la3Var instanceof di3) {
            di3Var = (di3) la3Var;
            int i2 = di3Var.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                di3Var.B = i2 - Integer.MIN_VALUE;
            } else {
                di3Var = new di3(this, la3Var);
            }
        } else {
            di3Var = new di3(this, la3Var);
        }
        Object obj = di3Var.z;
        int i3 = di3Var.B;
        if (i3 == 0) {
            d26.N(obj);
            v4aVar = (v4a) this.q;
            di3Var.v = str;
            di3Var.w = str2;
            di3Var.x = v4aVar;
            di3Var.y = i;
            di3Var.B = 1;
            Object objC = v4aVar.c(di3Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = di3Var.y;
            v4aVar = di3Var.x;
            str2 = di3Var.w;
            str = di3Var.v;
            d26.N(obj);
        }
        if (str2 != null) {
            try {
                Object map = linkedHashMap.get(str);
                if (map == null) {
                    map = new HashMap();
                    linkedHashMap.put(str, map);
                }
                ((Map) map).put(new Integer(i + 1), str2);
                if (linkedHashMap.size() > 16) {
                    Set setKeySet = linkedHashMap.keySet();
                    setKeySet.getClass();
                    linkedHashMap.remove(ql2.J0(setKeySet));
                }
            } finally {
                v4aVar.g(null);
            }
        }
        return woi.a;
    }

    public final void G() {
        ((SharedPreferences) ((zj7) this.t).getValue()).edit().remove("consecutive_failures_count").apply();
        f64 f64Var = (f64) this.q;
        synchronized (f64Var) {
            if (!((lo4) f64Var.t).e((String) f64Var.u).delete()) {
                se8 se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v("[Purchases] - " + se8Var.name(), "Failed to delete events file in " + ((String) f64Var.u) + '.');
                }
            }
        }
    }

    public final void H() {
        synchronized (this) {
            ((AtomicInteger) this.q).decrementAndGet();
            if (((AtomicInteger) this.q).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public final yra I(yra yraVar) {
        boolean z;
        x25 x25Var = yraVar.i;
        w25 w25Var = ov6.b;
        if (!p37.i((Bitmap.Config) leg.q0(yraVar, w25Var)) || ((o76) this.t).b()) {
            z = false;
        } else {
            LinkedHashMap linkedHashMapD0 = jk8.d0(x25Var.a);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            if (config != null) {
                linkedHashMapD0.put(w25Var, config);
            } else {
                linkedHashMapD0.remove(w25Var);
            }
            x25Var = new x25(i53.Q(linkedHashMapD0));
            z = true;
        }
        return z ? new yra(yraVar.a, yraVar.b, yraVar.c, yraVar.d, yraVar.e, yraVar.f, yraVar.g, yraVar.h, x25Var) : yraVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:25|38|26|(2:28|29)(2:44|34)|23) */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        r1 = r9;
        r9 = r11;
        r11 = r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0084 -> B:36:0x0086). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J(defpackage.bjd r9, java.lang.Iterable r10, defpackage.la3 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.ms4
            if (r0 == 0) goto L13
            r0 = r11
            ms4 r0 = (defpackage.ms4) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            ms4 r0 = new ms4
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.y
            int r1 = r0.A
            r2 = 0
            woi r3 = defpackage.woi.a
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L43
            if (r1 == r5) goto L37
            if (r1 != r4) goto L31
            java.util.Iterator r9 = r0.w
            bjd r10 = r0.v
            defpackage.d26.N(r11)
            goto L86
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L37:
            java.lang.Object r9 = r0.x
            java.util.Iterator r10 = r0.w
            bjd r1 = r0.v
            defpackage.d26.N(r11)     // Catch: android.database.SQLException -> L41
            goto L68
        L41:
            r11 = move-exception
            goto L6f
        L43:
            defpackage.d26.N(r11)
            if (r10 == 0) goto L8a
            java.util.Iterator r10 = r10.iterator()
        L4c:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L8a
            java.lang.Object r11 = r10.next()
            java.lang.Object r1 = r8.q     // Catch: android.database.SQLException -> L6a
            s06 r1 = (defpackage.s06) r1     // Catch: android.database.SQLException -> L6a
            r0.v = r9     // Catch: android.database.SQLException -> L6a
            r0.w = r10     // Catch: android.database.SQLException -> L6a
            r0.x = r11     // Catch: android.database.SQLException -> L6a
            r0.A = r5     // Catch: android.database.SQLException -> L6a
            r1.V(r9, r11)     // Catch: android.database.SQLException -> L6a
            if (r3 == r6) goto L83
            r1 = r9
        L68:
            r9 = r1
            goto L4c
        L6a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r11
            r11 = r7
        L6f:
            g(r11)
            java.lang.Object r11 = r8.t
            qt r11 = (defpackage.qt) r11
            r0.v = r1
            r0.w = r10
            r0.x = r2
            r0.A = r4
            r11.E(r1, r9)
            if (r3 != r6) goto L84
        L83:
            return r6
        L84:
            r9 = r10
            r10 = r1
        L86:
            r7 = r10
            r10 = r9
            r9 = r7
            goto L4c
        L8a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe8.J(bjd, java.lang.Iterable, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r2 == r6) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(defpackage.bjd r8, java.lang.Object r9, defpackage.la3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.ls4
            if (r0 == 0) goto L13
            r0 = r10
            ls4 r0 = (defpackage.ls4) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            ls4 r0 = new ls4
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.x
            int r1 = r0.z
            woi r2 = defpackage.woi.a
            r3 = 0
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3b
            if (r1 == r5) goto L33
            if (r1 != r4) goto L2d
            defpackage.d26.N(r10)
            goto L62
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r3
        L33:
            java.lang.Object r9 = r0.w
            bjd r8 = r0.v
            defpackage.d26.N(r10)     // Catch: android.database.SQLException -> L4e
            goto L62
        L3b:
            defpackage.d26.N(r10)
            java.lang.Object r10 = r7.q     // Catch: android.database.SQLException -> L4e
            s06 r10 = (defpackage.s06) r10     // Catch: android.database.SQLException -> L4e
            r0.v = r8     // Catch: android.database.SQLException -> L4e
            r0.w = r9     // Catch: android.database.SQLException -> L4e
            r0.z = r5     // Catch: android.database.SQLException -> L4e
            r10.V(r8, r9)     // Catch: android.database.SQLException -> L4e
            if (r2 != r6) goto L62
            goto L61
        L4e:
            r10 = move-exception
            g(r10)
            java.lang.Object r7 = r7.t
            qt r7 = (defpackage.qt) r7
            r0.v = r3
            r0.w = r3
            r0.z = r4
            r7.E(r8, r9)
            if (r2 != r6) goto L62
        L61:
            return r6
        L62:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe8.K(bjd, java.lang.Object, la3):java.lang.Object");
    }

    public final void b(kg2 kg2Var, gt5 gt5Var, gt5 gt5Var2, cz2 cz2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.q;
        if (linkedHashMap.containsKey(kg2Var)) {
            ds.g(lra.p("An `entry` with the same `clazz` has already been added: ", kg2Var.d(), "."));
        } else {
            linkedHashMap.put(kg2Var, new rs4(kg2Var, gt5Var, gt5Var2, cz2Var));
        }
    }

    public final void c(long j) {
        Object value;
        long jV = (zsk.v(j, 1L, 3600L) * 1000000000) + ((Number) ((et5) this.q).b()).longValue();
        n5g n5gVar = (n5g) this.t;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, Long.valueOf(Math.max(((Number) value).longValue(), jV))));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r9 == r7) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.la3 r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.q
            n61 r0 = (defpackage.n61) r0
            boolean r1 = r9 instanceof defpackage.g41
            if (r1 == 0) goto L17
            r1 = r9
            g41 r1 = (defpackage.g41) r1
            int r2 = r1.x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.x = r2
            goto L1c
        L17:
            g41 r1 = new g41
            r1.<init>(r8, r9)
        L1c:
            java.lang.Object r9 = r1.v
            int r2 = r1.x
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r2 == 0) goto L40
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L38
            if (r2 != r4) goto L32
            defpackage.d26.N(r9)
            goto L6d
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r3
        L38:
            defpackage.d26.N(r9)
            goto L60
        L3c:
            defpackage.d26.N(r9)
            goto L56
        L40:
            defpackage.d26.N(r9)
            java.lang.Object r8 = r8.t
            s77 r8 = (defpackage.s77) r8
            ba1 r8 = r8.b
            h41 r9 = new h41
            r9.<init>(r5, r3)
            r1.x = r6
            java.lang.Object r8 = defpackage.bf3.w(r8, r9, r1)
            if (r8 == r7) goto L6c
        L56:
            nj r8 = r0.i
            r1.x = r5
            java.lang.Object r9 = defpackage.bf3.v(r8, r1)
            if (r9 == r7) goto L6c
        L60:
            if (r9 != 0) goto L75
            nj r8 = r0.b
            r1.x = r4
            java.lang.Object r9 = defpackage.bf3.v(r8, r1)
            if (r9 != r7) goto L6d
        L6c:
            return r7
        L6d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            if (r8 == 0) goto L76
        L75:
            r6 = 0
        L76:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe8.d(la3):java.lang.Object");
    }

    public final synchronized void e() {
        if (!((CopyOnWriteArraySet) this.q).isEmpty()) {
            ((e33) this.t).e(0L);
        }
    }

    public final boolean f() {
        synchronized (this) {
            if (((AtomicBoolean) this.t).get()) {
                return false;
            }
            ((AtomicInteger) this.q).incrementAndGet();
            return true;
        }
    }

    @Override // defpackage.kgc
    public final Object get() {
        Context context = (Context) ((w25) this.q).q;
        yb3 yb3Var = (yb3) ((w25) this.t).q;
        context.getClass();
        yb3Var.getClass();
        return xe5.a(akd.O, new vgl((Object) new qz4((byte) 6), (byte) 23), bv3.a(yb3Var), new cb2(context, (byte) 3));
    }

    public final void h() {
        String str = (String) this.t;
        try {
            ((lb5) this.q).c(str).createNewFile();
        } catch (IOException e) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i, la3 la3Var, String str) {
        ci3 ci3Var;
        v4a v4aVar;
        if (la3Var instanceof ci3) {
            ci3Var = (ci3) la3Var;
            int i2 = ci3Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ci3Var.A = i2 - Integer.MIN_VALUE;
            } else {
                ci3Var = new ci3(this, la3Var);
            }
        } else {
            ci3Var = new ci3(this, la3Var);
        }
        Object obj = ci3Var.y;
        int i3 = ci3Var.A;
        if (i3 == 0) {
            d26.N(obj);
            v4aVar = (v4a) this.q;
            ci3Var.v = str;
            ci3Var.w = v4aVar;
            ci3Var.x = i;
            ci3Var.A = 1;
            Object objC = v4aVar.c(ci3Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = ci3Var.x;
            v4a v4aVar2 = ci3Var.w;
            String str2 = ci3Var.v;
            d26.N(obj);
            v4aVar = v4aVar2;
            str = str2;
        }
        try {
            HashMap map = (HashMap) ((LinkedHashMap) this.t).get(str);
            return map != null ? (String) map.get(new Integer(i)) : null;
        } finally {
            v4aVar.g(null);
        }
    }

    public final void j(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.j(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void k(boolean z) {
        wq5 wq5Var = (wq5) this.t;
        Context context = wq5Var.t.v;
        iq5 iq5Var = wq5Var.v;
        if (iq5Var != null) {
            iq5Var.r().l.k(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void l(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.l(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        Boolean bool = (Boolean) obj;
        ne3 ne3Var = (ne3) this.t;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean zBooleanValue = bool.booleanValue();
            pn3 pn3Var = ne3Var.b;
            if (zBooleanValue) {
                ((jyg) pn3Var.h).b(null);
                return ((nfl) this.q).k((eg3) ne3Var.e.t, new p26((Object) this, (byte) 8));
            }
            ds.r("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        lb5 lb5Var = ne3Var.g;
        Iterator it = lb5.i(((File) lb5Var.v).listFiles(ne3.u)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        lb5 lb5Var2 = ne3Var.m.b.b;
        cg3.b(lb5.i(((File) lb5Var2.x).listFiles()));
        cg3.b(lb5.i(((File) lb5Var2.y).listFiles()));
        cg3.b(lb5.i(((File) lb5Var2.z).listFiles()));
        ne3Var.r.b(null);
        return leg.l0(null);
    }

    public final void n(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.n(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void o(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.o(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void p(iq5 iq5Var, boolean z) {
        rra rraVar;
        iq5 iq5Var2 = ((wq5) this.t).v;
        if (iq5Var2 != null) {
            iq5Var2.r().l.p(iq5Var, true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
            pv pvVar = dr5.f;
            pvVar.b("FragmentMonitor %s.onFragmentPaused ", iq5Var.getClass().getSimpleName());
            WeakHashMap weakHashMap = dr5Var.a;
            if (weakHashMap.containsKey(iq5Var)) {
                Trace trace = (Trace) weakHashMap.get(iq5Var);
                weakHashMap.remove(iq5Var);
                pr5 pr5Var = dr5Var.e;
                HashMap map = pr5Var.c;
                pv pvVar2 = pr5.e;
                if (!pr5Var.d) {
                    pvVar2.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
                    rraVar = new rra();
                } else if (map.containsKey(iq5Var)) {
                    or5 or5Var = (or5) map.remove(iq5Var);
                    rra rraVarA = pr5Var.a();
                    if (rraVarA.b()) {
                        rraVar = new rra(((or5) rraVarA.a()).a(or5Var));
                    } else {
                        pvVar2.b("stopFragment(%s): snapshot() failed", iq5Var.getClass().getSimpleName());
                        rraVar = new rra();
                    }
                } else {
                    pvVar2.b("Sub-recording associated with key %s was not started or does not exist", iq5Var.getClass().getSimpleName());
                    rraVar = new rra();
                }
                if (rraVar.b()) {
                    ppd.a(trace, (or5) rraVar.a());
                    trace.stop();
                } else {
                    pvVar.g("onFragmentPaused: recorder failed to trace %s", iq5Var.getClass().getSimpleName());
                }
            } else {
                pvVar.g("FragmentMonitor: missed a fragment trace from %s", iq5Var.getClass().getSimpleName());
            }
        }
    }

    public final void q(boolean z) {
        wq5 wq5Var = (wq5) this.t;
        Context context = wq5Var.t.v;
        iq5 iq5Var = wq5Var.v;
        if (iq5Var != null) {
            iq5Var.r().l.q(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void r(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.r(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void s(iq5 iq5Var, boolean z) {
        iq5 iq5Var2 = ((wq5) this.t).v;
        if (iq5Var2 != null) {
            iq5Var2.r().l.s(iq5Var, true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
            dr5.f.b("FragmentMonitor %s.onFragmentResumed", iq5Var.getClass().getSimpleName());
            Trace trace = new Trace("_st_".concat(iq5Var.getClass().getSimpleName()), dr5Var.c, dr5Var.b, dr5Var.d);
            trace.start();
            trace.putAttribute("Parent_fragment", iq5Var.q() == null ? "No parent" : iq5Var.q().getClass().getSimpleName());
            if (iq5Var.k() != null) {
                trace.putAttribute("Hosting_activity", iq5Var.k().getClass().getSimpleName());
            }
            dr5Var.a.put(iq5Var, trace);
            pr5 pr5Var = dr5Var.e;
            HashMap map = pr5Var.c;
            pv pvVar = pr5.e;
            if (!pr5Var.d) {
                pvVar.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            } else if (map.containsKey(iq5Var)) {
                pvVar.b("Cannot start sub-recording because one is already ongoing with the key %s", iq5Var.getClass().getSimpleName());
            } else {
                rra rraVarA = pr5Var.a();
                if (rraVarA.b()) {
                    map.put(iq5Var, (or5) rraVarA.a());
                } else {
                    pvVar.b("startFragment(%s): snapshot() failed", iq5Var.getClass().getSimpleName());
                }
            }
        }
    }

    public final void t(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.t(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void u(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.u(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void v(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.v(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final void w(boolean z) {
        iq5 iq5Var = ((wq5) this.t).v;
        if (iq5Var != null) {
            iq5Var.r().l.w(true);
        }
        for (oq5 oq5Var : (CopyOnWriteArrayList) this.q) {
            if (z) {
                oq5Var.getClass();
            }
            dr5 dr5Var = oq5Var.a;
        }
    }

    public final ClipboardManager y() {
        ClipboardManager clipboardManager = (ClipboardManager) this.t;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = ((Context) this.q).getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.t = clipboardManager2;
        return clipboardManager2;
    }

    public /* synthetic */ pe8(Object obj, Object obj2, boolean z) {
        this.t = obj;
        this.q = obj2;
    }

    public pe8(String str, ick ickVar, pp6 pp6Var) {
        this.t = str;
        this.q = ickVar;
    }

    public pe8(Context context, f64 f64Var) {
        cvg cvgVar = new cvg(new cb2(context, (byte) 1));
        this.q = f64Var;
        this.t = cvgVar;
    }

    public pe8(lb5 lb5Var) {
        this.q = lb5Var;
        this.t = u;
    }

    public pe8(Context context, byte b) {
        ja3 ja3Var = null;
        byte b2 = 0;
        switch (b) {
            case 2:
                context.getClass();
                this.q = context;
                this.t = leg.a0(new kx1(new vt(this, ja3Var, b2), ip4.q, -2, hp1.q));
                break;
            case 19:
                this.q = context;
                this.t = null;
                break;
            case 21:
                cvg cvgVar = new cvg(new cb2(context, (byte) 2));
                b13 b13Var = new b13(context.getCacheDir(), "etag_payloads", false);
                this.q = cvgVar;
                this.t = b13Var;
                break;
            default:
                this.q = context;
                break;
        }
    }

    public pe8(pe8 pe8Var) {
        Context context = (Context) pe8Var.q;
        int iE = iv2.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (iE != 0) {
            this.q = "Unity";
            String string = context.getResources().getString(iE);
            this.t = string;
            String strP = bjb.p("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strP, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                this.q = "Flutter";
                this.t = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.q = null;
        this.t = null;
    }

    public /* synthetic */ pe8(Object obj, Object obj2) {
        this.q = obj;
        this.t = obj2;
    }
}
