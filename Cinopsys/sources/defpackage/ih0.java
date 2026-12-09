package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class ih0 {
    public final Object a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public final Object f;

    public ih0(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.f = new ArrayList();
                break;
            case 2:
            default:
                this.a = new AtomicBoolean(false);
                this.b = new CountDownLatch(1);
                this.f = "PublicSuffixDatabase.list";
                break;
            case 3:
                this.a = new AtomicInteger(0);
                this.b = new AtomicInteger(0);
                this.c = new AtomicInteger(0);
                this.d = new AtomicInteger(0);
                this.e = new AtomicInteger(0);
                this.f = new AtomicInteger(0);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0084 A[Catch: Exception -> 0x00ba, CancellationException -> 0x00f6, TryCatch #1 {Exception -> 0x00ba, blocks: (B:19:0x004b, B:34:0x0084, B:35:0x0097, B:22:0x0053, B:31:0x0072), top: B:60:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0097 A[Catch: Exception -> 0x00ba, CancellationException -> 0x00f6, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ba, blocks: (B:19:0x004b, B:34:0x0084, B:35:0x0097, B:22:0x0053, B:31:0x0072), top: B:60:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae A[Catch: Exception -> 0x00b8, CancellationException -> 0x00f6, TRY_LEAVE, TryCatch #2 {Exception -> 0x00b8, blocks: (B:14:0x003c, B:39:0x00a6, B:41:0x00ae), top: B:61:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    public final Object a(wv0 wv0Var, wv0 wv0Var2, la3 la3Var) {
        y1f y1fVar;
        Exception e;
        ?? r11;
        wv0 wv0Var3;
        boolean z;
        nck nckVar = (nck) this.e;
        n5g n5gVar = ((gbb) this.d).d;
        ew0 ew0Var = (ew0) this.c;
        if (la3Var instanceof y1f) {
            y1fVar = (y1f) la3Var;
            int i = y1fVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                y1fVar.z = i - Integer.MIN_VALUE;
            } else {
                y1fVar = new y1f(this, la3Var);
            }
        } else {
            y1fVar = new y1f(this, la3Var);
        }
        Object objG = y1fVar.x;
        int i2 = y1fVar.z;
        jc3 jc3Var = jc3.q;
        try {
            try {
                if (i2 == 0) {
                    d26.N(objG);
                    boolean z2 = wv0Var2 != wv0Var;
                    try {
                        s77 s77Var = (s77) this.a;
                        y1fVar.v = wv0Var;
                        y1fVar.w = z2;
                        y1fVar.z = 1;
                        if (s77Var.a(y1fVar) != jc3Var) {
                            boolean z3 = z2;
                            wv0Var3 = wv0Var;
                            z = z3;
                        }
                        return jc3Var;
                    } catch (Exception e2) {
                        boolean z4 = z2;
                        e = e2;
                        r11 = z4;
                        leg.g0("SignInActivation", "Activating " + wv0Var + " after sign-in failed", e);
                        if (r11 != 0 && ew0Var.m.q.getValue() != wv0Var) {
                            wv0Var.getClass();
                            n5gVar.n(null, wv0Var);
                            nckVar.a(wv0Var);
                        }
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            r11 = y1fVar.w;
                            wv0Var = y1fVar.v;
                            try {
                                d26.N(objG);
                                r11 = r11;
                                if (!((Boolean) objG).booleanValue()) {
                                    wv0Var.getClass();
                                    n5gVar.n(null, wv0Var);
                                    nckVar.a(wv0Var);
                                }
                            } catch (Exception e3) {
                                e = e3;
                                leg.g0("SignInActivation", "Activating " + wv0Var + " after sign-in failed", e);
                                if (r11 != 0) {
                                    wv0Var.getClass();
                                    n5gVar.n(null, wv0Var);
                                    nckVar.a(wv0Var);
                                }
                            }
                            return woi.a;
                        }
                        z = y1fVar.w;
                        wv0Var3 = y1fVar.v;
                        d26.N(objG);
                        if (z) {
                            y1fVar.v = wv0Var3;
                            y1fVar.w = z;
                            y1fVar.z = 3;
                            objG = ew0Var.g(wv0Var3, y1fVar);
                            if (objG != jc3Var) {
                                r11 = z;
                                wv0Var = wv0Var3;
                                if (!((Boolean) objG).booleanValue()) {
                                    wv0Var.getClass();
                                    n5gVar.n(null, wv0Var);
                                    nckVar.a(wv0Var);
                                }
                            }
                            return jc3Var;
                        }
                        nck.b(nckVar, 29);
                        kck kckVar = (kck) ((cja) this.f);
                        ef8 ef8Var = NotificationCheckWorker.p;
                        bki.Z(kckVar.a);
                        return woi.a;
                    }
                    z = y1fVar.w;
                    wv0Var3 = y1fVar.v;
                    d26.N(objG);
                }
                zsg zsgVar = (zsg) this.b;
                y1fVar.v = wv0Var3;
                y1fVar.w = z;
                y1fVar.z = 2;
                if (zsgVar.b(wv0Var3, y1fVar) != jc3Var) {
                    if (z) {
                        nck.b(nckVar, 29);
                        kck kckVar2 = (kck) ((cja) this.f);
                        ef8 ef8Var2 = NotificationCheckWorker.p;
                        bki.Z(kckVar2.a);
                    } else {
                        y1fVar.v = wv0Var3;
                        y1fVar.w = z;
                        y1fVar.z = 3;
                        objG = ew0Var.g(wv0Var3, y1fVar);
                        if (objG != jc3Var) {
                            r11 = z;
                            wv0Var = wv0Var3;
                            if (!((Boolean) objG).booleanValue()) {
                                wv0Var.getClass();
                                n5gVar.n(null, wv0Var);
                                nckVar.a(wv0Var);
                            }
                        }
                    }
                    return woi.a;
                }
                return jc3Var;
            } catch (Exception e4) {
                e = e4;
                r11 = wv0Var;
                wv0Var = wv0Var2;
            }
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    public final void b(long j, long j2, ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3;
        int size = arrayList2.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                ubb ubbVar = (ubb) arrayList2.get(size);
                long j3 = ubbVar.b;
                if (j3 > 0 && j3 < j) {
                    ubb ubbVar2 = (ubb) arrayList2.remove(size);
                    ubbVar2.getClass();
                    synchronized (((ArrayList) this.f)) {
                        try {
                            ((ArrayList) this.f).add(ubbVar2);
                        } catch (OutOfMemoryError unused) {
                            ((ArrayList) this.f).clear();
                            ((ArrayList) this.f).add(ubbVar2);
                        }
                    }
                } else if (ubbVar.a < j2) {
                    ((ArrayList) this.c).add(ubbVar);
                    if (arrayList2.equals((ArrayList) this.b) && ubbVar.b == -1) {
                        ubbVar.b = j;
                    }
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        if (((ArrayList) this.c).size() <= 0) {
            return;
        }
        int size2 = ((ArrayList) this.c).size();
        int i2 = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            if (((ArrayList) this.e).contains(Integer.valueOf(i3))) {
                ((ArrayList) this.d).add(Integer.valueOf(i3));
            } else {
                ubb ubbVar3 = (ubb) ((ArrayList) this.c).get(i3);
                int size3 = ((ArrayList) this.c).size();
                for (int i4 = i3 + 1; i4 < size3; i4++) {
                    ubb ubbVar4 = (ubb) ((ArrayList) this.c).get(i4);
                    if (ubbVar3.c.a.equals(ubbVar4.c.a)) {
                        if (ubbVar3.a < ubbVar4.a) {
                            ((ArrayList) this.d).add(Integer.valueOf(i3));
                            break;
                        }
                        ((ArrayList) this.e).add(Integer.valueOf(i4));
                    }
                }
            }
        }
        int size4 = ((ArrayList) this.d).size();
        while (true) {
            size4--;
            arrayList3 = (ArrayList) this.c;
            if (-1 >= size4) {
                break;
            } else {
                arrayList3.remove(((Number) ((ArrayList) this.d).get(size4)).intValue());
            }
        }
        int size5 = arrayList3.size();
        while (true) {
            ArrayList arrayList4 = (ArrayList) this.c;
            if (i2 >= size5) {
                arrayList4.clear();
                ((ArrayList) this.d).clear();
                ((ArrayList) this.e).clear();
                return;
            }
            arrayList.add(((ubb) arrayList4.get(i2)).c);
            i2++;
        }
    }

    public final AtomicInteger c() {
        return (AtomicInteger) this.a;
    }

    public final AtomicInteger d() {
        return (AtomicInteger) this.c;
    }

    public final void e(long j, long j2, ArrayList arrayList) {
        arrayList.getClass();
        synchronized (((ArrayList) this.b)) {
            arrayList.clear();
            b(j, j2, arrayList, (ArrayList) this.a);
            b(j, j2, arrayList, (ArrayList) this.b);
        }
    }

    public final ubb f(long j, q5g q5gVar) {
        synchronized (((ArrayList) this.f)) {
            if (((ArrayList) this.f).isEmpty()) {
                ubb ubbVar = new ubb();
                ubbVar.a = j;
                ubbVar.b = -1L;
                ubbVar.c = q5gVar;
                return ubbVar;
            }
            ubb ubbVar2 = (ubb) ((ArrayList) this.f).remove(0);
            ubbVar2.a = j;
            ubbVar2.b = -1L;
            ubbVar2.c = q5gVar;
            return ubbVar2;
        }
    }

    public final AtomicInteger g() {
        return (AtomicInteger) this.f;
    }

    public final AtomicInteger h() {
        return (AtomicInteger) this.b;
    }

    public final q27 i() throws IOException {
        yib yibVar = yib.a;
        Object obj = yib.a;
        v93 v93Var = obj != null ? (v93) obj : null;
        Context contextB = v93Var != null ? v93Var.b() : null;
        AssetManager assets = contextB != null ? contextB.getAssets() : null;
        if (assets != null) {
            InputStream inputStreamOpen = assets.open((String) this.f);
            inputStreamOpen.getClass();
            return s06.r0(inputStreamOpen);
        }
        if (Build.FINGERPRINT == null) {
            w46.k("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            return null;
        }
        w46.k("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
        return null;
    }

    public final void j(long j, String str, ArrayList arrayList) {
        synchronized (((ArrayList) this.b)) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ubb ubbVar = (ubb) arrayList.get(i);
                if (ubbVar.c.a.equals(str) && ubbVar.b < 0) {
                    ubbVar.b = j;
                }
            }
        }
    }

    public final void k() {
        try {
            qyc qycVar = new qyc(i());
            try {
                xt1 xt1VarI = qycVar.i(qycVar.l());
                xt1 xt1VarI2 = qycVar.i(qycVar.l());
                qycVar.close();
                synchronized (this) {
                    xt1VarI.getClass();
                    this.c = xt1VarI;
                    xt1VarI2.getClass();
                    this.d = xt1VarI2;
                }
                ((CountDownLatch) this.b).countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(qycVar, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ((CountDownLatch) this.b).countDown();
            throw th3;
        }
    }

    public ih0(s77 s77Var, zsg zsgVar, ew0 ew0Var, gbb gbbVar, nck nckVar, cja cjaVar) {
        this.a = s77Var;
        this.b = zsgVar;
        this.c = ew0Var;
        this.d = gbbVar;
        this.e = nckVar;
        this.f = cjaVar;
    }
}
