package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import com.cinopsys.movieshows.R;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Adler32;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ai2 implements wn6, iq, hq, a1g, igc, yu1 {
    public static volatile ai2 w;
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;
    public Object v;
    public static final Object x = new Object();
    public static final fe3 y = new fe3((byte) 0);
    public static final xw z = new xw(1);
    public static final fg3 A = new fg3();

    public ai2(byte b) {
        this.q = b;
        byte b2 = 0;
        switch (b) {
            case 6:
                this.t = new ch8(16);
                long[] jArr = cod.a;
                this.u = new y3a();
                this.v = new fvg(b2);
                break;
            case 15:
                this.t = new p26((byte) 11);
                this.u = new p26((byte) 11);
                this.v = new p26((byte) 11);
                break;
            case 17:
                this.t = new y3a();
                break;
            case 28:
                long[] jArr2 = cod.a;
                this.t = new y3a();
                break;
            default:
                this.v = new fvg(b2);
                break;
        }
    }

    public static ai2 I(Context context) {
        if (w == null) {
            synchronized (x) {
                if (w == null) {
                    w = new ai2(context);
                }
            }
        }
        return w;
    }

    public static boolean Q(po4 po4Var, Editable editable, int i, int i2, boolean z2) {
        int iMax;
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z2) {
                    iMax = ez1.q(editable, selectionStart, Math.max(i, 0));
                    iMin = ez1.r(editable, selectionEnd, Math.max(i2, 0));
                    if (iMax != -1 && iMin != -1) {
                    }
                } else {
                    iMax = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                pki[] pkiVarArr = (pki[]) editable.getSpans(iMax, iMin, pki.class);
                if (pkiVarArr != null && pkiVarArr.length > 0) {
                    for (pki pkiVar : pkiVarArr) {
                        int spanStart = editable.getSpanStart(pkiVar);
                        int spanEnd = editable.getSpanEnd(pkiVar);
                        iMax = Math.min(spanStart, iMax);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax2 = Math.max(iMax, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    po4Var.beginBatchEdit();
                    editable.delete(iMax2, iMin2);
                    po4Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static qpi S(qpi qpiVar, CharSequence charSequence, int i, int i2, oki okiVar, jy1 jy1Var) {
        if ((okiVar.c & 4) > 0) {
            return qpiVar;
        }
        if (qpiVar == null) {
            qpiVar = new qpi(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        jy1Var.getClass();
        qpiVar.setSpan(new pki(okiVar), i, i2, 33);
        return qpiVar;
    }

    public static void Y(lb5 lb5Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            lb5Var.d(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e);
        }
    }

    public static void d0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static final void q() {
        if (((Boolean) new bt(0, A, fg3.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 1).b()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public static final void r() {
        if (((Boolean) new yh().b()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    public static boolean x(Editable editable, KeyEvent keyEvent, boolean z2) {
        pki[] pkiVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (pkiVarArr = (pki[]) editable.getSpans(selectionStart, selectionEnd, pki.class)) != null && pkiVarArr.length > 0) {
                for (pki pkiVar : pkiVarArr) {
                    int spanStart = editable.getSpanStart(pkiVar);
                    int spanEnd = editable.getSpanEnd(pkiVar);
                    if (z2) {
                        if (spanStart != selectionStart) {
                            if (selectionStart > spanStart || selectionStart >= spanEnd) {
                            }
                        }
                    } else if (spanEnd != selectionStart) {
                        if (selectionStart > spanStart) {
                        }
                    }
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public final Object A() {
        String str;
        kag kagVar = ((k90) this.u).c;
        kagVar.getClass();
        int i = iag.a[kagVar.ordinal()];
        if (i == 3) {
            str = "https://play.google.com/store/account/subscriptions";
        } else if (i != 7) {
            str = i != 12 ? null : "samsungapps://SubscriptionList/";
        } else {
            str = "amzn://apps/library/subscriptions";
        }
        if (str != null) {
            return str;
        }
        Object obj = JSONObject.NULL;
        obj.getClass();
        return obj;
    }

    public final void B(Bundle bundle) {
        HashSet hashSet = (HashSet) this.u;
        String string = ((Context) this.v).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (b17.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    E((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new at3(e, (byte) 5);
            }
        }
    }

    @Override // defpackage.a1g
    public final ssf D() {
        return (pyc) this.v;
    }

    public final Object E(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.t;
        if (d26.C()) {
            try {
                String simpleName = cls.getSimpleName();
                if (simpleName.length() > 127) {
                    simpleName = simpleName.substring(0, 127);
                }
                Trace.beginSection(simpleName);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b17 b17Var = (b17) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = b17Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            E(cls2, hashSet);
                        }
                    }
                }
                objB = b17Var.b((Context) this.v);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new at3(th2, (byte) 5);
            }
        }
        Trace.endSection();
        return objB;
    }

    public final void F(FileOutputStream fileOutputStream) {
        File file = (File) this.u;
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e) {
            Log.e("AtomicFile", "Failed to close file output stream", e);
        }
        if (file.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + file);
    }

    public final void G(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e) {
            Log.e("AtomicFile", "Failed to close file output stream", e);
        }
        d0((File) this.u, (File) this.t);
    }

    public final my1 H() {
        return ((oy1) this.v).q.c;
    }

    public final eh7 J() {
        return ((oy1) this.v).q.b;
    }

    @Override // defpackage.yu1
    public final void K(int[] iArr) {
        iArr[0] = l();
    }

    @Override // defpackage.yu1
    public final List L(int i, int i2, gt5 gt5Var) {
        long j = M().u;
        ym7 ym7Var = (ym7) this.v;
        if (ym7Var != null) {
            return bn1.N(ym7Var.a(i2, j, true, new xva(gt5Var, this, (byte) 1)));
        }
        e77.X("state");
        throw null;
    }

    public final k2b M() {
        k2b k2bVar = (k2b) this.u;
        if (k2bVar != null) {
            return k2bVar;
        }
        e77.X("layoutInfo");
        throw null;
    }

    @Override // defpackage.yu1
    public final int N() {
        return M().r.size() + M().a.size() + M().q.size();
    }

    public final long O() {
        return ((oy1) this.v).q.d;
    }

    public final long P(String str, boolean z2, boolean z3, boolean z4) {
        long j = 30000;
        if (!z2 && !z4) {
            boolean z5 = false;
            if (str != null) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.v;
                Long l = (Long) concurrentHashMap.get(str);
                if (l != null) {
                    long jLongValue = l.longValue();
                    ((bg2) this.u).getClass();
                    z5 = new Date().getTime() - jLongValue >= 600000;
                    if (z5) {
                        concurrentHashMap.remove(str, l);
                    }
                    z5 = !z5;
                }
            }
            j = 5000;
            if (z3) {
                if (z5) {
                    j = 2000;
                }
            } else if (!z5) {
                j = 15000;
            }
        }
        ((k90) this.t).getClass();
        return j;
    }

    @Override // defpackage.yu1
    public final void R(int[] iArr) {
        if (M().a.isEmpty()) {
            iArr[0] = 0;
            return;
        }
        int i = ((bb9) ql2.K0(M().a)).j + (-M().f);
        if (i > 0) {
            i = 0;
        }
        iArr[0] = Math.abs(i);
    }

    public final boolean T(CharSequence charSequence, int i, int i2, oki okiVar) {
        if ((okiVar.c & 3) == 0) {
            xw3 xw3Var = (xw3) this.v;
            ml9 ml9VarA = okiVar.a();
            int iA = ml9VarA.a(8);
            if (iA != 0) {
                ((ByteBuffer) ml9VarA.v).getShort(iA + ml9VarA.q);
            }
            xw3Var.getClass();
            ThreadLocal threadLocal = xw3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zI = k2a.I(xw3Var.a, sb.toString());
            int i3 = okiVar.c & 4;
            okiVar.c = zI ? i3 | 2 : i3 | 1;
        }
        return (okiVar.c & 3) == 2;
    }

    @Override // defpackage.yu1
    public final Object U(int i) {
        int size = M().q.size();
        int size2 = M().a.size();
        if (i < size) {
            return ((bb9) M().q.get(i)).d;
        }
        if (i < size || i >= size + size2) {
            return i >= size + size2 ? ((bb9) M().r.get((i - size) - size2)).d : av1.c;
        }
        return ((bb9) M().a.get(i - size)).d;
    }

    @Override // defpackage.yu1
    public final int W() {
        if (M().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((bb9) ql2.K0(M().a)).a) - ((long) M().h);
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    public final boolean X() {
        return !(((j1g) ((p26) this.t).t).isEmpty() && ((j1g) ((p26) this.v).t).isEmpty() && ((j1g) ((p26) this.u).t).isEmpty());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019b  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:120:0x01de  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:128:0x0217  */
    /* JADX WARN: Code duplicated, block: B:130:0x021f  */
    /* JADX WARN: Code duplicated, block: B:132:0x022e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0235  */
    /* JADX WARN: Code duplicated, block: B:135:0x0242  */
    /* JADX WARN: Code duplicated, block: B:181:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:189:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1 A[LOOP:1: B:59:0x00e3->B:63:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    /* JADX WARN: Code duplicated, block: B:73:0x0120 A[PHI: r23
      0x0120: PHI (r23v1 int) = (r23v0 int), (r23v0 int), (r23v0 int), (r23v0 int), (r23v4 int) binds: [B:55:0x00d8, B:197:0x0120, B:194:0x0120, B:196:0x0120, B:52:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0126  */
    /* JADX WARN: Code duplicated, block: B:78:0x0129  */
    /* JADX WARN: Code duplicated, block: B:81:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x013f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0143  */
    /* JADX WARN: Code duplicated, block: B:86:0x0152  */
    /* JADX WARN: Code duplicated, block: B:88:0x0157  */
    /* JADX WARN: Code duplicated, block: B:89:0x015b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0160  */
    /* JADX WARN: Code duplicated, block: B:93:0x0166  */
    public final Object Z(CharSequence charSequence, int i, int i2, int i3, boolean z2, int i4, int i5, String str, qpi qpiVar) {
        int iCodePointAt;
        int iCharCount;
        int i6;
        qpi qpiVarS;
        int i7;
        int i8;
        int iCharCount2;
        int i9;
        int i10;
        qpi qpiVarS2;
        sl9 sl9Var;
        int i11;
        int i12;
        long[] jArr;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        CharSequence charSequence2;
        int i28;
        int i29;
        int i30;
        int i31;
        int iBinarySearch;
        int[] iArr;
        int[] iArr2;
        CharSequence charSequence3 = charSequence;
        int i32 = i2;
        int i33 = i;
        if (i33 < i32) {
            iCodePointAt = Character.codePointAt(charSequence, i);
            iCharCount = Character.charCount(iCodePointAt);
        } else {
            iCodePointAt = 0;
            iCharCount = 0;
        }
        int i34 = iCodePointAt;
        int iCharCount3 = iCharCount;
        int iCharCount4 = iCharCount3;
        int i35 = 0;
        uo4 uo4Var = null;
        boolean z3 = true;
        qpi qpiVar2 = qpiVar;
        int i36 = i33;
        while (true) {
            if (i33 >= i32 || i35 >= i3 || !z3) {
                i6 = i36;
                i36 = i33;
                break;
            }
            if (uo4Var != null) {
                i8 = i33;
                if (uo4Var.a != 1) {
                    iCharCount2 = i8;
                }
                i9 = i34;
                if (uo4Var == null) {
                    uo4Var = new uo4((sl9) this.u);
                }
                i10 = uo4Var.c;
                qpiVarS2 = qpiVar2;
                sl9Var = uo4Var.b;
                i11 = iCharCount3;
                if (i10 == -1) {
                    i30 = i9 - 127744;
                    if (i30 >= 0) {
                        iArr2 = sl9Var.h;
                        i12 = iCharCount4;
                        if (i30 < iArr2.length) {
                            i21 = iArr2[i30];
                        }
                    } else {
                        i12 = iCharCount4;
                    }
                    i31 = i9 - 9728;
                    if (i31 >= 0) {
                        iArr = sl9Var.i;
                        if (i31 < iArr.length) {
                            i21 = iArr[i31];
                        } else {
                            iBinarySearch = Arrays.binarySearch(sl9Var.j, i9);
                            if (iBinarySearch >= 0) {
                                i21 = sl9Var.k[iBinarySearch];
                            } else {
                                i21 = -1;
                            }
                        }
                    } else {
                        iBinarySearch = Arrays.binarySearch(sl9Var.j, i9);
                        if (iBinarySearch >= 0) {
                            i21 = sl9Var.k[iBinarySearch];
                        } else {
                            i21 = -1;
                        }
                    }
                } else {
                    i12 = iCharCount4;
                    jArr = sl9Var.e;
                    i13 = (int) (jArr[i10] & 65535);
                    if (i13 != 0) {
                        i14 = i10 + 1;
                        if (i13 <= 8) {
                            i22 = i13 + i14;
                            while (true) {
                                if (i14 < i22) {
                                    i23 = i22;
                                    i24 = i14;
                                    j = jArr[i24];
                                    i25 = (int) (j >>> 32);
                                    if (i25 != i9) {
                                        i21 = (int) j;
                                    } else if (i25 <= i9) {
                                        i14 = i24 + 1;
                                        i22 = i23;
                                    }
                                }
                                i21 = -1;
                            }
                        } else {
                            i15 = i13 - 1;
                            i16 = 0;
                            while (true) {
                                if (i16 <= i15) {
                                    i17 = (i16 + i15) >>> 1;
                                    i18 = i15;
                                    int i37 = i14;
                                    j = jArr[i14 + i17];
                                    i19 = i16;
                                    i20 = (int) (j >>> 32);
                                    if (i20 < i9) {
                                        i16 = i17 + 1;
                                        i15 = i18;
                                    } else if (i20 > i9) {
                                        i15 = i17 - 1;
                                        i16 = i19;
                                    } else {
                                        i21 = (int) j;
                                    }
                                    i14 = i37;
                                } else {
                                    i21 = -1;
                                }
                            }
                        }
                    } else {
                        i21 = -1;
                    }
                }
                if (uo4Var.a != 2) {
                    if (i21 != -1) {
                        uo4Var.c = i21;
                        uo4Var.d = sl9Var.e[i21];
                        uo4Var.g++;
                    } else if (i9 == 65038) {
                        uo4Var.b();
                        i27 = 1;
                        i26 = 1;
                    } else if (i9 != 65039) {
                        if (uo4Var.a()) {
                            i26 = 1;
                            if (uo4Var.g == 1 || uo4Var.c()) {
                                uo4Var.e = sl9Var.a((((int) (uo4Var.d >>> 16)) & 65535) - 1);
                                uo4Var.b();
                                i27 = 3;
                            } else {
                                uo4Var.b();
                            }
                        } else {
                            i26 = 1;
                            uo4Var.b();
                        }
                        i27 = i26;
                    }
                    i27 = 2;
                    i26 = 1;
                } else if (i21 == -1) {
                    uo4Var.b();
                    i27 = 1;
                    i26 = 1;
                } else {
                    uo4Var.a = (byte) 2;
                    uo4Var.c = i21;
                    uo4Var.d = sl9Var.e[i21];
                    i26 = 1;
                    uo4Var.g = 1;
                    i27 = 2;
                }
                uo4Var.f = i9;
                if (i27 != i26) {
                    if (i27 != 2) {
                        int i38 = iCharCount2;
                        charSequence2 = charSequence3;
                        i28 = i38 + i12;
                        i32 = i2;
                        if (i28 < i32) {
                            int iCodePointAt2 = Character.codePointAt(charSequence2, i28);
                            iCharCount4 = Character.charCount(iCodePointAt2);
                            iCharCount3 = i11;
                            i34 = iCodePointAt2;
                            qpiVar2 = qpiVarS2;
                        }
                    } else if (i27 != 3) {
                        int i39 = iCharCount2;
                        charSequence2 = charSequence3;
                        i28 = i39;
                        i32 = i2;
                    } else if (z2 && T(charSequence3, i36, iCharCount2, uo4Var.e)) {
                        i29 = iCharCount2;
                        charSequence2 = charSequence3;
                        i32 = i2;
                        i28 = i29;
                        i36 = i28;
                        i34 = i9;
                        qpiVar2 = qpiVarS2;
                        iCharCount3 = i12;
                        iCharCount4 = iCharCount3;
                    } else if (i4 != i26) {
                        if (i4 == 2) {
                            if (TextUtils.equals(charSequence3.subSequence(i36, iCharCount2), str)) {
                                oki okiVar = uo4Var.e;
                                okiVar.c = (okiVar.c & 3) | 4;
                                int i40 = iCharCount2;
                                charSequence2 = charSequence3;
                                i28 = i40;
                                i32 = i2;
                                i34 = i9;
                                iCharCount3 = i11;
                                qpiVar2 = qpiVarS2;
                                iCharCount4 = i12;
                                z3 = false;
                            }
                            i29 = iCharCount2;
                            charSequence2 = charSequence3;
                        } else {
                            i29 = iCharCount2;
                            charSequence2 = charSequence3;
                            i35++;
                            qpiVarS2 = S(qpiVarS2, charSequence2, i36, i29, uo4Var.e, (jy1) this.t);
                        }
                        i32 = i2;
                        i28 = i29;
                        i36 = i28;
                        i34 = i9;
                        qpiVar2 = qpiVarS2;
                        iCharCount3 = i12;
                        iCharCount4 = iCharCount3;
                    } else if (i36 <= i5) {
                        if (i5 < iCharCount2) {
                            return new to4(i36, iCharCount2);
                        }
                        i29 = iCharCount2;
                        charSequence2 = charSequence3;
                        i32 = i2;
                        i28 = i29;
                        i36 = i28;
                        i34 = i9;
                        qpiVar2 = qpiVarS2;
                        iCharCount3 = i12;
                        iCharCount4 = iCharCount3;
                    } else {
                        int i41 = iCharCount2;
                        charSequence2 = charSequence3;
                        i28 = i41;
                        i32 = i2;
                        i34 = i9;
                        iCharCount3 = i11;
                        qpiVar2 = qpiVarS2;
                        iCharCount4 = i12;
                        z3 = false;
                    }
                    i34 = i9;
                    iCharCount3 = i11;
                    qpiVar2 = qpiVarS2;
                    iCharCount4 = i12;
                } else {
                    i32 = i2;
                    charSequence2 = charSequence3;
                    i36 += i11;
                    if (i36 < i32) {
                        int iCodePointAt3 = Character.codePointAt(charSequence2, i36);
                        int iCharCount5 = Character.charCount(iCodePointAt3);
                        i34 = iCodePointAt3;
                        i28 = i36;
                        iCharCount3 = iCharCount5;
                        iCharCount4 = iCharCount3;
                        qpiVar2 = qpiVarS2;
                    } else {
                        i28 = i36;
                        i34 = i9;
                        iCharCount3 = i11;
                        qpiVar2 = qpiVarS2;
                        iCharCount4 = i12;
                    }
                }
                CharSequence charSequence4 = charSequence2;
                i33 = i28;
                charSequence3 = charSequence4;
            } else {
                i8 = i33;
            }
            if (!sl9.b(i34)) {
                iCharCount2 = i8 + iCharCount3;
                while (iCharCount2 < i32) {
                    char cCharAt = charSequence3.charAt(iCharCount2);
                    if (cCharAt >= 55296) {
                        int iCodePointAt4 = Character.codePointAt(charSequence3, iCharCount2);
                        if (sl9.b(iCodePointAt4)) {
                            iCharCount3 = Character.charCount(iCodePointAt4);
                            i34 = iCodePointAt4;
                            break;
                        }
                        iCharCount2 += Character.charCount(iCodePointAt4);
                    } else {
                        if (sl9.b(cCharAt)) {
                            i34 = cCharAt;
                            iCharCount3 = 1;
                            break;
                        }
                        iCharCount2++;
                    }
                }
            } else {
                iCharCount2 = i8;
            }
            i36 = iCharCount2;
            if (iCharCount2 >= i32) {
                i6 = i36;
                break;
            }
            iCharCount4 = iCharCount3;
            i9 = i34;
            if (uo4Var == null) {
                uo4Var = new uo4((sl9) this.u);
            }
            i10 = uo4Var.c;
            qpiVarS2 = qpiVar2;
            sl9Var = uo4Var.b;
            i11 = iCharCount3;
            if (i10 == -1) {
                i30 = i9 - 127744;
                if (i30 >= 0) {
                    iArr2 = sl9Var.h;
                    i12 = iCharCount4;
                    if (i30 < iArr2.length) {
                        i21 = iArr2[i30];
                    }
                } else {
                    i12 = iCharCount4;
                }
                i31 = i9 - 9728;
                if (i31 >= 0) {
                    iArr = sl9Var.i;
                    if (i31 < iArr.length) {
                        i21 = iArr[i31];
                    } else {
                        iBinarySearch = Arrays.binarySearch(sl9Var.j, i9);
                        if (iBinarySearch >= 0) {
                            i21 = sl9Var.k[iBinarySearch];
                        } else {
                            i21 = -1;
                        }
                    }
                } else {
                    iBinarySearch = Arrays.binarySearch(sl9Var.j, i9);
                    if (iBinarySearch >= 0) {
                        i21 = sl9Var.k[iBinarySearch];
                    } else {
                        i21 = -1;
                    }
                }
            } else {
                i12 = iCharCount4;
                jArr = sl9Var.e;
                i13 = (int) (jArr[i10] & 65535);
                if (i13 != 0) {
                    i14 = i10 + 1;
                    if (i13 <= 8) {
                        i22 = i13 + i14;
                        while (true) {
                            if (i14 < i22) {
                                i23 = i22;
                                i24 = i14;
                                j = jArr[i24];
                                i25 = (int) (j >>> 32);
                                if (i25 != i9) {
                                    i21 = (int) j;
                                } else if (i25 <= i9) {
                                    i14 = i24 + 1;
                                    i22 = i23;
                                }
                            }
                            i21 = -1;
                        }
                    } else {
                        i15 = i13 - 1;
                        i16 = 0;
                        while (true) {
                            if (i16 <= i15) {
                                i17 = (i16 + i15) >>> 1;
                                i18 = i15;
                                int i310 = i14;
                                j = jArr[i14 + i17];
                                i19 = i16;
                                i20 = (int) (j >>> 32);
                                if (i20 < i9) {
                                    i16 = i17 + 1;
                                    i15 = i18;
                                } else if (i20 > i9) {
                                    i15 = i17 - 1;
                                    i16 = i19;
                                } else {
                                    i21 = (int) j;
                                }
                                i14 = i310;
                            } else {
                                i21 = -1;
                            }
                        }
                    }
                } else {
                    i21 = -1;
                }
            }
            if (uo4Var.a != 2) {
                if (i21 != -1) {
                    uo4Var.c = i21;
                    uo4Var.d = sl9Var.e[i21];
                    uo4Var.g++;
                } else if (i9 == 65038) {
                    uo4Var.b();
                    i27 = 1;
                    i26 = 1;
                } else if (i9 != 65039) {
                    if (uo4Var.a()) {
                        i26 = 1;
                        if (uo4Var.g == 1) {
                            uo4Var.e = sl9Var.a((((int) (uo4Var.d >>> 16)) & 65535) - 1);
                            uo4Var.b();
                        } else {
                            uo4Var.e = sl9Var.a((((int) (uo4Var.d >>> 16)) & 65535) - 1);
                            uo4Var.b();
                        }
                        i27 = 3;
                    } else {
                        i26 = 1;
                        uo4Var.b();
                    }
                    i27 = i26;
                }
                i27 = 2;
                i26 = 1;
            } else if (i21 == -1) {
                uo4Var.b();
                i27 = 1;
                i26 = 1;
            } else {
                uo4Var.a = (byte) 2;
                uo4Var.c = i21;
                uo4Var.d = sl9Var.e[i21];
                i26 = 1;
                uo4Var.g = 1;
                i27 = 2;
            }
            uo4Var.f = i9;
            if (i27 != i26) {
                if (i27 != 2) {
                    int i311 = iCharCount2;
                    charSequence2 = charSequence3;
                    i28 = i311 + i12;
                    i32 = i2;
                    if (i28 < i32) {
                        int iCodePointAt5 = Character.codePointAt(charSequence2, i28);
                        iCharCount4 = Character.charCount(iCodePointAt5);
                        iCharCount3 = i11;
                        i34 = iCodePointAt5;
                        qpiVar2 = qpiVarS2;
                    }
                } else if (i27 != 3) {
                    int i312 = iCharCount2;
                    charSequence2 = charSequence3;
                    i28 = i312;
                    i32 = i2;
                } else if (z2) {
                    if (i4 != i26) {
                        if (i4 == 2) {
                            if (TextUtils.equals(charSequence3.subSequence(i36, iCharCount2), str)) {
                                oki okiVar2 = uo4Var.e;
                                okiVar2.c = (okiVar2.c & 3) | 4;
                                int i42 = iCharCount2;
                                charSequence2 = charSequence3;
                                i28 = i42;
                                i32 = i2;
                                i34 = i9;
                                iCharCount3 = i11;
                                qpiVar2 = qpiVarS2;
                                iCharCount4 = i12;
                                z3 = false;
                            }
                            i29 = iCharCount2;
                            charSequence2 = charSequence3;
                        } else {
                            i29 = iCharCount2;
                            charSequence2 = charSequence3;
                            i35++;
                            qpiVarS2 = S(qpiVarS2, charSequence2, i36, i29, uo4Var.e, (jy1) this.t);
                        }
                        i32 = i2;
                        i28 = i29;
                        i36 = i28;
                        i34 = i9;
                        qpiVar2 = qpiVarS2;
                        iCharCount3 = i12;
                        iCharCount4 = iCharCount3;
                    } else if (i36 <= i5) {
                        if (i5 < iCharCount2) {
                            return new to4(i36, iCharCount2);
                        }
                        i29 = iCharCount2;
                        charSequence2 = charSequence3;
                        i32 = i2;
                        i28 = i29;
                        i36 = i28;
                        i34 = i9;
                        qpiVar2 = qpiVarS2;
                        iCharCount3 = i12;
                        iCharCount4 = iCharCount3;
                    } else {
                        int i43 = iCharCount2;
                        charSequence2 = charSequence3;
                        i28 = i43;
                        i32 = i2;
                        i34 = i9;
                        iCharCount3 = i11;
                        qpiVar2 = qpiVarS2;
                        iCharCount4 = i12;
                        z3 = false;
                    }
                } else if (i4 != i26) {
                    if (i4 == 2) {
                        if (TextUtils.equals(charSequence3.subSequence(i36, iCharCount2), str)) {
                            oki okiVar3 = uo4Var.e;
                            okiVar3.c = (okiVar3.c & 3) | 4;
                            int i44 = iCharCount2;
                            charSequence2 = charSequence3;
                            i28 = i44;
                            i32 = i2;
                            i34 = i9;
                            iCharCount3 = i11;
                            qpiVar2 = qpiVarS2;
                            iCharCount4 = i12;
                            z3 = false;
                        }
                        i29 = iCharCount2;
                        charSequence2 = charSequence3;
                    } else {
                        i29 = iCharCount2;
                        charSequence2 = charSequence3;
                        i35++;
                        qpiVarS2 = S(qpiVarS2, charSequence2, i36, i29, uo4Var.e, (jy1) this.t);
                    }
                    i32 = i2;
                    i28 = i29;
                    i36 = i28;
                    i34 = i9;
                    qpiVar2 = qpiVarS2;
                    iCharCount3 = i12;
                    iCharCount4 = iCharCount3;
                } else if (i36 <= i5) {
                    if (i5 < iCharCount2) {
                        return new to4(i36, iCharCount2);
                    }
                    i29 = iCharCount2;
                    charSequence2 = charSequence3;
                    i32 = i2;
                    i28 = i29;
                    i36 = i28;
                    i34 = i9;
                    qpiVar2 = qpiVarS2;
                    iCharCount3 = i12;
                    iCharCount4 = iCharCount3;
                } else {
                    int i45 = iCharCount2;
                    charSequence2 = charSequence3;
                    i28 = i45;
                    i32 = i2;
                    i34 = i9;
                    iCharCount3 = i11;
                    qpiVar2 = qpiVarS2;
                    iCharCount4 = i12;
                    z3 = false;
                }
                i34 = i9;
                iCharCount3 = i11;
                qpiVar2 = qpiVarS2;
                iCharCount4 = i12;
            } else {
                i32 = i2;
                charSequence2 = charSequence3;
                i36 += i11;
                if (i36 < i32) {
                    int iCodePointAt6 = Character.codePointAt(charSequence2, i36);
                    int iCharCount6 = Character.charCount(iCodePointAt6);
                    i34 = iCodePointAt6;
                    i28 = i36;
                    iCharCount3 = iCharCount6;
                    iCharCount4 = iCharCount3;
                    qpiVar2 = qpiVarS2;
                } else {
                    i28 = i36;
                    i34 = i9;
                    iCharCount3 = i11;
                    qpiVar2 = qpiVarS2;
                    iCharCount4 = i12;
                }
            }
            CharSequence charSequence5 = charSequence2;
            i33 = i28;
            charSequence3 = charSequence5;
        }
        if (uo4Var == null || uo4Var.a != 2 || uo4Var.c == -1 || !uo4Var.a() || ((uo4Var.g <= 1 && !uo4Var.c()) || i35 >= i3 || !z3)) {
            qpiVarS = qpiVar2;
        } else {
            if (z2) {
                i7 = 1;
            } else {
                i7 = 1;
                int i46 = (((int) (uo4Var.d >>> 16)) & 65535) - 1;
                if (T(charSequence3, i6, i36, i46 == -1 ? null : uo4Var.b.a(i46))) {
                    qpiVarS = qpiVar2;
                }
            }
            if (i4 == i7) {
                if (i6 <= i5 && i5 < i36) {
                    return new to4(i6, i36);
                }
            } else if (i4 != 2) {
                int i47 = (((int) (uo4Var.d >>> 16)) & 65535) - 1;
                qpiVarS = S(qpiVar2, charSequence3, i6, i36, i47 == -1 ? null : uo4Var.b.a(i47), (jy1) this.t);
            } else if (TextUtils.equals(charSequence3.subSequence(i6, i36), str)) {
                int i48 = (((int) (uo4Var.d >>> 16)) & 65535) - 1;
                oki okiVarA = i48 == -1 ? null : uo4Var.b.a(i48);
                okiVarA.c = (okiVarA.c & 3) | 4;
            }
            qpiVarS = qpiVar2;
        }
        if (i4 == 1) {
            return null;
        }
        return qpiVarS;
    }

    @Override // defpackage.yu1
    public final boolean a() {
        return !M().a.isEmpty();
    }

    public final byte[] a0() throws IOException {
        File file = (File) this.u;
        File file2 = (File) this.t;
        File file3 = (File) this.v;
        if (file3.exists()) {
            d0(file3, file2);
        }
        if (file.exists() && file2.exists() && !file.delete()) {
            Log.e("AtomicFile", "Failed to delete outdated new file " + file);
        }
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            byte[] bArr = new byte[fileInputStream.available()];
            int i = 0;
            while (true) {
                int i2 = fileInputStream.read(bArr, i, bArr.length - i);
                if (i2 <= 0) {
                    fileInputStream.close();
                    return bArr;
                }
                i += i2;
                int iAvailable = fileInputStream.available();
                if (iAvailable > bArr.length - i) {
                    byte[] bArr2 = new byte[iAvailable + i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    bArr = bArr2;
                }
            }
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    @Override // defpackage.yu1
    public final w04 b() {
        switch (this.q) {
            case 11:
                return ((oy1) this.v).q.a;
            default:
                return M().t;
        }
    }

    public final void b0(String str, w66 w66Var) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.v;
        w66Var.getClass();
        if (str != null) {
            int i = x66.a[w66Var.ordinal()];
            if (i == 1) {
                concurrentHashMap.remove(str);
                return;
            }
            if (i == 2) {
                ((bg2) this.u).getClass();
                concurrentHashMap.put(str, Long.valueOf(new Date().getTime()));
            } else {
                if (i == 3) {
                    return;
                }
                qp3.c();
            }
        }
    }

    @Override // defpackage.a1g
    public final l1g c() {
        return (qyc) this.u;
    }

    public final void c0(ci7 ci7Var) {
        ((p26) this.t).y(ci7Var);
        ((p26) this.u).y(ci7Var);
        ((p26) this.v).y(ci7Var);
    }

    @Override // defpackage.a1g
    public final void cancel() {
        ((a1g) this.t).cancel();
    }

    @Override // defpackage.wn6
    public final void d(Object obj, jn6 jn6Var) {
        bi2 bi2Var = (bi2) obj;
        bi2Var.getClass();
        zh2 zh2Var = new zh2(bi2Var.q, jn6Var, bi2Var.t);
        bi2Var.u.j(zh2Var);
        bi2Var.v = zh2Var.d;
        ArrayList arrayList = zh2Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            sk6 sk6Var = (sk6) obj2;
            sk6Var.getClass();
            sk6Var.a.p(jn6Var, sk6Var.b);
        }
    }

    @Override // defpackage.yu1
    public final int e() {
        if (M().a.isEmpty()) {
            return -1;
        }
        return n() - 1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00e3  */
    public final void e0(pr0 pr0Var, int i, boolean z2) {
        boolean z3;
        boolean z4;
        ijd ijdVar = (ijd) this.u;
        Context context = (Context) this.t;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(pr0Var.a.getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(grb.a(pr0Var.c)).array());
        byte[] bArr = pr0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z2) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    bki.q(pr0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                    return;
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseC = ijdVar.c();
        frb frbVar = pr0Var.c;
        String str = pr0Var.a;
        Cursor cursorRawQuery = sQLiteDatabaseC.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(grb.a(frbVar))});
        try {
            byte b = 0;
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            if (z2) {
                ijdVar.getClass();
                if (((Boolean) ijdVar.i(new ejd(ijdVar, pr0Var, b))).booleanValue()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            fr0 fr0Var = (fr0) this.v;
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            frb frbVar2 = pr0Var.c;
            builder.setMinimumLatency(fr0Var.a(frbVar2, jLongValue, i, z3));
            Set set = ((gr0) fr0Var.b.get(frbVar2)).c;
            if (set.contains(nod.q)) {
                builder.setRequiredNetworkType(2);
                z4 = true;
            } else {
                z4 = true;
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(nod.u)) {
                builder.setRequiresCharging(z4);
            }
            if (set.contains(nod.t)) {
                builder.setRequiresDeviceIdle(z4);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", grb.a(frbVar));
            byte[] bArr2 = pr0Var.b;
            if (bArr2 != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr2, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {pr0Var, Integer.valueOf(value), Long.valueOf(((fr0) this.v).a(pr0Var.c, jLongValue, i, z3)), lValueOf, Integer.valueOf(i)};
            String strE = bki.E("JobInfoScheduler");
            if (Log.isLoggable(strE, 3)) {
                Log.d(strE, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    @Override // defpackage.wn6
    public final Object f(gt5 gt5Var) {
        Object objB = ((et5) this.t).b();
        gt5Var.j(objB);
        return new bi2((al0) this.v, objB, (gt5) this.u);
    }

    public final void f0(String str) {
        if (str != null) {
            this.t = str;
        } else {
            vbd.s("Null backendName");
        }
    }

    @Override // defpackage.yu1
    public final int g(int i) {
        return M().b;
    }

    public final void g0(my1 my1Var) {
        ((oy1) this.v).q.c = my1Var;
    }

    @Override // defpackage.kgc
    public final Object get() {
        Context context = (Context) ((w25) this.t).q;
        yb3 yb3Var = (yb3) ((w25) this.u).q;
        iae iaeVar = (iae) ((igc) this.v).get();
        context.getClass();
        yb3Var.getClass();
        iaeVar.getClass();
        return xe5.a(iaeVar, new vgl((Object) new d2(iaeVar, (byte) 17), (byte) 23), bv3.a(yb3Var), new cb2(context, (byte) 4));
    }

    @Override // defpackage.wn6
    public final al0 getKey() {
        return (al0) this.v;
    }

    @Override // defpackage.yu1
    public final int h() {
        return gk7.u(M());
    }

    public final void h0(w04 w04Var) {
        ((oy1) this.v).q.a = w04Var;
    }

    @Override // defpackage.iq
    public final void i(String str, Bundle bundle) {
        CountDownLatch countDownLatch = (CountDownLatch) this.v;
        if (countDownLatch == null || !"_ae".equals(str)) {
            return;
        }
        countDownLatch.countDown();
    }

    public final void i0(eh7 eh7Var) {
        ((oy1) this.v).q.b = eh7Var;
    }

    @Override // defpackage.yu1
    public final void j(int[] iArr) {
        iArr[0] = W();
    }

    public final void j0(long j) {
        ((oy1) this.v).q.d = j;
    }

    @Override // defpackage.hq
    public final void k(Bundle bundle) {
        synchronized (this.u) {
            xe8 xe8Var = xe8.R;
            xe8Var.E("Logging event _ae to Firebase Analytics with params " + bundle);
            this.v = new CountDownLatch(1);
            ((vgl) this.t).k(bundle);
            xe8Var.E("Awaiting app exception callback from Analytics...");
            try {
                if (((CountDownLatch) this.v).await(500L, TimeUnit.MILLISECONDS)) {
                    xe8Var.E("App exception callback received from Analytics listener.");
                } else {
                    xe8Var.F(null, "Timeout exceeded while awaiting app exception callback from Analytics listener.");
                }
            } catch (InterruptedException unused) {
                Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
            }
            this.v = null;
        }
    }

    public final FileOutputStream k0() {
        File file = (File) this.u;
        File file2 = (File) this.v;
        if (file2.exists()) {
            d0(file2, (File) this.t);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                vbd.t("Failed to create directory for ", file);
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                throw new IOException("Failed to create new file " + file, e);
            }
        }
    }

    @Override // defpackage.yu1
    public final int l() {
        if (M().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((bb9) ql2.S0(M().a)).a) + ((long) M().h);
        long jN = ((long) n()) - 1;
        if (j > jN) {
            j = jN;
        }
        return (int) j;
    }

    public final void l0() {
        synchronized (this) {
            ((AtomicInteger) this.t).decrementAndGet();
            if (((AtomicInteger) this.t).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public final void m(ci7 ci7Var, s87 s87Var) {
        p26 p26Var = (p26) this.t;
        p26 p26Var2 = (p26) this.u;
        p26 p26Var3 = (p26) this.v;
        int iOrdinal = s87Var.ordinal();
        if (iOrdinal == 0) {
            p26Var.d(ci7Var);
            p26Var3.d(ci7Var);
            return;
        }
        if (iOrdinal == 1) {
            p26Var2.d(ci7Var);
            p26Var3.d(ci7Var);
            return;
        }
        if (iOrdinal == 2) {
            if (ci7Var.A != null) {
                p26Var3.d(ci7Var);
                return;
            } else {
                p26Var.d(ci7Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            qp3.c();
        } else if (ci7Var.A != null) {
            p26Var3.d(ci7Var);
        } else {
            p26Var2.d(ci7Var);
        }
    }

    @Override // defpackage.yu1
    public final int n() {
        return ((Number) ((q2b) this.t).b()).intValue();
    }

    public final boolean o() {
        synchronized (this) {
            if (((AtomicBoolean) this.u).get()) {
                return false;
            }
            ((AtomicInteger) this.t).incrementAndGet();
            return true;
        }
    }

    public final pr0 p() {
        String strConcat = ((String) this.t) == null ? " backendName" : "";
        if (((frb) this.v) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new pr0((String) this.t, (byte[]) this.u, (frb) this.v);
        }
        ds.r("Missing required properties:".concat(strConcat));
        return null;
    }

    public final boolean s(ci7 ci7Var) {
        return !(ci7Var.A == null) && (((j1g) ((p26) this.t).t).contains(ci7Var) || ((j1g) ((p26) this.u).t).contains(ci7Var));
    }

    public final i u() {
        wx3 wx3Var = (wx3) this.t;
        while (true) {
            k4d k4dVarB = wx3Var.b(j4d.API);
            if (k4dVarB == null) {
                return null;
            }
            try {
                return new i(k4dVarB, new URL(k4dVarB.b.a));
            } catch (MalformedURLException e) {
                se8 se8Var = se8.WARN;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.w(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Skipping API source with malformed url " + k4dVarB.b.a + ": " + e);
                }
                wx3Var.e(k4dVarB);
            }
        }
    }

    @Override // defpackage.yu1
    public final int v(int i) {
        int size = M().q.size();
        int size2 = M().a.size();
        if (i < size) {
            return ((bb9) M().q.get(i)).a;
        }
        if (i >= size && i < size + size2) {
            return ((bb9) M().a.get(i - size)).a;
        }
        if (i >= size + size2) {
            return ((bb9) M().r.get((i - size) - size2)).a;
        }
        return -1;
    }

    @Override // defpackage.yu1
    public final int w(int i) {
        return 0;
    }

    @Override // defpackage.yu1
    public final void z(int[] iArr) {
        if (M().a.isEmpty()) {
            iArr[0] = 0;
        } else {
            iArr[0] = Math.abs(((((bb9) ql2.S0(M().a)).j + M().b) + M().c) - M().g);
        }
    }

    @Override // defpackage.yu1
    public final int y(int i) {
        return i;
    }

    public /* synthetic */ ai2(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    public ai2(k90 k90Var) {
        this.q = (byte) 19;
        bg2 bg2Var = new bg2((byte) 5);
        this.q = (byte) 19;
        this.t = k90Var;
        this.u = bg2Var;
        this.v = new ConcurrentHashMap();
    }

    public ai2(h0d h0dVar) {
        this.q = (byte) 25;
        this.t = new vk0(0);
        this.u = new bm2((byte) 3);
        this.v = new f6a((Object) this, (Object) h0dVar, (byte) 1);
    }

    public ai2(ExecutorService executorService, ExecutorService executorService2) {
        this.q = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.t = new eg3(executorService);
        this.u = new eg3(executorService);
        leg.l0(null);
        this.v = new eg3(executorService2);
    }

    public ai2(a1g a1gVar) {
        this.q = (byte) 10;
        this.t = a1gVar;
        this.u = bn1.m(a1gVar.c());
        this.v = bn1.l(a1gVar.D());
    }

    public /* synthetic */ ai2(byte b, boolean z2) {
        this.q = b;
    }

    public ai2(bt btVar) {
        this.q = (byte) 13;
        this.t = new AtomicInteger(0);
        this.u = new AtomicBoolean(false);
        this.v = new AtomicBoolean(false);
    }

    public ai2(vgl vglVar) {
        this.q = (byte) 9;
        this.u = new Object();
        this.t = vglVar;
    }

    public ai2(lb5 lb5Var) {
        this.q = (byte) 2;
        this.u = null;
        this.v = null;
        this.t = lb5Var;
    }

    public ai2(gt gtVar) {
        this.q = (byte) 20;
        this.t = gtVar;
        this.u = e77.H(ip7.u, new bf0(this, (byte) 25));
        this.v = new vgl(gtVar);
    }

    public ai2(File file) {
        this.q = (byte) 7;
        this.t = file;
        this.u = new File(file.getPath() + ".new");
        this.v = new File(file.getPath() + ".bak");
    }

    public ai2(et5 et5Var, gt5 gt5Var, String str) {
        eki ekiVarD;
        this.q = (byte) 0;
        et5Var.getClass();
        this.t = et5Var;
        this.u = gt5Var;
        kg2 kg2VarA = r1d.a(bi2.class);
        try {
            kd7 kd7Var = kd7.c;
            kg2 kg2VarA2 = r1d.a(ai2.class);
            ld7 ld7Var = ld7.q;
            r1d.a.getClass();
            dki dkiVar = new dki(kg2VarA2);
            r1d.b(dkiVar, r1d.c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            ekiVarD = r1d.d(bi2.class, new kd7(ld7Var, new eki(dkiVar, list, 0)));
        } catch (Throwable unused) {
            ekiVarD = null;
        }
        this.v = new al0(str, new aki(kg2VarA, false, ekiVarD));
    }

    public ai2(q2b q2bVar) {
        this.q = (byte) 27;
        this.t = q2bVar;
    }

    public ai2(oy1 oy1Var) {
        this.q = (byte) 11;
        this.v = oy1Var;
        this.t = new p26((Object) this, (byte) 5);
    }

    public ai2(Runnable runnable) {
        this.q = (byte) 24;
        this.u = new CopyOnWriteArrayList();
        this.v = new HashMap();
        this.t = runnable;
    }

    public ai2(Context context) {
        this.q = (byte) 1;
        this.v = context.getApplicationContext();
        this.u = new HashSet();
        this.t = new HashMap();
    }

    public ai2(sl9 sl9Var, jy1 jy1Var, xw3 xw3Var, Set set) {
        this.q = (byte) 16;
        this.t = jy1Var;
        this.u = sl9Var;
        this.v = xw3Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            Z(str, 0, str.length(), 1, true, 2, 0, str, null);
        }
    }
}
