package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class wuf extends ybd implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ Iterator C;
    public final /* synthetic */ boolean D;
    public Object u;
    public Iterator v;
    public int w;
    public int x;
    public byte y;
    public /* synthetic */ ja3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wuf(int i, int i2, Iterator it, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = i;
        this.B = i2;
        this.C = it;
        this.D = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((wuf) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        wuf wufVar = new wuf(this.A, this.B, this.C, this.D, ja3Var);
        wufVar.z = (ja3) obj;
        return wufVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x010f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:59:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0162  */
    /* JADX WARN: Code duplicated, block: B:74:0x0168  */
    /* JADX WARN: Code duplicated, block: B:78:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x008b A[SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        int i2;
        int i3;
        Iterator it;
        nfd nfdVar;
        ArrayList arrayList;
        int i4;
        Iterator it2;
        int i5;
        Object next;
        int i6;
        Object[] objArr;
        int i7;
        nfd nfdVar2;
        Object next2;
        Object arrayList2;
        int i8;
        Object[] array;
        Object arrayList3;
        c9e c9eVar = (c9e) this.z;
        byte b = this.y;
        boolean z = this.D;
        int i9 = this.B;
        int i10 = this.A;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            int i11 = i10 <= 1024 ? i10 : 1024;
            i = i9 - i10;
            Iterator it3 = this.C;
            if (i >= 0) {
                arrayList = new ArrayList(i11);
                i4 = i11;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i5 > 0) {
                        i5--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i10) {
                            this.z = c9eVar;
                            this.u = arrayList;
                            this.v = it2;
                            this.w = i4;
                            this.x = i;
                            this.y = (byte) 1;
                            c9eVar.d(this, arrayList);
                            return jc3Var;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.z = null;
                    this.u = null;
                    this.v = null;
                    this.w = i4;
                    this.x = i;
                    this.y = (byte) 2;
                    c9eVar.d(this, arrayList);
                    return jc3Var;
                }
            } else {
                nfd nfdVar3 = new nfd(0, new Object[i11]);
                i2 = i11;
                i3 = i;
                it = it3;
                nfdVar = nfdVar3;
                while (true) {
                    i6 = nfdVar.t;
                    objArr = nfdVar.q;
                    if (it.hasNext()) {
                        i7 = i2;
                        nfdVar2 = nfdVar;
                        break;
                    }
                    next2 = it.next();
                    if (nfdVar.b() != i6) {
                        ds.r("ring buffer is full");
                        return null;
                    }
                    int i12 = nfdVar.u;
                    int i13 = nfdVar.v;
                    objArr[(i12 + i13) % i6] = next2;
                    nfdVar.v = i13 + 1;
                    if (nfdVar.b() != i6) {
                        if (nfdVar.v < i10) {
                            if (z) {
                                arrayList2 = nfdVar;
                            } else {
                                arrayList2 = new ArrayList(nfdVar);
                            }
                            this.z = c9eVar;
                            this.u = nfdVar;
                            this.v = it;
                            this.w = i2;
                            this.x = i3;
                            this.y = (byte) 3;
                            c9eVar.d(this, arrayList2);
                            return jc3Var;
                        }
                        i8 = i6 + (i6 >> 1) + 1;
                        if (i8 > i10) {
                            i8 = i10;
                        }
                        if (nfdVar.u == 0) {
                            array = Arrays.copyOf(objArr, i8);
                        } else {
                            array = nfdVar.toArray(new Object[i8]);
                        }
                        nfdVar = new nfd(nfdVar.v, array);
                    }
                }
                if (nfdVar2.v > i9) {
                    if (z) {
                        arrayList3 = nfdVar2;
                    } else {
                        arrayList3 = new ArrayList(nfdVar2);
                    }
                    this.z = c9eVar;
                    this.u = nfdVar2;
                    this.v = null;
                    this.w = i7;
                    this.x = i3;
                    this.y = (byte) 4;
                    c9eVar.d(this, arrayList3);
                    return jc3Var;
                }
                if (!nfdVar2.isEmpty()) {
                    this.z = null;
                    this.u = null;
                    this.v = null;
                    this.w = i7;
                    this.x = i3;
                    this.y = (byte) 5;
                    c9eVar.d(this, nfdVar2);
                    return jc3Var;
                }
            }
        } else if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    i3 = this.x;
                    i2 = this.w;
                    it = this.v;
                    nfdVar = (nfd) this.u;
                    d26.N(obj);
                    nfdVar.d(i9);
                    while (true) {
                        i6 = nfdVar.t;
                        objArr = nfdVar.q;
                        if (it.hasNext()) {
                            i7 = i2;
                            nfdVar2 = nfdVar;
                            break;
                        }
                        next2 = it.next();
                        if (nfdVar.b() != i6) {
                            ds.r("ring buffer is full");
                            return null;
                        }
                        int i14 = nfdVar.u;
                        int i15 = nfdVar.v;
                        objArr[(i14 + i15) % i6] = next2;
                        nfdVar.v = i15 + 1;
                        if (nfdVar.b() != i6) {
                            if (nfdVar.v < i10) {
                                if (z) {
                                    arrayList2 = nfdVar;
                                } else {
                                    arrayList2 = new ArrayList(nfdVar);
                                }
                                this.z = c9eVar;
                                this.u = nfdVar;
                                this.v = it;
                                this.w = i2;
                                this.x = i3;
                                this.y = (byte) 3;
                                c9eVar.d(this, arrayList2);
                                return jc3Var;
                            }
                            i8 = i6 + (i6 >> 1) + 1;
                            if (i8 > i10) {
                                i8 = i10;
                            }
                            if (nfdVar.u == 0) {
                                array = Arrays.copyOf(objArr, i8);
                            } else {
                                array = nfdVar.toArray(new Object[i8]);
                            }
                            nfdVar = new nfd(nfdVar.v, array);
                        }
                    }
                } else if (b == 4) {
                    i3 = this.x;
                    i7 = this.w;
                    nfdVar2 = (nfd) this.u;
                    d26.N(obj);
                    nfdVar2.d(i9);
                } else {
                    if (b != 5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                if (nfdVar2.v > i9) {
                    if (z) {
                        arrayList3 = nfdVar2;
                    } else {
                        arrayList3 = new ArrayList(nfdVar2);
                    }
                    this.z = c9eVar;
                    this.u = nfdVar2;
                    this.v = null;
                    this.w = i7;
                    this.x = i3;
                    this.y = (byte) 4;
                    c9eVar.d(this, arrayList3);
                    return jc3Var;
                }
                if (!nfdVar2.isEmpty()) {
                    this.z = null;
                    this.u = null;
                    this.v = null;
                    this.w = i7;
                    this.x = i3;
                    this.y = (byte) 5;
                    c9eVar.d(this, nfdVar2);
                    return jc3Var;
                }
            }
            d26.N(obj);
        } else {
            i5 = this.x;
            i4 = this.w;
            it2 = this.v;
            arrayList = (ArrayList) this.u;
            d26.N(obj);
            if (z) {
                arrayList.clear();
            } else {
                arrayList = new ArrayList(i10);
            }
            i = i5;
            while (it2.hasNext()) {
                next = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i10) {
                        this.z = c9eVar;
                        this.u = arrayList;
                        this.v = it2;
                        this.w = i4;
                        this.x = i;
                        this.y = (byte) 1;
                        c9eVar.d(this, arrayList);
                        return jc3Var;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.z = null;
                this.u = null;
                this.v = null;
                this.w = i4;
                this.x = i;
                this.y = (byte) 2;
                c9eVar.d(this, arrayList);
                return jc3Var;
            }
        }
        return woi.a;
    }
}
