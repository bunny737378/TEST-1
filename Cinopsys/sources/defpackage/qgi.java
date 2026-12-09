package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class qgi {
    public final znk a;
    public final qgi b;
    public final f4b c;
    public final f4b e;
    public final f4b h;
    public final kzf i;
    public final kzf j;
    public final f4b k;
    public final m14 l;
    public final f4b d = tl8.B(null);
    public final d4b f = new d4b(0);
    public final d4b g = new d4b(Long.MIN_VALUE);

    public qgi(znk znkVar, qgi qgiVar) {
        this.a = znkVar;
        this.b = qgiVar;
        this.c = tl8.B(znkVar.q());
        this.e = tl8.B(new mgi(znkVar.q(), znkVar.q()));
        Boolean bool = Boolean.FALSE;
        this.h = tl8.B(bool);
        this.i = new kzf();
        this.j = new kzf();
        this.k = tl8.B(bool);
        this.l = gzf.a(new t5a(this, (byte) 1));
        znkVar.y(this);
    }

    public final void a(Object obj, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-1493585151);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(obj) : uu5Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(this) ? 32 : 16;
        }
        if (!uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.b0();
        } else if (h()) {
            uu5Var.i0(467722849);
            uu5Var.r(false);
        } else {
            uu5Var.i0(466062241);
            s(obj);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = gzf.a(new t5a(this, b));
                uu5Var.t0(objT);
            }
            if (((Boolean) ((d5g) objT).getValue()).booleanValue()) {
                uu5Var.i0(466470356);
                Object objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = jn4.B(uu5Var);
                    uu5Var.t0(objT2);
                }
                hc3 hc3Var = (hc3) objT2;
                boolean zI = uu5Var.i(hc3Var) | (i3 == 32);
                Object objT3 = uu5Var.T();
                if (zI || objT3 == jy1Var) {
                    objT3 = new i2b(hc3Var, this, (byte) 14);
                    uu5Var.t0(objT3);
                }
                jn4.d(hc3Var, this, (gt5) objT3, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(467712929);
                uu5Var.r(false);
            }
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yy2((Object) this, obj, i, (byte) 7);
        }
    }

    public final long b() {
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((ngi) w2Var.get(i)).D.h());
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((qgi) w2Var2.get(i2)).b());
        }
        return jMax;
    }

    public final void c() {
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            ngi ngiVar = (ngi) w2Var.get(i);
            ngiVar.x = null;
            ngiVar.w = null;
            ngiVar.A = false;
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((qgi) w2Var2.get(i2)).c();
        }
    }

    public final boolean d() {
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            if (((ngi) w2Var.get(i)).w != null) {
                return true;
            }
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((qgi) w2Var2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        qgi qgiVar = this.b;
        return qgiVar != null ? qgiVar.e() : this.f.h();
    }

    public final lgi f() {
        return (lgi) this.e.getValue();
    }

    public final boolean g() {
        return this.g.h() != Long.MIN_VALUE;
    }

    public final boolean h() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final void i(long j, boolean z) {
        d4b d4bVar = this.g;
        long jH = d4bVar.h();
        znk znkVar = this.a;
        if (jH == Long.MIN_VALUE) {
            d4bVar.i(j);
            ((f4b) znkVar.q).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((f4b) znkVar.q).getValue()).booleanValue()) {
            ((f4b) znkVar.q).setValue(Boolean.TRUE);
        }
        p(false);
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            ngi ngiVar = (ngi) w2Var.get(i);
            f4b f4bVar = ngiVar.y;
            f4b f4bVar2 = ngiVar.y;
            if (!((Boolean) f4bVar.getValue()).booleanValue()) {
                long jC = z ? ngiVar.b().c() : j;
                ngiVar.e(ngiVar.b().g(jC));
                ngiVar.C = ngiVar.b().e(jC);
                if (ngiVar.b().f(jC)) {
                    f4bVar2.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) f4bVar2.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            qgi qgiVar = (qgi) w2Var2.get(i2);
            f4b f4bVar3 = qgiVar.c;
            znk znkVar2 = qgiVar.a;
            if (!e77.i(f4bVar3.getValue(), znkVar2.q())) {
                qgiVar.i(j, z);
            }
            if (!e77.i(qgiVar.c.getValue(), znkVar2.q())) {
                z2 = false;
            }
        }
        if (z2) {
            j();
        }
    }

    public final void j() {
        this.g.i(Long.MIN_VALUE);
        znk znkVar = this.a;
        if (znkVar instanceof f4a) {
            znkVar.x(this.c.getValue());
        }
        o(0L);
        ((f4b) znkVar.q).setValue(Boolean.FALSE);
        kzf kzfVar = this.j;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            ((qgi) w2Var.get(i)).j();
        }
    }

    public final void k(float f) {
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            ngi ngiVar = (ngi) w2Var.get(i);
            ngiVar.getClass();
            if (f == -4.0f || f == -5.0f) {
                cyg cygVar = ngiVar.x;
                if (cygVar != null) {
                    ngiVar.b().a(cygVar.c);
                    ngiVar.w = null;
                    ngiVar.x = null;
                }
                Object obj = f == -4.0f ? ngiVar.b().d : ngiVar.b().c;
                ngiVar.b().a(obj);
                ngiVar.b().i(obj);
                ngiVar.e(obj);
                ngiVar.D.i(ngiVar.b().c());
            } else {
                ngiVar.z.i(f);
            }
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((qgi) w2Var2.get(i2)).k(f);
        }
    }

    public final void l(Object obj, Object obj2) {
        this.g.i(Long.MIN_VALUE);
        znk znkVar = this.a;
        ((f4b) znkVar.q).setValue(Boolean.FALSE);
        boolean zH = h();
        f4b f4bVar = this.c;
        if (!zH || !e77.i(znkVar.q(), obj) || !e77.i(f4bVar.getValue(), obj2)) {
            if (!e77.i(znkVar.q(), obj) && (znkVar instanceof f4a)) {
                znkVar.x(obj);
            }
            f4bVar.setValue(obj2);
            this.k.setValue(Boolean.TRUE);
            this.e.setValue(new mgi(obj, obj2));
        }
        kzf kzfVar = this.j;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            qgi qgiVar = (qgi) w2Var.get(i);
            qgiVar.getClass();
            if (qgiVar.h()) {
                qgiVar.l(qgiVar.a.q(), qgiVar.c.getValue());
            }
        }
        kzf kzfVar2 = this.i;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((ngi) w2Var2.get(i2)).d(0L);
        }
    }

    public final void m(long j) {
        d4b d4bVar = this.g;
        if (d4bVar.h() == Long.MIN_VALUE) {
            d4bVar.i(j);
        }
        o(j);
        p(false);
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            ((ngi) w2Var.get(i)).d(j);
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            qgi qgiVar = (qgi) w2Var2.get(i2);
            if (!e77.i(qgiVar.c.getValue(), qgiVar.a.q())) {
                qgiVar.m(j);
            }
        }
    }

    public final void n(f5e f5eVar) {
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            ngi ngiVar = (ngi) w2Var.get(i);
            f4b f4bVar = ngiVar.B;
            if (!e77.i(ngiVar.b().c, ngiVar.b().d)) {
                ngiVar.x = ngiVar.b();
                ngiVar.w = f5eVar;
            }
            ngiVar.v.setValue(new cyg(ngiVar.F, ngiVar.q, f4bVar.getValue(), f4bVar.getValue(), ngiVar.C.c()));
            ngiVar.D.i(ngiVar.b().c());
            ngiVar.A = true;
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((qgi) w2Var2.get(i2)).n(f5eVar);
        }
    }

    public final void o(long j) {
        if (this.b == null) {
            this.f.i(j);
        }
    }

    public final void p(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }

    public final void q() {
        cyg cygVar;
        kzf kzfVar = this.i;
        kzfVar.getClass();
        w2 w2Var = tl8.q(kzfVar).c;
        int size = w2Var.size();
        for (int i = 0; i < size; i++) {
            ngi ngiVar = (ngi) w2Var.get(i);
            f5e f5eVar = ngiVar.w;
            if (f5eVar != null && (cygVar = ngiVar.x) != null) {
                long jS = ul8.S(f5eVar.c() * ((double) f5eVar.g()));
                Object objG = cygVar.g(jS);
                if (ngiVar.A) {
                    ngiVar.b().i(objG);
                }
                ngiVar.b().a(objG);
                ngiVar.D.i(ngiVar.b().c());
                if (ngiVar.z.h() == -2.0f || ngiVar.A) {
                    ngiVar.e(objG);
                } else {
                    ngiVar.d(ngiVar.G.e());
                }
                if (jS >= f5eVar.c()) {
                    ngiVar.w = null;
                    ngiVar.x = null;
                } else {
                    f5eVar.j(false);
                }
            }
        }
        kzf kzfVar2 = this.j;
        kzfVar2.getClass();
        w2 w2Var2 = tl8.q(kzfVar2).c;
        int size2 = w2Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((qgi) w2Var2.get(i2)).q();
        }
    }

    public final void r(Object obj) {
        f4b f4bVar = this.d;
        Object value = f4bVar.getValue();
        znk znkVar = this.a;
        f4b f4bVar2 = this.c;
        boolean z = value != null && obj == null && e77.i(f4bVar2.getValue(), znkVar.q());
        f4bVar.setValue(obj);
        if (z) {
            this.e.setValue(new mgi(value, f4bVar2.getValue()));
            znkVar.x(value);
            if (!g()) {
                p(true);
            }
            kzf kzfVar = this.i;
            kzfVar.getClass();
            w2 w2Var = tl8.q(kzfVar).c;
            int size = w2Var.size();
            for (int i = 0; i < size; i++) {
                ((ngi) w2Var.get(i)).z.i(-2.0f);
            }
        }
    }

    public final void s(Object obj) {
        f4b f4bVar = this.c;
        Object value = f4bVar.getValue();
        if (e77.i(value, obj)) {
            return;
        }
        this.e.setValue(new mgi(value, obj));
        this.a.x(value);
        f4bVar.setValue(obj);
        if (!g()) {
            p(true);
        }
        List listY1 = ql2.y1(this.i);
        int size = listY1.size();
        for (int i = 0; i < size; i++) {
            ((ngi) listY1.get(i)).z.i(-2.0f);
        }
    }

    public final String toString() {
        kzf kzfVar = this.i;
        int size = kzfVar.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((ngi) kzfVar.get(i)) + ", ";
        }
        return str;
    }
}
