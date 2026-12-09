package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lc4 implements AutoCloseable {
    public static final z1d J = new z1d("[a-z0-9_-]{1,120}");
    public long A;
    public int B;
    public pyc C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public final jc4 I;
    public final p6b q;
    public final long t;
    public final p6b u;
    public final p6b v;
    public final p6b w;
    public final LinkedHashMap x;
    public final da3 y;
    public final Object z;

    public lc4(long j, wc7 wc7Var, p6b p6bVar) {
        this.q = p6bVar;
        this.t = j;
        if (j <= 0) {
            ds.i("maxSize <= 0");
            throw null;
        }
        this.u = p6bVar.e("journal");
        this.v = p6bVar.e("journal.tmp");
        this.w = p6bVar.e("journal.bkp");
        this.x = new LinkedHashMap(0, 0.75f, true);
        ufg ufgVarQ = jn4.q();
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        zb3 zb3Var = ac3.t;
        this.y = bv3.a(i53.G(ufgVarQ, gx3Var.i0(1)));
        this.z = new Object();
        this.I = new jc4(wc7Var);
    }

    public static void z(String str) {
        if (J.e(str)) {
            return;
        }
        ds.g(lra.p("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    public final void B() {
        synchronized (this.z) {
            pyc pycVar = this.C;
            if (pycVar != null) {
                pycVar.close();
            }
            pyc pycVar2 = new pyc(this.I.B(this.v, false));
            try {
                pycVar2.I("libcore.io.DiskLruCache");
                pycVar2.writeByte(10);
                pycVar2.I("1");
                pycVar2.writeByte(10);
                pycVar2.b0(3L);
                pycVar2.writeByte(10);
                pycVar2.b0(2L);
                pycVar2.writeByte(10);
                pycVar2.writeByte(10);
                for (ec4 ec4Var : this.x.values()) {
                    if (ec4Var.g != null) {
                        pycVar2.I("DIRTY");
                        pycVar2.writeByte(32);
                        pycVar2.I(ec4Var.a);
                        pycVar2.writeByte(10);
                    } else {
                        pycVar2.I("CLEAN");
                        pycVar2.writeByte(32);
                        pycVar2.I(ec4Var.a);
                        for (long j : ec4Var.b) {
                            pycVar2.writeByte(32);
                            pycVar2.b0(j);
                        }
                        pycVar2.writeByte(10);
                    }
                }
                try {
                    pycVar2.close();
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    pycVar2.close();
                } catch (Throwable th3) {
                    gq4.G(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
            boolean zP = this.I.p(this.u);
            jc4 jc4Var = this.I;
            if (zP) {
                jc4Var.c(this.u, this.w);
                this.I.c(this.v, this.u);
                this.I.l(this.w);
            } else {
                jc4Var.c(this.v, this.u);
            }
            this.C = new pyc(new u35(this.I.G(this.u), new d2(this, (byte) 16)));
            this.B = 0;
            this.D = false;
            this.H = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010c A[Catch: all -> 0x0119, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0013, B:12:0x001a, B:14:0x0022, B:16:0x0032, B:17:0x0037, B:20:0x003d, B:22:0x0057, B:24:0x0066, B:26:0x0076, B:28:0x007d, B:23:0x005b, B:32:0x009d, B:34:0x00a4, B:35:0x00a8, B:37:0x00b9, B:39:0x00bd, B:44:0x00f8, B:46:0x0103, B:50:0x010c, B:40:0x00d5, B:42:0x00ea, B:43:0x00f5, B:31:0x008d, B:53:0x0111, B:54:0x0118), top: B:58:0x0003 }] */
    public final void c(bc4 bc4Var, boolean z) {
        synchronized (this.z) {
            ec4 ec4Var = (ec4) bc4Var.c;
            if (!e77.i(ec4Var.g, bc4Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || ec4Var.f) {
                for (int i = 0; i < 2; i++) {
                    this.I.m((p6b) ec4Var.d.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((boolean[]) bc4Var.b)[i2] && !this.I.p((p6b) ec4Var.d.get(i2))) {
                        bc4Var.d(false);
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    p6b p6bVar = (p6b) ec4Var.d.get(i3);
                    p6b p6bVar2 = (p6b) ec4Var.c.get(i3);
                    boolean zP = this.I.p(p6bVar);
                    jc4 jc4Var = this.I;
                    if (zP) {
                        jc4Var.c(p6bVar, p6bVar2);
                    } else {
                        dq4.h(jc4Var, (p6b) ec4Var.c.get(i3));
                    }
                    long j = ec4Var.b[i3];
                    Long l = (Long) this.I.w(p6bVar2).e;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    ec4Var.b[i3] = jLongValue;
                    this.A = (this.A - j) + jLongValue;
                }
            }
            ec4Var.g = null;
            if (ec4Var.f) {
                w(ec4Var);
            } else {
                this.B++;
                pyc pycVar = this.C;
                pycVar.getClass();
                if (z || ec4Var.e) {
                    ec4Var.e = true;
                    pycVar.I("CLEAN");
                    pycVar.writeByte(32);
                    pycVar.I(ec4Var.a);
                    for (long j2 : ec4Var.b) {
                        pycVar.writeByte(32);
                        pycVar.b0(j2);
                    }
                    pycVar.writeByte(10);
                } else {
                    this.x.remove(ec4Var.a);
                    pycVar.I("REMOVE");
                    pycVar.writeByte(32);
                    pycVar.I(ec4Var.a);
                    pycVar.writeByte(10);
                }
                pycVar.flush();
                if (this.A > this.t) {
                    m();
                } else if (this.B >= 2000) {
                    m();
                }
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.z) {
            if (!this.E || this.F) {
                this.F = true;
            } else {
                for (ec4 ec4Var : (ec4[]) this.x.values().toArray(new ec4[0])) {
                    bc4 bc4Var = ec4Var.g;
                    if (bc4Var != null) {
                        ec4 ec4Var2 = (ec4) bc4Var.c;
                        if (e77.i(ec4Var2.g, bc4Var)) {
                            ec4Var2.f = true;
                        }
                    }
                }
                y();
                bv3.j(this.y, null);
                pyc pycVar = this.C;
                pycVar.getClass();
                pycVar.close();
                this.C = null;
                this.F = true;
            }
        }
    }

    public final bc4 g(String str) {
        synchronized (this.z) {
            if (this.F) {
                throw new IllegalStateException("cache is closed");
            }
            z(str);
            l();
            ec4 ec4Var = (ec4) this.x.get(str);
            if ((ec4Var != null ? ec4Var.g : null) == null && (ec4Var == null || ec4Var.h == 0)) {
                if (this.G || this.H) {
                    m();
                } else {
                    pyc pycVar = this.C;
                    pycVar.getClass();
                    pycVar.I("DIRTY");
                    pycVar.writeByte(32);
                    pycVar.I(str);
                    pycVar.writeByte(10);
                    pycVar.flush();
                    if (!this.D) {
                        if (ec4Var == null) {
                            ec4Var = new ec4(this, str);
                            this.x.put(str, ec4Var);
                        }
                        bc4 bc4Var = new bc4(this, ec4Var);
                        ec4Var.g = bc4Var;
                        return bc4Var;
                    }
                }
            }
            return null;
        }
    }

    public final gc4 i(String str) {
        gc4 gc4VarA;
        synchronized (this.z) {
            if (this.F) {
                throw new IllegalStateException("cache is closed");
            }
            z(str);
            l();
            ec4 ec4Var = (ec4) this.x.get(str);
            if (ec4Var == null || (gc4VarA = ec4Var.a()) == null) {
                return null;
            }
            this.B++;
            pyc pycVar = this.C;
            pycVar.getClass();
            pycVar.I("READ");
            pycVar.writeByte(32);
            pycVar.I(str);
            pycVar.writeByte(10);
            pycVar.flush();
            if (this.B >= 2000) {
                m();
            }
            return gc4VarA;
        }
    }

    public final void l() {
        synchronized (this.z) {
            if (!this.E) {
                this.I.l(this.v);
                if (this.I.p(this.w)) {
                    boolean zP = this.I.p(this.u);
                    jc4 jc4Var = this.I;
                    p6b p6bVar = this.w;
                    if (zP) {
                        jc4Var.l(p6bVar);
                    } else {
                        jc4Var.c(p6bVar, this.u);
                    }
                }
                if (this.I.p(this.u)) {
                    try {
                        r();
                        p();
                        this.E = true;
                    } catch (IOException unused) {
                        try {
                            close();
                            dq4.j(this.I, this.q);
                            this.F = false;
                            B();
                            this.E = true;
                        } catch (Throwable th) {
                            this.F = false;
                            throw th;
                        }
                    }
                } else {
                    B();
                    this.E = true;
                }
            }
        }
    }

    public final void m() {
        i53.A(this.y, null, null, new tf1(this, null, (byte) 6), 3);
    }

    public final void p() {
        Iterator it = this.x.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            ec4 ec4Var = (ec4) it.next();
            int i = 0;
            if (ec4Var.g == null) {
                while (i < 2) {
                    j += ec4Var.b[i];
                    i++;
                }
            } else {
                ec4Var.g = null;
                while (i < 2) {
                    p6b p6bVar = (p6b) ec4Var.c.get(i);
                    jc4 jc4Var = this.I;
                    jc4Var.m(p6bVar);
                    jc4Var.m((p6b) ec4Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.A = j;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    public final void r() throws Throwable {
        jc4 jc4Var = this.I;
        wc7 wc7Var = jc4Var.u;
        p6b p6bVar = this.u;
        qyc qycVar = new qyc(wc7Var.E(p6bVar));
        try {
            String strZ = qycVar.z(Long.MAX_VALUE);
            String strZ2 = qycVar.z(Long.MAX_VALUE);
            String strZ3 = qycVar.z(Long.MAX_VALUE);
            String strZ4 = qycVar.z(Long.MAX_VALUE);
            String strZ5 = qycVar.z(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strZ) || !"1".equals(strZ2) || !e77.i(String.valueOf(3), strZ3) || !e77.i(String.valueOf(2), strZ4) || strZ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strZ + ", " + strZ2 + ", " + strZ3 + ", " + strZ4 + ", " + strZ5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    v(qycVar.z(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.B = i - this.x.size();
                    if (qycVar.t()) {
                        this.C = new pyc(new u35(jc4Var.G(p6bVar), new d2(this, (byte) 16)));
                    } else {
                        B();
                    }
                    try {
                        qycVar.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th == null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                qycVar.close();
            } catch (Throwable th3) {
                gq4.G(th, th3);
            }
            if (th == null) {
                throw th;
            }
        }
    }

    public final void v(String str) throws IOException {
        String strSubstring;
        int iT0 = xcg.T0(str, ' ', 0, 6);
        if (iT0 == -1) {
            w46.k("unexpected journal line: ".concat(str));
            return;
        }
        int i = iT0 + 1;
        int iT1 = xcg.T0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.x;
        if (iT1 == -1) {
            strSubstring = str.substring(i);
            if (iT0 == 6 && edg.E0(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iT1);
        }
        Object ec4Var = linkedHashMap.get(strSubstring);
        if (ec4Var == null) {
            ec4Var = new ec4(this, strSubstring);
            linkedHashMap.put(strSubstring, ec4Var);
        }
        ec4 ec4Var2 = (ec4) ec4Var;
        if (iT1 == -1 || iT0 != 5 || !edg.E0(str, "CLEAN", false)) {
            if (iT1 == -1 && iT0 == 5 && edg.E0(str, "DIRTY", false)) {
                ec4Var2.g = new bc4(this, ec4Var2);
                return;
            } else {
                if (iT1 == -1 && iT0 == 4 && edg.E0(str, "READ", false)) {
                    return;
                }
                w46.k("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listL1 = xcg.l1(str.substring(iT1 + 1), new char[]{' '}, 6);
        ec4Var2.e = true;
        ec4Var2.g = null;
        if (listL1.size() != 2) {
            vbd.t("unexpected journal line: ", listL1);
            return;
        }
        try {
            int size = listL1.size();
            for (int i2 = 0; i2 < size; i2++) {
                ec4Var2.b[i2] = Long.parseLong((String) listL1.get(i2));
            }
        } catch (NumberFormatException unused) {
            vbd.t("unexpected journal line: ", listL1);
        }
    }

    public final void w(ec4 ec4Var) {
        pyc pycVar;
        int i = ec4Var.h;
        String str = ec4Var.a;
        if (i > 0 && (pycVar = this.C) != null) {
            pycVar.I("DIRTY");
            pycVar.writeByte(32);
            pycVar.I(str);
            pycVar.writeByte(10);
            pycVar.flush();
        }
        if (ec4Var.h > 0 || ec4Var.g != null) {
            ec4Var.f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.I.m((p6b) ec4Var.c.get(i2));
            long j = this.A;
            long[] jArr = ec4Var.b;
            this.A = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.B++;
        pyc pycVar2 = this.C;
        if (pycVar2 != null) {
            pycVar2.I("REMOVE");
            pycVar2.writeByte(32);
            pycVar2.I(str);
            pycVar2.writeByte(10);
            pycVar2.flush();
        }
        this.x.remove(str);
        if (this.B >= 2000) {
            m();
        }
    }

    public final void y() {
        while (this.A > this.t) {
            for (ec4 ec4Var : this.x.values()) {
                if (!ec4Var.f) {
                    w(ec4Var);
                }
            }
            return;
        }
        this.G = false;
    }
}
