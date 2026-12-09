package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w7e implements l8e, Iterable, zc7 {
    public final y3a q;
    public Map t;
    public boolean u;
    public boolean v;

    public w7e() {
        long[] jArr = cod.a;
        this.q = new y3a();
    }

    @Override // defpackage.l8e
    public final void b(k8e k8eVar, Object obj) {
        boolean z = obj instanceof k4;
        y3a y3aVar = this.q;
        if (z && y3aVar.c(k8eVar)) {
            Object objG = y3aVar.g(k8eVar);
            objG.getClass();
            k4 k4Var = (k4) objG;
            k4 k4Var2 = (k4) obj;
            String str = k4Var2.a;
            if (str == null) {
                str = k4Var.a;
            }
            qt5 qt5Var = k4Var2.b;
            if (qt5Var == null) {
                qt5Var = k4Var.b;
            }
            y3aVar.m(k8eVar, new k4(str, qt5Var));
        } else {
            y3aVar.m(k8eVar, obj);
        }
        k8eVar.getClass();
    }

    public final Object d(k8e k8eVar) {
        Object objG = this.q.g(k8eVar);
        if (objG != null) {
            return objG;
        }
        qp3.h(k8eVar, " - consider getOrElse or getOrNull", "Key not present: ");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w7e)) {
            return false;
        }
        w7e w7eVar = (w7e) obj;
        return this.q.equals(w7eVar.q) && this.u == w7eVar.u && this.v == w7eVar.v;
    }

    public final void f(w7e w7eVar) {
        y3a y3aVar = w7eVar.q;
        Object[] objArr = y3aVar.b;
        Object[] objArr2 = y3aVar.c;
        long[] jArr = y3aVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        k8e k8eVar = (k8e) obj;
                        y3a y3aVar2 = this.q;
                        Object objG = y3aVar2.g(k8eVar);
                        k8eVar.getClass();
                        Object objP = k8eVar.b.p(objG, obj2);
                        if (objP != null) {
                            y3aVar2.m(k8eVar, objP);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.v) + tb2.d(this.q.hashCode() * 31, 31, this.u);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.t;
        if (map == null) {
            y3a y3aVar = this.q;
            fk8 fk8Var = y3aVar.f;
            if (fk8Var == null) {
                fk8Var = new fk8(y3aVar);
                y3aVar.f = fk8Var;
            }
            map = fk8Var;
            this.t = map;
        }
        return map.entrySet().iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
      0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.u) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.v) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        y3a y3aVar = this.q;
        Object[] objArr = y3aVar.b;
        Object[] objArr2 = y3aVar.c;
        long[] jArr = y3aVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((k8e) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return dr4.U(this) + "{ " + ((Object) sb) + " }";
    }
}
