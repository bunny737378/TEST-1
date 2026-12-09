package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class kc4 implements Closeable, Flushable {
    public static final z1d L = new z1d("[a-z0-9_-]{1,120}");
    public static final String M = "CLEAN";
    public static final String N = "DIRTY";
    public static final String O = "REMOVE";
    public static final String P = "READ";
    public int B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public long I;
    public final nyg J;
    public final p6b q;
    public final ic4 t;
    public final int u;
    public final p6b v;
    public final p6b w;
    public final p6b x;
    public long y;
    public pyc z;
    public final LinkedHashMap A = new LinkedHashMap(0, 0.75f, true);
    public final hc4 K = new hc4((Object) this, tb2.q(new StringBuilder(), ohk.b, " Cache"), (byte) 0);

    public kc4(wc7 wc7Var, p6b p6bVar, long j, oyg oygVar) {
        this.q = p6bVar;
        this.t = new ic4(wc7Var);
        this.u = (int) j;
        this.J = oygVar.d();
        if (j <= 0) {
            ds.i("maxSize <= 0");
            throw null;
        }
        this.v = p6bVar.e("journal");
        this.w = p6bVar.e("journal.tmp");
        this.x = p6bVar.e("journal.bkp");
    }

    public static void E(String str) {
        if (L.e(str)) {
            return;
        }
        ds.g(bjb.h('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    public final void B() {
        while (this.y > this.u) {
            for (Object obj : this.A.values()) {
                obj.getClass();
                dc4 dc4Var = (dc4) obj;
                if (!dc4Var.f) {
                    z(dc4Var);
                }
            }
            return;
        }
        this.G = false;
    }

    public final synchronized void c() {
        if (this.F) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.E || this.F) {
            this.F = true;
            return;
        }
        Collection collectionValues = this.A.values();
        collectionValues.getClass();
        for (dc4 dc4Var : (dc4[]) collectionValues.toArray(new dc4[0])) {
            dc4Var.getClass();
            bc4 bc4Var = dc4Var.g;
            if (bc4Var != null) {
                bc4Var.e();
            }
        }
        B();
        pyc pycVar = this.z;
        if (pycVar != null) {
            mhk.b(pycVar);
        }
        this.z = null;
        this.F = true;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.E) {
            c();
            B();
            pyc pycVar = this.z;
            pycVar.getClass();
            pycVar.flush();
        }
    }

    public final synchronized void g(bc4 bc4Var, boolean z) {
        dc4 dc4Var = (dc4) bc4Var.c;
        if (!e77.i(dc4Var.g, bc4Var)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z && !dc4Var.e) {
            for (int i = 0; i < 2; i++) {
                boolean[] zArr = (boolean[]) bc4Var.b;
                zArr.getClass();
                if (!zArr[i]) {
                    bc4Var.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.t.p((p6b) dc4Var.d.get(i))) {
                    bc4Var.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            p6b p6bVar = (p6b) dc4Var.d.get(i2);
            if (!z || dc4Var.f) {
                mhk.d(this.t, p6bVar);
            } else if (this.t.p(p6bVar)) {
                p6b p6bVar2 = (p6b) dc4Var.c.get(i2);
                this.t.c(p6bVar, p6bVar2);
                long j = dc4Var.b[i2];
                Long l = (Long) this.t.w(p6bVar2).e;
                long jLongValue = l != null ? l.longValue() : 0L;
                dc4Var.b[i2] = jLongValue;
                this.y = (this.y - j) + jLongValue;
            }
        }
        dc4Var.g = null;
        if (dc4Var.f) {
            z(dc4Var);
            return;
        }
        this.B++;
        pyc pycVar = this.z;
        pycVar.getClass();
        if (dc4Var.e || z) {
            dc4Var.e = true;
            pycVar.I(M);
            pycVar.writeByte(32);
            pycVar.I(dc4Var.a);
            for (long j2 : dc4Var.b) {
                pycVar.writeByte(32);
                pycVar.b0(j2);
            }
            pycVar.writeByte(10);
            if (z) {
                long j3 = this.I;
                this.I = 1 + j3;
                dc4Var.i = j3;
            }
        } else {
            this.A.remove(dc4Var.a);
            pycVar.I(O);
            pycVar.writeByte(32);
            pycVar.I(dc4Var.a);
            pycVar.writeByte(10);
        }
        pycVar.flush();
        if (this.y > this.u || p()) {
            this.J.d(this.K, 0L);
        }
    }

    public final synchronized bc4 i(String str, long j) {
        str.getClass();
        m();
        c();
        E(str);
        dc4 dc4Var = (dc4) this.A.get(str);
        if (j != -1 && (dc4Var == null || dc4Var.i != j)) {
            return null;
        }
        if ((dc4Var != null ? dc4Var.g : null) != null) {
            return null;
        }
        if (dc4Var != null && dc4Var.h != 0) {
            return null;
        }
        if (this.G || this.H) {
            this.J.d(this.K, 0L);
            return null;
        }
        pyc pycVar = this.z;
        pycVar.getClass();
        pycVar.I(N);
        pycVar.writeByte(32);
        pycVar.I(str);
        pycVar.writeByte(10);
        pycVar.flush();
        if (this.C) {
            return null;
        }
        if (dc4Var == null) {
            dc4Var = new dc4(this, str);
            this.A.put(str, dc4Var);
        }
        bc4 bc4Var = new bc4(this, dc4Var);
        dc4Var.g = bc4Var;
        return bc4Var;
    }

    public final synchronized fc4 l(String str) {
        str.getClass();
        m();
        c();
        E(str);
        dc4 dc4Var = (dc4) this.A.get(str);
        if (dc4Var == null) {
            return null;
        }
        fc4 fc4VarA = dc4Var.a();
        if (fc4VarA == null) {
            return null;
        }
        this.B++;
        pyc pycVar = this.z;
        pycVar.getClass();
        pycVar.I(P);
        pycVar.writeByte(32);
        pycVar.I(str);
        pycVar.writeByte(10);
        if (p()) {
            this.J.d(this.K, 0L);
        }
        return fc4VarA;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x00c1, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:12:0x0023, B:13:0x0027, B:14:0x002c, B:32:0x0068, B:34:0x0074, B:44:0x00b7, B:38:0x007f, B:40:0x00b0, B:42:0x00b4, B:43:0x00b6, B:31:0x0062, B:47:0x00be, B:23:0x0052, B:20:0x004b, B:39:0x00a6, B:16:0x003e), top: B:55:0x0003, inners: #0, #2, #5, #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00be A[Catch: all -> 0x00c1, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0003, B:8:0x000b, B:10:0x0015, B:12:0x0023, B:13:0x0027, B:14:0x002c, B:32:0x0068, B:34:0x0074, B:44:0x00b7, B:38:0x007f, B:40:0x00b0, B:42:0x00b4, B:43:0x00b6, B:31:0x0062, B:47:0x00be, B:23:0x0052, B:20:0x004b, B:39:0x00a6, B:16:0x003e), top: B:55:0x0003, inners: #0, #2, #5, #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized void m() {
        boolean z;
        TimeZone timeZone = ohk.a;
        if (this.E) {
            return;
        }
        if (this.t.p(this.x)) {
            boolean zP = this.t.p(this.v);
            ic4 ic4Var = this.t;
            p6b p6bVar = this.x;
            if (zP) {
                ic4Var.m(p6bVar);
            } else {
                ic4Var.c(p6bVar, this.v);
            }
        }
        ic4 ic4Var2 = this.t;
        p6b p6bVar2 = this.x;
        byte[] bArr = mhk.a;
        ic4Var2.getClass();
        p6bVar2.getClass();
        ssf ssfVarB = ic4Var2.B(p6bVar2, false);
        try {
            try {
                ic4Var2.u.l(p6bVar2);
                try {
                    ((jva) ssfVarB).close();
                } catch (Throwable unused) {
                }
                z = true;
            } catch (Throwable th) {
                th = th;
                th = th;
                if (th != null) {
                    throw th;
                }
                ic4Var2.u.l(p6bVar2);
                z = false;
            }
        } catch (IOException unused2) {
            ((jva) ssfVarB).close();
            th = null;
            th = th;
            if (th != null) {
                throw th;
            }
            ic4Var2.u.l(p6bVar2);
            z = false;
            this.D = z;
            if (this.t.p(this.v)) {
                try {
                    v();
                    r();
                    this.E = true;
                    return;
                } catch (IOException e) {
                    yib yibVar = yib.a;
                    yib.a.j(5, "DiskLruCache " + this.q + " is corrupt: " + e.getMessage() + ", removing", e);
                    try {
                        close();
                        mhk.c(this.t, this.q);
                        this.F = false;
                        y();
                        this.E = true;
                    } catch (Throwable th2) {
                        this.F = false;
                        throw th2;
                    }
                }
            }
            y();
            this.E = true;
        } catch (Throwable th3) {
            th = th3;
            try {
                ((jva) ssfVarB).close();
            } catch (Throwable th4) {
                gq4.G(th, th4);
            }
            if (th != null) {
                throw th;
            }
            ic4Var2.u.l(p6bVar2);
            z = false;
            this.D = z;
            if (this.t.p(this.v)) {
                v();
                r();
                this.E = true;
                return;
            }
            y();
            this.E = true;
        }
        this.D = z;
        if (this.t.p(this.v)) {
            v();
            r();
            this.E = true;
            return;
        }
        y();
        this.E = true;
    }

    public final boolean p() {
        int i = this.B;
        return i >= 2000 && i >= this.A.size();
    }

    public final void r() {
        p6b p6bVar = this.w;
        ic4 ic4Var = this.t;
        mhk.d(ic4Var, p6bVar);
        Iterator it = this.A.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            dc4 dc4Var = (dc4) next;
            int i = 0;
            if (dc4Var.g == null) {
                while (i < 2) {
                    this.y += dc4Var.b[i];
                    i++;
                }
            } else {
                dc4Var.g = null;
                while (i < 2) {
                    mhk.d(ic4Var, (p6b) dc4Var.c.get(i));
                    mhk.d(ic4Var, (p6b) dc4Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    public final void v() throws Throwable {
        ic4 ic4Var = this.t;
        p6b p6bVar = this.v;
        qyc qycVar = new qyc(ic4Var.E(p6bVar));
        try {
            String strZ = qycVar.z(Long.MAX_VALUE);
            String strZ2 = qycVar.z(Long.MAX_VALUE);
            String strZ3 = qycVar.z(Long.MAX_VALUE);
            String strZ4 = qycVar.z(Long.MAX_VALUE);
            String strZ5 = qycVar.z(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strZ) || !"1".equals(strZ2) || !e77.i(String.valueOf(201105), strZ3) || !e77.i(String.valueOf(2), strZ4) || strZ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strZ + ", " + strZ2 + ", " + strZ4 + ", " + strZ5 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    w(qycVar.z(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.B = i - this.A.size();
                    if (qycVar.t()) {
                        pyc pycVar = this.z;
                        if (pycVar != null) {
                            mhk.b(pycVar);
                        }
                        ic4Var.getClass();
                        p6bVar.getClass();
                        this.z = new pyc(new t35(ic4Var.G(p6bVar), new d2(this, (byte) 15)));
                    } else {
                        y();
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

    public final void w(String str) throws IOException {
        String strSubstring;
        int iT0 = xcg.T0(str, ' ', 0, 6);
        if (iT0 == -1) {
            w46.k("unexpected journal line: ".concat(str));
            return;
        }
        int i = iT0 + 1;
        int iT1 = xcg.T0(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.A;
        if (iT1 == -1) {
            strSubstring = str.substring(i);
            String str2 = O;
            if (iT0 == str2.length() && edg.E0(str, str2, false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iT1);
        }
        dc4 dc4Var = (dc4) linkedHashMap.get(strSubstring);
        if (dc4Var == null) {
            dc4Var = new dc4(this, strSubstring);
            linkedHashMap.put(strSubstring, dc4Var);
        }
        if (iT1 != -1) {
            String str3 = M;
            if (iT0 == str3.length() && edg.E0(str, str3, false)) {
                List listL1 = xcg.l1(str.substring(iT1 + 1), new char[]{' '}, 6);
                dc4Var.e = true;
                dc4Var.g = null;
                int size = listL1.size();
                dc4Var.j.getClass();
                if (size != 2) {
                    vbd.t("unexpected journal line: ", listL1);
                    return;
                }
                try {
                    int size2 = listL1.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        dc4Var.b[i2] = Long.parseLong((String) listL1.get(i2));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    vbd.t("unexpected journal line: ", listL1);
                    return;
                }
            }
        }
        if (iT1 == -1) {
            String str4 = N;
            if (iT0 == str4.length() && edg.E0(str, str4, false)) {
                dc4Var.g = new bc4(this, dc4Var);
                return;
            }
        }
        if (iT1 == -1) {
            String str5 = P;
            if (iT0 == str5.length() && edg.E0(str, str5, false)) {
                return;
            }
        }
        w46.k("unexpected journal line: ".concat(str));
    }

    public final synchronized void y() {
        pyc pycVar = this.z;
        if (pycVar != null) {
            pycVar.close();
        }
        pyc pycVar2 = new pyc(this.t.B(this.w, false));
        try {
            pycVar2.I("libcore.io.DiskLruCache");
            pycVar2.writeByte(10);
            pycVar2.I("1");
            pycVar2.writeByte(10);
            pycVar2.b0(201105L);
            pycVar2.writeByte(10);
            pycVar2.b0(2L);
            pycVar2.writeByte(10);
            pycVar2.writeByte(10);
            for (Object obj : this.A.values()) {
                obj.getClass();
                dc4 dc4Var = (dc4) obj;
                if (dc4Var.g != null) {
                    pycVar2.I(N);
                    pycVar2.writeByte(32);
                    pycVar2.I(dc4Var.a);
                    pycVar2.writeByte(10);
                } else {
                    pycVar2.I(M);
                    pycVar2.writeByte(32);
                    pycVar2.I(dc4Var.a);
                    for (long j : dc4Var.b) {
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
        boolean zP = this.t.p(this.v);
        ic4 ic4Var = this.t;
        if (zP) {
            ic4Var.c(this.v, this.x);
            this.t.c(this.w, this.v);
            mhk.d(this.t, this.x);
        } else {
            ic4Var.c(this.w, this.v);
        }
        pyc pycVar3 = this.z;
        if (pycVar3 != null) {
            mhk.b(pycVar3);
        }
        ic4 ic4Var2 = this.t;
        p6b p6bVar = this.v;
        ic4Var2.getClass();
        p6bVar.getClass();
        this.z = new pyc(new t35(ic4Var2.G(p6bVar), new d2(this, (byte) 15)));
        this.C = false;
        this.H = false;
    }

    public final void z(dc4 dc4Var) {
        pyc pycVar;
        String str = dc4Var.a;
        if (!this.D) {
            if (dc4Var.h > 0 && (pycVar = this.z) != null) {
                pycVar.I(N);
                pycVar.writeByte(32);
                pycVar.I(str);
                pycVar.writeByte(10);
                pycVar.flush();
            }
            if (dc4Var.h > 0 || dc4Var.g != null) {
                dc4Var.f = true;
                return;
            }
        }
        bc4 bc4Var = dc4Var.g;
        if (bc4Var != null) {
            bc4Var.e();
        }
        for (int i = 0; i < 2; i++) {
            mhk.d(this.t, (p6b) dc4Var.c.get(i));
            long j = this.y;
            long[] jArr = dc4Var.b;
            this.y = j - jArr[i];
            jArr[i] = 0;
        }
        this.B++;
        pyc pycVar2 = this.z;
        if (pycVar2 != null) {
            pycVar2.I(O);
            pycVar2.writeByte(32);
            pycVar2.I(str);
            pycVar2.writeByte(10);
        }
        this.A.remove(str);
        if (p()) {
            this.J.d(this.K, 0L);
        }
    }
}
