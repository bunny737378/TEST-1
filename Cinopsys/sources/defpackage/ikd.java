package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ikd implements hkd {
    public final gt5 q;
    public final y3a t;
    public y3a u;

    public ikd(gt5 gt5Var, Map map) {
        y3a y3aVar;
        this.q = gt5Var;
        if (map == null || map.isEmpty()) {
            y3aVar = null;
        } else {
            y3aVar = new y3a(map.size());
            for (Map.Entry entry : map.entrySet()) {
                y3aVar.m(entry.getKey(), entry.getValue());
            }
        }
        this.t = y3aVar;
    }

    @Override // defpackage.hkd
    public final gkd a(et5 et5Var, String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!jn4.P(str.charAt(i))) {
                y3a y3aVar = this.u;
                if (y3aVar == null) {
                    long[] jArr = cod.a;
                    y3aVar = new y3a();
                    this.u = y3aVar;
                }
                Object objG = y3aVar.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    y3aVar.m(str, objG);
                }
                ((List) objG).add(et5Var);
                return new fsc(y3aVar, str, et5Var, (byte) 2);
            }
        }
        ds.i("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.hkd
    public final boolean c(Object obj) {
        return ((Boolean) this.q.j(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2 A[LOOP:0: B:22:0x0035->B:52:0x00d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7 A[SYNTHETIC] */
    @Override // defpackage.hkd
    public final Map d() {
        int i;
        int i2;
        int i3 = 0;
        y3a y3aVar = this.t;
        if (y3aVar != null) {
            i = y3aVar.e;
        } else {
            if (this.u == null) {
                return np4.q;
            }
            i = 0;
        }
        y3a y3aVar2 = this.u;
        y3a y3aVar3 = new y3a(i + (y3aVar2 != null ? y3aVar2.e : 0));
        if (y3aVar != null) {
            y3aVar3.j(y3aVar);
        }
        y3a y3aVar4 = this.u;
        if (y3aVar4 != null) {
            Object[] objArr = y3aVar4.b;
            Object[] objArr2 = y3aVar4.c;
            long[] jArr = y3aVar4.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = i3;
                        while (i7 < i6) {
                            if ((255 & j) < 128) {
                                int i8 = (i4 << 3) + i7;
                                Object obj = objArr[i8];
                                List list = (List) objArr2[i8];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objB = ((et5) list.get(i3)).b();
                                    if (objB == null) {
                                        continue;
                                    } else {
                                        if (!c(objB)) {
                                            w46.h(bf3.A(objB));
                                            return null;
                                        }
                                        y3aVar3.m(str, bn1.N(objB));
                                    }
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        int i9 = i3;
                                        Object objB2 = ((et5) list.get(i3)).b();
                                        if (objB2 != null && !c(objB2)) {
                                            w46.h(bf3.A(objB2));
                                            return null;
                                        }
                                        arrayList.add(objB2);
                                        i3 = i9 + 1;
                                    }
                                    y3aVar3.m(str, arrayList);
                                }
                            } else {
                                i2 = i5;
                            }
                            j >>= i2;
                            i7++;
                            i5 = i2;
                            i3 = 0;
                        }
                        if (i6 == i5) {
                            if (i4 != length) {
                                i4++;
                                i3 = 0;
                            }
                        }
                    } else if (i4 != length) {
                        i4++;
                        i3 = 0;
                    }
                }
            }
        }
        return new dod(y3aVar3);
    }

    @Override // defpackage.hkd
    public final Object e(String str) {
        y3a y3aVar = this.t;
        List list = y3aVar != null ? (List) y3aVar.k(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && y3aVar != null) {
            List listSubList = list.subList(1, list.size());
            int iF = y3aVar.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = y3aVar.c;
            Object obj = objArr[iF];
            y3aVar.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
