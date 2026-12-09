package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class wyf implements Iterable, zc7 {
    public static final wyf w = new wyf(0, 0, 0, null);
    public final long q;
    public final long t;
    public final long u;
    public final long[] v;

    public wyf(long j, long j2, long j3, long[] jArr) {
        this.q = j;
        this.t = j2;
        this.u = j3;
        this.v = jArr;
    }

    public final wyf b(wyf wyfVar) {
        long[] jArr;
        wyf wyfVarD = this;
        wyf wyfVar2 = w;
        if (wyfVar != wyfVar2) {
            if (wyfVarD == wyfVar2) {
                return wyfVar2;
            }
            long j = wyfVar.u;
            long j2 = wyfVar.u;
            long[] jArr2 = wyfVar.v;
            long j3 = wyfVar.t;
            long j4 = wyfVar.q;
            long j5 = wyfVarD.u;
            if (j != j5 || jArr2 != (jArr = wyfVarD.v)) {
                if (jArr2 != null) {
                    for (long j6 : jArr2) {
                        wyfVarD = wyfVarD.d(j6);
                    }
                }
                if (j3 != 0) {
                    for (int i = 0; i < 64; i++) {
                        if (((1 << i) & j3) != 0) {
                            wyfVarD = wyfVarD.d(((long) i) + j2);
                        }
                    }
                }
                if (j4 != 0) {
                    for (int i2 = 0; i2 < 64; i2++) {
                        if (((1 << i2) & j4) != 0) {
                            wyfVarD = wyfVarD.d(((long) i2) + j2 + 64);
                        }
                    }
                }
                return wyfVarD;
            }
            long j7 = ~j4;
            long j8 = wyfVarD.q;
            long j9 = j7 & j8;
            long j10 = ~j3;
            long j11 = wyfVarD.t;
            long j12 = j10 & j11;
            if (j9 == 0 && j12 == 0 && jArr == null) {
                return wyfVar2;
            }
            if (j9 != j8 || j12 != j11) {
                return new wyf(j9, j12, j5, jArr);
            }
        }
        return wyfVarD;
    }

    public final wyf d(long j) {
        int i;
        long[] jArr;
        long j2 = j - this.u;
        int iT = e77.t(j2, 0L);
        long[] jArr2 = this.v;
        long j3 = this.t;
        if (iT >= 0 && e77.t(j2, 64L) < 0) {
            long j4 = 1 << ((int) j2);
            if ((j3 & j4) != 0) {
                long j5 = j3 & (~j4);
                long j6 = this.q;
                if (j6 != 0 || j5 != 0 || jArr2 != null) {
                    return new wyf(j6, j5, this.u, this.v);
                }
                return w;
            }
            return this;
        }
        if (e77.t(j2, 64L) >= 0 && e77.t(j2, 128L) < 0) {
            long j7 = 1 << (((int) j2) - 64);
            long j8 = this.q;
            if ((j8 & j7) != 0) {
                long j9 = j8 & (~j7);
                if (j9 != 0 || j3 != 0 || jArr2 != null) {
                    return new wyf(j9, this.t, this.u, this.v);
                }
                return w;
            }
            return this;
        }
        if (e77.t(j2, 0L) < 0 && jArr2 != null && (i = d26.i(jArr2, j)) >= 0) {
            int length = jArr2.length;
            int i2 = length - 1;
            if (i2 == 0) {
                jArr = null;
            } else {
                long[] jArr3 = new long[i2];
                if (i > 0) {
                    ze0.B0(jArr2, jArr3, 0, 0, i);
                }
                if (i < i2) {
                    ze0.B0(jArr2, jArr3, i, i + 1, length);
                }
                jArr = jArr3;
            }
            long j10 = this.q;
            if (j10 != 0 || j3 != 0 || jArr != null) {
                return new wyf(j10, this.t, this.u, jArr);
            }
            return w;
        }
        return this;
    }

    public final boolean f(long j) {
        long[] jArr;
        long j2 = j - this.u;
        if (e77.t(j2, 0L) >= 0 && e77.t(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.t) != 0;
        }
        if (e77.t(j2, 64L) < 0 || e77.t(j2, 128L) >= 0) {
            return e77.t(j2, 0L) <= 0 && (jArr = this.v) != null && d26.i(jArr, j) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.q) != 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return e9e.v(new vyf(this, null));
    }

    public final wyf l(wyf wyfVar) {
        wyf wyfVarM;
        long[] jArr;
        wyf wyfVarM2 = this;
        wyf wyfVar2 = w;
        if (wyfVar != wyfVar2) {
            if (wyfVarM2 == wyfVar2) {
                return wyfVar;
            }
            long j = wyfVar.u;
            long j2 = wyfVar.u;
            long[] jArr2 = wyfVar.v;
            long j3 = wyfVar.t;
            long j4 = wyfVar.q;
            long j5 = wyfVarM2.u;
            long j6 = wyfVarM2.t;
            long j7 = wyfVarM2.q;
            if (j != j5 || jArr2 != (jArr = wyfVarM2.v)) {
                int i = 0;
                long[] jArr3 = wyfVarM2.v;
                if (jArr3 != null) {
                    if (jArr2 != null) {
                        for (long j8 : jArr2) {
                            wyfVarM2 = wyfVarM2.m(j8);
                        }
                    }
                    if (j3 != 0) {
                        for (int i2 = 0; i2 < 64; i2++) {
                            if (((1 << i2) & j3) != 0) {
                                wyfVarM2 = wyfVarM2.m(((long) i2) + j2);
                            }
                        }
                    }
                    if (j4 != 0) {
                        while (i < 64) {
                            if (((1 << i) & j4) != 0) {
                                wyfVarM2 = wyfVarM2.m(((long) i) + j2 + 64);
                            }
                            i++;
                        }
                    }
                    return wyfVarM2;
                }
                if (jArr3 != null) {
                    wyfVarM = wyfVar;
                    for (long j9 : jArr3) {
                        wyfVarM = wyfVarM.m(j9);
                    }
                } else {
                    wyfVarM = wyfVar;
                }
                long j10 = wyfVarM2.u;
                if (j6 != 0) {
                    for (int i3 = 0; i3 < 64; i3++) {
                        if ((j6 & (1 << i3)) != 0) {
                            wyfVarM = wyfVarM.m(((long) i3) + j10);
                        }
                    }
                }
                if (j7 != 0) {
                    while (i < 64) {
                        if (((1 << i) & j7) != 0) {
                            wyfVarM = wyfVarM.m(((long) i) + j10 + 64);
                        }
                        i++;
                    }
                }
                return wyfVarM;
            }
            long j11 = j7 | j4;
            long j12 = j6 | j3;
            if (j11 != j7 || j12 != j6) {
                return (j11 == j4 && j12 == j3) ? wyfVar : new wyf(j11, j12, j5, jArr);
            }
        }
        return wyfVarM2;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0147  */
    public final wyf m(long j) {
        long j2;
        long[] jArr;
        long[] jArr2;
        ehd ehdVar;
        e3a e3aVar;
        long j3 = this.u;
        long j4 = j - j3;
        int iT = e77.t(j4, 0L);
        long j5 = this.t;
        if (iT < 0 || e77.t(j4, 64L) >= 0) {
            int iT2 = e77.t(j4, 64L);
            long j6 = 0;
            long j7 = this.q;
            if (iT2 < 0 || e77.t(j4, 128L) >= 0) {
                int iT3 = e77.t(j4, 128L);
                long[] jArr3 = this.v;
                if (iT3 >= 0) {
                    if (j7 == 0 && j5 == 0 && jArr3 == null) {
                        long j8 = (j / 64) << 6;
                        return new wyf(0L, 1 << ((int) (j - j8)), j8, null);
                    }
                    long j9 = j / 64;
                    int i = 0;
                    long j10 = (j9 - 1) << 6;
                    ehd ehdVar2 = null;
                    while (true) {
                        if (e77.t(j3, j10) >= 0) {
                            i = i;
                            j6 = j5;
                            j2 = j3;
                            break;
                        }
                        if (j5 != 0) {
                            if (ehdVar2 == null) {
                                ehdVar = new ehd();
                                if (jArr3 != null) {
                                    long[] jArrCopyOf = Arrays.copyOf(jArr3, jArr3.length);
                                    e3aVar = new e3a(jArrCopyOf.length);
                                    e3aVar.c(e3aVar.b, jArrCopyOf);
                                } else {
                                    e3aVar = new e3a();
                                }
                                ehdVar.q = e3aVar;
                            } else {
                                j3 = j3;
                                i = i;
                                ehdVar = ehdVar2;
                            }
                            for (int i2 = i; i2 < 64; i2++) {
                                if (((1 << i2) & j5) != 0) {
                                    ((e3a) ehdVar.q).a(j3 + ((long) i2));
                                }
                            }
                            ehdVar2 = ehdVar;
                        } else {
                            j3 = j3;
                            i = i;
                        }
                        if (j7 == 0) {
                            j2 = j9 << 6;
                            break;
                        }
                        j3 += 64;
                        j5 = j7;
                        j7 = 0;
                        i = i;
                    }
                    ehd ehdVar3 = ehdVar2;
                    int i3 = (int) (j - j2);
                    if (i3 < 64) {
                        j6 |= 1 << i3;
                    } else {
                        j7 |= 1 << (i3 - 64);
                    }
                    long j11 = j7;
                    long j12 = j6;
                    if (ehdVar3 == null) {
                        jArr = jArr3;
                    } else {
                        e3a e3aVar2 = (e3a) ehdVar3.q;
                        int i4 = e3aVar2.b;
                        if (i4 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr4 = new long[i4];
                            long[] jArr5 = e3aVar2.a;
                            for (int i5 = i; i5 < i4; i5++) {
                                jArr4[i5] = jArr5[i5];
                            }
                            jArr2 = jArr4;
                        }
                        if (jArr2 != null) {
                            jArr = jArr2;
                        } else {
                            jArr = jArr3;
                        }
                    }
                    return new wyf(j11, j12, j2, jArr);
                }
                if (jArr3 == null) {
                    return new wyf(this.q, this.t, this.u, new long[]{j});
                }
                int i6 = d26.i(jArr3, j);
                if (i6 < 0) {
                    int i7 = -(i6 + 1);
                    int length = jArr3.length;
                    long[] jArr6 = new long[length + 1];
                    ze0.B0(jArr3, jArr6, 0, 0, i7);
                    ze0.B0(jArr3, jArr6, i7 + 1, i7, length);
                    jArr6[i7] = j;
                    return new wyf(this.q, this.t, this.u, jArr6);
                }
            } else {
                long j13 = 1 << (((int) j4) - 64);
                if ((j7 & j13) == 0) {
                    return new wyf(j7 | j13, this.t, this.u, this.v);
                }
            }
        } else {
            long j14 = 1 << ((int) j4);
            if ((j5 & j14) == 0) {
                return new wyf(this.q, j5 | j14, this.u, this.v);
            }
        }
        return this;
    }

    public final String toString() {
        String string = super.toString();
        ArrayList arrayList = new ArrayList(rl2.t0(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return string + " [" + sb.toString() + "]";
    }
}
