package defpackage;

import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class ghk extends mb5 {
    public static final p6b x;
    public final p6b u;
    public final mb5 v;
    public final LinkedHashMap w;

    static {
        String str = p6b.t;
        x = bg2.m("/");
    }

    public ghk(p6b p6bVar, mb5 mb5Var, LinkedHashMap linkedHashMap) {
        mb5Var.getClass();
        this.u = p6bVar;
        this.v = mb5Var;
        this.w = linkedHashMap;
    }

    @Override // defpackage.mb5
    public final ssf B(p6b p6bVar, boolean z) throws IOException {
        p6bVar.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mb5
    public final l1g E(p6b p6bVar) throws Throwable {
        Throwable th;
        qyc qycVar;
        p6bVar.getClass();
        p6b p6bVar2 = x;
        p6bVar2.getClass();
        fhk fhkVar = (fhk) this.w.get(c.a(p6bVar2, p6bVar, true));
        if (fhkVar == null) {
            qp3.k("no such file: ", p6bVar);
            return null;
        }
        long j = fhkVar.f;
        uc7 uc7VarZ = this.v.z(this.u);
        try {
            qycVar = new qyc(uc7VarZ.c(fhkVar.h));
            try {
                uc7VarZ.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (uc7VarZ != null) {
                try {
                    uc7VarZ.close();
                } catch (Throwable th4) {
                    gq4.G(th3, th4);
                }
            }
            th = th3;
            qycVar = null;
        }
        if (th != null) {
            throw th;
        }
        qycVar.getClass();
        qsh.D(qycVar, null);
        if (fhkVar.g == 0) {
            return new fu7(qycVar, j, false);
        }
        return new fu7(new p07(new qyc(new fu7(qycVar, fhkVar.e, false)), new Inflater(true)), j, true);
    }

    public final List G(p6b p6bVar, boolean z) throws IOException {
        p6b p6bVar2 = x;
        p6bVar2.getClass();
        fhk fhkVar = (fhk) this.w.get(c.a(p6bVar2, p6bVar, true));
        if (fhkVar != null) {
            return ql2.y1(fhkVar.q);
        }
        if (!z) {
            return null;
        }
        vbd.t("not a directory: ", p6bVar);
        return null;
    }

    @Override // defpackage.mb5
    public final void c(p6b p6bVar, p6b p6bVar2) throws IOException {
        p6bVar.getClass();
        p6bVar2.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mb5
    public final void i(p6b p6bVar) throws IOException {
        p6bVar.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mb5
    public final void l(p6b p6bVar) throws IOException {
        p6bVar.getClass();
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.mb5
    public final List r(p6b p6bVar) throws IOException {
        List listG = G(p6bVar, true);
        listG.getClass();
        return listG;
    }

    @Override // defpackage.mb5
    public final List v(p6b p6bVar) {
        return G(p6bVar, false);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x010b  */
    @Override // defpackage.mb5
    public final pn3 y(p6b p6bVar) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        p6bVar.getClass();
        p6b p6bVar2 = x;
        p6bVar2.getClass();
        fhk fhkVarD = (fhk) this.w.get(c.a(p6bVar2, p6bVar, true));
        if (fhkVarD == null) {
            return null;
        }
        long j = fhkVarD.h;
        if (j != -1) {
            uc7 uc7VarZ = this.v.z(this.u);
            try {
                qyc qycVar = new qyc(uc7VarZ.c(j));
                try {
                    fhkVarD = qsh.D(qycVar, fhkVarD);
                    fhkVarD.getClass();
                    try {
                        qycVar.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        qycVar.close();
                    } catch (Throwable th5) {
                        gq4.G(th4, th5);
                    }
                    th2 = th4;
                    fhkVarD = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    uc7VarZ.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (uc7VarZ != null) {
                    try {
                        uc7VarZ.close();
                    } catch (Throwable th8) {
                        gq4.G(th7, th8);
                    }
                }
                th = th7;
                fhkVarD = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z = fhkVarD.b;
        boolean z2 = !z;
        Long lValueOf4 = z ? null : Long.valueOf(fhkVarD.f);
        Long l2 = fhkVarD.m;
        if (l2 != null) {
            lValueOf = Long.valueOf((l2.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num = fhkVarD.p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l3 = fhkVarD.k;
        if (l3 != null) {
            lValueOf2 = Long.valueOf((l3.longValue() / 10000) - 11644473600000L);
        } else {
            Integer num2 = fhkVarD.n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i = fhkVarD.j;
                if (i != -1) {
                    int i2 = fhkVarD.i;
                    if (i != -1) {
                        int i3 = (i >> 11) & 31;
                        int i4 = (i >> 5) & 63;
                        int i5 = (i & 31) << 1;
                        GregorianCalendar gregorianCalendar = new GregorianCalendar();
                        gregorianCalendar.set(14, 0);
                        gregorianCalendar.set(((i2 >> 9) & 127) + 1980, ((i2 >> 5) & 15) - 1, i2 & 31, i3, i4, i5);
                        lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                    } else {
                        lValueOf2 = null;
                    }
                } else {
                    lValueOf2 = null;
                }
            }
        }
        Long l4 = fhkVarD.l;
        if (l4 == null) {
            Integer num3 = fhkVarD.o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l = null;
            }
            return new pn3(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
        }
        lValueOf3 = Long.valueOf((l4.longValue() / 10000) - 11644473600000L);
        l = lValueOf3;
        return new pn3(z2, z, null, lValueOf4, lValueOf, lValueOf2, l);
    }

    @Override // defpackage.mb5
    public final uc7 z(p6b p6bVar) {
        throw new UnsupportedOperationException("not implemented yet!");
    }
}
