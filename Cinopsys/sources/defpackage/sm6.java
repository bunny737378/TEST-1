package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class sm6 implements Closeable {
    public static final Logger v;
    public final qyc q;
    public final rm6 t;
    public final ql6 u;

    static {
        Logger logger = Logger.getLogger(im6.class.getName());
        logger.getClass();
        v = logger;
    }

    public sm6(qyc qycVar) {
        this.q = qycVar;
        rm6 rm6Var = new rm6(qycVar);
        this.t = rm6Var;
        this.u = new ql6(rm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:179:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02df  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e6 A[Catch: all -> 0x02ed, TRY_LEAVE, TryCatch #7 {, blocks: (B:188:0x02e0, B:190:0x02e6), top: B:233:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:224:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x015b  */
    public final boolean c(boolean z, gi1 gi1Var) throws Exception {
        pm6 pm6Var;
        wm6 wm6VarI;
        xt1 xt1VarI;
        pm6 pm6Var2;
        try {
            this.q.a0(9L);
            int iO = mhk.o(this.q);
            if (iO > 16384) {
                w46.k(bjb.C(iO, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i = this.q.readByte() & 255;
            byte b = this.q.readByte();
            int i2 = b & 255;
            int iL = this.q.l();
            int i3 = Integer.MAX_VALUE & iL;
            byte b2 = 1;
            if (i != 8) {
                Logger logger = v;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(im6.b(true, i3, iO, i, i2));
                }
            }
            if (z && i != 4) {
                w46.l("Expected a SETTINGS frame but was ", im6.a(i));
                return false;
            }
            zx4 zx4Var = null;
            byte b3 = 2;
            switch (i) {
                case 0:
                    g(gi1Var, iO, i2, i3);
                    return true;
                case 1:
                    l(gi1Var, iO, i2, i3);
                    return true;
                case 2:
                    if (iO != 5) {
                        w46.k(tb2.k(iO, "TYPE_PRIORITY length: ", " != 5"));
                        return false;
                    }
                    if (i3 == 0) {
                        w46.k("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    qyc qycVar = this.q;
                    qycVar.l();
                    qycVar.readByte();
                    return true;
                case 3:
                    if (iO != 4) {
                        w46.k(tb2.k(iO, "TYPE_RST_STREAM length: ", " != 4"));
                        return false;
                    }
                    if (i3 == 0) {
                        w46.k("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int iL2 = this.q.l();
                    zx4.t.getClass();
                    for (zx4 zx4Var2 : zx4.values()) {
                        if (zx4Var2.q == iL2) {
                            zx4Var = zx4Var2;
                            if (zx4Var != null) {
                                w46.k(bjb.C(iL2, "TYPE_RST_STREAM unexpected error code: "));
                                return false;
                            }
                            pm6Var = (pm6) gi1Var.u;
                            if (i3 == 0 && (iL & 1) == 0) {
                                nyg.c(pm6Var.A, pm6Var.u + '[' + i3 + "] onReset", 0L, new km6(pm6Var, i3, zx4Var, b2), 6);
                                return true;
                            }
                            wm6VarI = pm6Var.i(i3);
                            if (wm6VarI != null) {
                                synchronized (wm6VarI) {
                                    if (wm6VarI.g() == null) {
                                        wm6VarI.D = zx4Var;
                                        wm6VarI.notifyAll();
                                    }
                                    break;
                                }
                                return true;
                            }
                            return true;
                        }
                    }
                    if (zx4Var != null) {
                        w46.k(bjb.C(iL2, "TYPE_RST_STREAM unexpected error code: "));
                        return false;
                    }
                    pm6Var = (pm6) gi1Var.u;
                    if (i3 == 0) {
                    }
                    wm6VarI = pm6Var.i(i3);
                    if (wm6VarI != null) {
                        synchronized (wm6VarI) {
                            if (wm6VarI.g() == null) {
                                wm6VarI.D = zx4Var;
                                wm6VarI.notifyAll();
                                break;
                            }
                            return true;
                        }
                    }
                    return true;
                case 4:
                    qyc qycVar2 = this.q;
                    if (i3 != 0) {
                        w46.k("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) != 0) {
                        if (iO != 0) {
                            w46.k("FRAME_SIZE_ERROR ack frame should be empty!");
                            return false;
                        }
                        return true;
                    }
                    if (iO % 6 != 0) {
                        w46.k(bjb.C(iO, "TYPE_SETTINGS length % 6 != 0: "));
                        return false;
                    }
                    lce lceVar = new lce();
                    s47 s47VarY = zsk.Y(zsk.b0(0, iO), 6);
                    int i4 = s47VarY.q;
                    int i5 = s47VarY.t;
                    int i6 = s47VarY.u;
                    if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                        while (true) {
                            short sR = qycVar2.r();
                            byte[] bArr = mhk.a;
                            int i7 = sR & 65535;
                            int iL3 = qycVar2.l();
                            if (i7 != 2) {
                                if (i7 != 4) {
                                    if (i7 == 5 && (iL3 < 16384 || iL3 > 16777215)) {
                                        w46.k(bjb.C(iL3, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                        return false;
                                    }
                                } else if (iL3 < 0) {
                                    w46.k("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    return false;
                                }
                            } else if (iL3 != 0 && iL3 != 1) {
                                w46.k("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                return false;
                            }
                            lceVar.b(i7, iL3);
                            if (i4 != i5) {
                                i4 += i6;
                            }
                        }
                    }
                    pm6 pm6Var3 = (pm6) gi1Var.u;
                    nyg.c(pm6Var3.z, tb2.q(new StringBuilder(), pm6Var3.u, " applyAndAckSettings"), 0L, new tt(gi1Var, lceVar, (byte) 22), 6);
                    return true;
                case 5:
                    m(gi1Var, iO, i2, i3);
                    return true;
                case 6:
                    if (iO != 8) {
                        w46.k(bjb.C(iO, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i3 != 0) {
                        w46.k("TYPE_PING streamId != 0");
                        return false;
                    }
                    int iL4 = this.q.l();
                    int iL5 = this.q.l();
                    i = (b & 1) != 0 ? 1 : 0;
                    pm6 pm6Var4 = (pm6) gi1Var.u;
                    if (i == 0) {
                        nyg.c(pm6Var4.z, tb2.q(new StringBuilder(), ((pm6) gi1Var.u).u, " ping"), 0L, new hxa(b3, iL4, iL5, (pm6) gi1Var.u), 6);
                        return true;
                    }
                    synchronized (pm6Var4) {
                        try {
                            if (iL4 == 1) {
                                pm6Var4.D++;
                            } else if (iL4 == 2) {
                                pm6Var4.F++;
                            } else if (iL4 == 3) {
                                pm6Var4.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (iO < 8) {
                        w46.k(bjb.C(iO, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i3 != 0) {
                        w46.k("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int iL6 = this.q.l();
                    int iL7 = this.q.l();
                    int i8 = iO - 8;
                    zx4.t.getClass();
                    for (zx4 zx4Var3 : zx4.values()) {
                        if (zx4Var3.q == iL7) {
                            zx4Var = zx4Var3;
                            if (zx4Var != null) {
                                w46.k(bjb.C(iL7, "TYPE_GOAWAY unexpected error code: "));
                                return false;
                            }
                            xt1VarI = xt1.v;
                            if (i8 > 0) {
                                xt1VarI = this.q.i(i8);
                            }
                            xt1VarI.getClass();
                            xt1VarI.d();
                            pm6Var2 = (pm6) gi1Var.u;
                            synchronized (pm6Var2) {
                                Object[] array = pm6Var2.t.values().toArray(new wm6[0]);
                                pm6Var2.x = true;
                            }
                            for (wm6 wm6Var : (wm6[]) array) {
                                if (wm6Var.q <= iL6 && wm6Var.h()) {
                                    zx4 zx4Var4 = zx4.y;
                                    synchronized (wm6Var) {
                                        if (wm6Var.g() == null) {
                                            wm6Var.D = zx4Var4;
                                            wm6Var.notifyAll();
                                        }
                                        break;
                                    }
                                    ((pm6) gi1Var.u).i(wm6Var.q);
                                }
                            }
                            return true;
                        }
                    }
                    if (zx4Var != null) {
                        w46.k(bjb.C(iL7, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    xt1VarI = xt1.v;
                    if (i8 > 0) {
                        xt1VarI = this.q.i(i8);
                    }
                    xt1VarI.getClass();
                    xt1VarI.d();
                    pm6Var2 = (pm6) gi1Var.u;
                    synchronized (pm6Var2) {
                        Object[] array2 = pm6Var2.t.values().toArray(new wm6[0]);
                        pm6Var2.x = true;
                        while (i < r13) {
                            if (wm6Var.q <= iL6) {
                            }
                        }
                        return true;
                    }
                case 8:
                    try {
                        if (iO != 4) {
                            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + iO);
                        }
                        long jL = ((long) this.q.l()) & 2147483647L;
                        if (jL == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        Logger logger2 = v;
                        if (logger2.isLoggable(Level.FINE)) {
                            logger2.fine(im6.c(i3, iO, jL, true));
                        }
                        pm6 pm6Var5 = (pm6) gi1Var.u;
                        if (i3 == 0) {
                            synchronized (pm6Var5) {
                                pm6Var5.M += jL;
                                pm6Var5.notifyAll();
                            }
                            return true;
                        }
                        wm6 wm6VarG = pm6Var5.g(i3);
                        if (wm6VarG != null) {
                            synchronized (wm6VarG) {
                                wm6VarG.w += jL;
                                if (jL > 0) {
                                    wm6VarG.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        v.fine(im6.b(true, i3, iO, 8, i2));
                        throw e;
                    }
                default:
                    this.q.B(iO);
                    return true;
            }
        } catch (EOFException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
    }

    public final void g(gi1 gi1Var, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            w46.k("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = true;
        if ((i2 & 1) == 0) {
            z3 = false;
        }
        if ((i2 & 32) != 0) {
            w46.k("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.q.readByte();
            byte[] bArr = mhk.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int I = e77.I(i, i2, i4);
        qyc qycVar = this.q;
        pm6 pm6Var = (pm6) gi1Var.u;
        if (i3 != 0 && (i3 & 1) == 0) {
            dp1 dp1Var = new dp1();
            long j = I;
            qycVar.a0(j);
            qycVar.F(dp1Var, j);
            nyg.c(pm6Var.A, pm6Var.u + '[' + i3 + "] onData", 0L, new jm6(pm6Var, i3, dp1Var, I, z3), 6);
        } else {
            wm6 wm6VarG = pm6Var.g(i3);
            if (wm6VarG == null) {
                ((pm6) gi1Var.u).r(i3, zx4.v);
                long j2 = I;
                ((pm6) gi1Var.u).m(j2);
                qycVar.B(j2);
            } else {
                TimeZone timeZone = ohk.a;
                um6 um6Var = wm6VarG.z;
                long j3 = I;
                um6Var.getClass();
                long j4 = j3;
                while (true) {
                    wm6 wm6Var = um6Var.x;
                    if (j4 <= 0) {
                        TimeZone timeZone2 = ohk.a;
                        wm6Var.t.m(j3);
                        um6Var.x.t.H.getClass();
                        break;
                    }
                    synchronized (wm6Var) {
                        z = um6Var.t;
                        z2 = um6Var.v.t + j4 > um6Var.q;
                    }
                    if (z2) {
                        qycVar.B(j4);
                        um6Var.x.f(zx4.x);
                        break;
                    }
                    if (z) {
                        qycVar.B(j4);
                        break;
                    }
                    long jF = qycVar.F(um6Var.u, j4);
                    if (jF == -1) {
                        throw new EOFException();
                    }
                    j4 -= jF;
                    wm6 wm6Var2 = um6Var.x;
                    synchronized (wm6Var2) {
                        if (um6Var.w) {
                            um6Var.u.c();
                        } else {
                            dp1 dp1Var2 = um6Var.v;
                            boolean z4 = dp1Var2.t == 0;
                            dp1Var2.i0(um6Var.u);
                            if (z4) {
                                wm6Var2.notifyAll();
                            }
                        }
                    }
                }
                if (z3) {
                    wm6VarG.j(pa6.t, true);
                }
            }
        }
        this.q.B(i4);
    }

    public final List i(int i, int i2, int i3, int i4) throws IOException {
        rm6 rm6Var = this.t;
        rm6Var.v = i;
        rm6Var.w = i2;
        rm6Var.t = i3;
        rm6Var.u = i4;
        ql6 ql6Var = this.u;
        qyc qycVar = ql6Var.d;
        while (!qycVar.t()) {
            byte b = qycVar.readByte();
            byte[] bArr = mhk.a;
            int i5 = b & 255;
            if (i5 == 128) {
                w46.k("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iF = ql6Var.f(i5, 127);
                int i6 = iF - 1;
                if (i6 >= 0) {
                    ga6[] ga6VarArr = sl6.a;
                    if (i6 <= ga6VarArr.length - 1) {
                        ql6Var.a(ga6VarArr[i6]);
                    }
                }
                int length = ql6Var.f + 1 + (i6 - sl6.a.length);
                if (length >= 0) {
                    ga6[] ga6VarArr2 = ql6Var.e;
                    if (length < ga6VarArr2.length) {
                        ga6 ga6Var = ga6VarArr2[length];
                        ga6Var.getClass();
                        ql6Var.a(ga6Var);
                    }
                }
                w46.k(bjb.C(iF, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                ga6[] ga6VarArr3 = sl6.a;
                xt1 xt1VarE = ql6Var.e();
                sl6.a(xt1VarE);
                ql6Var.d(new ga6(xt1VarE, ql6Var.e()));
            } else if ((b & 64) == 64) {
                ql6Var.d(new ga6(ql6Var.c(ql6Var.f(i5, 63) - 1), ql6Var.e()));
            } else if ((b & 32) == 32) {
                int iF2 = ql6Var.f(i5, 31);
                ql6Var.a = iF2;
                if (iF2 < 0 || iF2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + ql6Var.a);
                }
                int i7 = ql6Var.h;
                if (iF2 < i7) {
                    if (iF2 == 0) {
                        ga6[] ga6VarArr4 = ql6Var.e;
                        ze0.H0(0, ga6VarArr4.length, null, ga6VarArr4);
                        ql6Var.f = ql6Var.e.length - 1;
                        ql6Var.g = 0;
                        ql6Var.h = 0;
                    } else {
                        ql6Var.b(i7 - iF2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                ga6[] ga6VarArr5 = sl6.a;
                xt1 xt1VarE2 = ql6Var.e();
                sl6.a(xt1VarE2);
                ql6Var.a(new ga6(xt1VarE2, ql6Var.e()));
            } else {
                ql6Var.a(new ga6(ql6Var.c(ql6Var.f(i5, 15) - 1), ql6Var.e()));
            }
        }
        ArrayList arrayList = ql6Var.b;
        List listY1 = ql2.y1(arrayList);
        arrayList.clear();
        ql6Var.c = 0L;
        return listY1;
    }

    public final void l(gi1 gi1Var, int i, int i2, int i3) throws Throwable {
        int i4;
        int i5;
        pm6 pm6Var;
        if (i3 == 0) {
            w46.k("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        boolean z2 = true;
        if ((i2 & 1) == 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            byte b = this.q.readByte();
            byte[] bArr = mhk.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            qyc qycVar = this.q;
            qycVar.l();
            qycVar.readByte();
            byte[] bArr2 = mhk.a;
            i5 = i - 5;
        } else {
            i5 = i;
        }
        List listI = i(e77.I(i5, i2, i4), i4, i2, i3);
        pm6 pm6Var2 = (pm6) gi1Var.u;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            nyg.c(pm6Var2.A, pm6Var2.u + '[' + i3 + "] onHeaders", 0L, new km6(pm6Var2, i3, listI, z2), 6);
            return;
        }
        synchronized (pm6Var2) {
            try {
                wm6 wm6VarG = pm6Var2.g(i3);
                if (wm6VarG != null) {
                    wm6VarG.j(ohk.g(listI), z2);
                    return;
                }
                if (pm6Var2.x || i3 <= pm6Var2.v || i3 % 2 == pm6Var2.w % 2) {
                    return;
                }
                pm6Var = pm6Var2;
                try {
                    wm6 wm6Var = new wm6(i3, pm6Var, false, z2, ohk.g(listI));
                    pm6Var.v = i3;
                    pm6Var.t.put(Integer.valueOf(i3), wm6Var);
                    nyg.c(pm6Var.y.d(), pm6Var.u + '[' + i3 + "] onStream", 0L, new tt(pm6Var, wm6Var, (byte) 21), 6);
                    return;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                pm6Var = pm6Var2;
            }
            Throwable th3 = th;
            throw th3;
        }
    }

    public final void m(gi1 gi1Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            w46.k("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        byte b = 0;
        if ((i2 & 8) != 0) {
            byte b2 = this.q.readByte();
            byte[] bArr = mhk.a;
            i4 = b2 & 255;
        } else {
            i4 = 0;
        }
        int iL = this.q.l() & Integer.MAX_VALUE;
        List listI = i(e77.I(i - 4, i2, i4), i4, i2, i3);
        pm6 pm6Var = (pm6) gi1Var.u;
        synchronized (pm6Var) {
            if (pm6Var.Q.contains(Integer.valueOf(iL))) {
                pm6Var.r(iL, zx4.v);
                return;
            }
            pm6Var.Q.add(Integer.valueOf(iL));
            nyg.c(pm6Var.A, pm6Var.u + '[' + iL + "] onRequest", 0L, new km6(pm6Var, iL, listI, b), 6);
        }
    }
}
