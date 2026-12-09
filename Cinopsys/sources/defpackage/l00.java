package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l00 implements wa9 {
    public final t00 a;
    public lib[] b;
    public lib[] c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final k00 h;
    public final k00 i;

    /* JADX WARN: Type inference failed for: r2v1, types: [k00] */
    /* JADX WARN: Type inference failed for: r2v2, types: [k00] */
    public l00(t00 t00Var) {
        this.a = t00Var;
        final byte b = 0;
        this.h = new gt5(this) { // from class: k00
            public final /* synthetic */ l00 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b2 = b;
                woi woiVar = woi.a;
                int i = 0;
                l00 l00Var = this.t;
                switch (b2) {
                    case 0:
                        kib kibVar = (kib) obj;
                        lib[] libVarArr = l00Var.b;
                        libVarArr.getClass();
                        int i2 = l00Var.d;
                        int i3 = l00Var.f;
                        int length = libVarArr.length;
                        while (i < length) {
                            lib libVar = libVarArr[i];
                            if (libVar != null) {
                                long jA = l00Var.a.b.a((((long) libVar.q) << 32) | (((long) libVar.t) & 4294967295L), (((long) i2) << 32) | (((long) i3) & 4294967295L), eh7.q);
                                kibVar.g(libVar, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f);
                            }
                            i++;
                            libVarArr = libVarArr;
                        }
                        break;
                    default:
                        kib kibVar2 = (kib) obj;
                        lib[] libVarArr2 = l00Var.c;
                        libVarArr2.getClass();
                        int i4 = l00Var.e;
                        int i5 = l00Var.g;
                        int length2 = libVarArr2.length;
                        while (i < length2) {
                            lib libVar2 = libVarArr2[i];
                            if (libVar2 != null) {
                                rg1 rg1Var = l00Var.a.b;
                                int i6 = libVar2.q;
                                long jA2 = rg1Var.a((((long) libVar2.t) & 4294967295L) | (((long) i6) << 32), (((long) i4) << 32) | (((long) i5) & 4294967295L), eh7.q);
                                kibVar2.g(libVar2, (int) (jA2 >> 32), (int) (jA2 & 4294967295L), 0.0f);
                            }
                            i++;
                            woiVar = woiVar;
                        }
                        break;
                }
                return woiVar;
            }
        };
        final byte b2 = 1;
        this.i = new gt5(this) { // from class: k00
            public final /* synthetic */ l00 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                woi woiVar = woi.a;
                int i = 0;
                l00 l00Var = this.t;
                switch (b3) {
                    case 0:
                        kib kibVar = (kib) obj;
                        lib[] libVarArr = l00Var.b;
                        libVarArr.getClass();
                        int i2 = l00Var.d;
                        int i3 = l00Var.f;
                        int length = libVarArr.length;
                        while (i < length) {
                            lib libVar = libVarArr[i];
                            if (libVar != null) {
                                long jA = l00Var.a.b.a((((long) libVar.q) << 32) | (((long) libVar.t) & 4294967295L), (((long) i2) << 32) | (((long) i3) & 4294967295L), eh7.q);
                                kibVar.g(libVar, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f);
                            }
                            i++;
                            libVarArr = libVarArr;
                        }
                        break;
                    default:
                        kib kibVar2 = (kib) obj;
                        lib[] libVarArr2 = l00Var.c;
                        libVarArr2.getClass();
                        int i4 = l00Var.e;
                        int i5 = l00Var.g;
                        int length2 = libVarArr2.length;
                        while (i < length2) {
                            lib libVar2 = libVarArr2[i];
                            if (libVar2 != null) {
                                rg1 rg1Var = l00Var.a.b;
                                int i6 = libVar2.q;
                                long jA2 = rg1Var.a((((long) libVar2.t) & 4294967295L) | (((long) i6) << 32), (((long) i4) << 32) | (((long) i5) & 4294967295L), eh7.q);
                                kibVar2.g(libVar2, (int) (jA2 >> 32), (int) (jA2 & 4294967295L), 0.0f);
                            }
                            i++;
                            woiVar = woiVar;
                        }
                        break;
                }
                return woiVar;
            }
        };
    }

    @Override // defpackage.wa9
    public final int a(w67 w67Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((sa9) list.get(0)).D(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((sa9) list.get(i2)).D(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        k3b k3bVar;
        int size = list.size();
        lib[] libVarArr = new lib[size];
        int size2 = list.size();
        long j2 = 0;
        for (int i = 0; i < size2; i++) {
            sa9 sa9Var = (sa9) list.get(i);
            Object objO = sa9Var.O();
            o00 o00Var = objO instanceof o00 ? (o00) objO : null;
            if (o00Var != null && ((Boolean) o00Var.q.getValue()).booleanValue()) {
                lib libVarI = sa9Var.I(j);
                long j3 = (((long) libVarI.q) << 32) | (((long) libVarI.t) & 4294967295L);
                libVarArr[i] = libVarI;
                j2 = j3;
            }
        }
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            sa9 sa9Var2 = (sa9) list.get(i2);
            if (libVarArr[i2] == null) {
                libVarArr[i2] = sa9Var2.I(j);
            }
        }
        if (ab9Var.u0()) {
            k3bVar = new k3b(Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)));
        } else {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                lib libVar = libVarArr[i5];
                if (libVar != null) {
                    Object objO2 = ((sa9) list.get(i5)).O();
                    o00 o00Var2 = objO2 instanceof o00 ? (o00) objO2 : null;
                    if (o00Var2 == null || !((Boolean) o00Var2.t.getValue()).booleanValue()) {
                        int i6 = libVar.q;
                        if (i6 > i3) {
                            i3 = i6;
                        }
                        int i7 = libVar.t;
                        if (i7 > i4) {
                            i4 = i7;
                        }
                    }
                }
            }
            k3bVar = new k3b(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        int iIntValue = ((Number) k3bVar.q).intValue();
        int iIntValue2 = ((Number) k3bVar.t).intValue();
        boolean zU0 = ab9Var.u0();
        np4 np4Var = np4.q;
        if (zU0) {
            this.b = libVarArr;
            this.d = iIntValue;
            this.f = iIntValue2;
            return ab9Var.a0(iIntValue, iIntValue2, np4Var, this.h);
        }
        this.a.c.setValue(new a57((((long) iIntValue) << 32) | (((long) iIntValue2) & 4294967295L)));
        this.c = libVarArr;
        this.e = iIntValue;
        this.g = iIntValue2;
        return ab9Var.a0(iIntValue, iIntValue2, np4Var, this.i);
    }

    @Override // defpackage.wa9
    public final int c(w67 w67Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((sa9) list.get(0)).u(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((sa9) list.get(i2)).u(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.wa9
    public final int d(w67 w67Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((sa9) list.get(0)).d(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((sa9) list.get(i2)).d(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.wa9
    public final int e(w67 w67Var, List list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((sa9) list.get(0)).e0(i));
            int i2 = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((sa9) list.get(i2)).e0(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
