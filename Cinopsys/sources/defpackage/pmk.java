package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pmk extends AbstractMap {
    public static final uoa x = new uoa((byte) 15);
    public final Object[] q;
    public final int[] t;
    public final omk u;
    public Integer v;
    public String w;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.AbstractMap, pmk] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public pmk(pmk pmkVar, pmk pmkVar2) {
        Object obj;
        Object[] objArr;
        pmk abstractMap = new AbstractMap();
        abstractMap.u = new omk(abstractMap, -1);
        abstractMap.v = null;
        abstractMap.w = null;
        int size = pmkVar2.size() + pmkVar.size();
        int i = pmkVar.t[pmkVar.size()] + pmkVar2.t[pmkVar2.size()];
        int i2 = size + 1;
        Object[] objArr2 = new Object[i];
        int[] iArr = new int[i2];
        int i3 = 0;
        iArr[0] = size;
        Map.Entry entryC = pmkVar.c(0);
        Map.Entry entryC2 = pmkVar2.c(0);
        int i4 = 0;
        int i5 = 0;
        int iA = size;
        int i6 = 0;
        while (true) {
            if (entryC == null && entryC2 == null) {
                break;
            }
            i6++;
            if (entryC != null) {
                if (entryC2 != null) {
                    int iCompareTo = ((String) entryC.getKey()).compareTo((String) entryC2.getKey());
                    if (iCompareTo == 0) {
                        int i7 = i4 + 1;
                        int i8 = i5 + 1;
                        objArr2[i6] = new AbstractMap.SimpleImmutableEntry((String) entryC.getKey(), new omk(abstractMap, i6));
                        omk omkVar = (omk) entryC.getValue();
                        omk omkVar2 = (omk) entryC2.getValue();
                        int i9 = 0;
                        int i10 = 0;
                        abstractMap = abstractMap;
                        while (true) {
                            int iD = omkVar.d();
                            pmk pmkVar3 = omkVar.t;
                            if (i9 >= iD - omkVar.b() && i10 >= omkVar2.d() - omkVar2.b()) {
                                break;
                            }
                            int iCompare = i9 == omkVar.d() - omkVar.b() ? 1 : i10 == omkVar2.d() - omkVar2.b() ? -1 : 0;
                            if (iCompare == 0) {
                                uoa uoaVar = qmk.b;
                                iCompare = qmk.b.compare(pmkVar3.q[omkVar.b() + i9], omkVar2.t.q[omkVar2.b() + i10]);
                            }
                            if (iCompare < 0) {
                                i9++;
                                obj = pmkVar3.q[omkVar.b() + i9];
                            } else {
                                int i11 = i10 + 1;
                                Object obj2 = omkVar2.t.q[omkVar2.b() + i10];
                                if (iCompare == 0) {
                                    i10 = i11;
                                    obj = obj2;
                                    i9++;
                                } else {
                                    i10 = i11;
                                    obj = obj2;
                                    i9 = i9;
                                }
                            }
                            objArr2[iA] = obj;
                            abstractMap = this;
                            iA++;
                        }
                        iArr[i6] = iA;
                        entryC = pmkVar.c(i8);
                        entryC2 = pmkVar2.c(i7);
                        i5 = i8;
                        i4 = i7;
                        i3 = 0;
                    } else {
                        if (iCompareTo < 0) {
                        }
                        i3 = 0;
                        abstractMap = this;
                    }
                }
                i5++;
                iA = a(entryC, i6, iA, objArr2, iArr);
                entryC = pmkVar.c(i5);
                i3 = 0;
                abstractMap = this;
            }
            Map.Entry entry = entryC;
            i4++;
            int iA2 = a(entryC2, i6, iA, objArr2, iArr);
            entryC2 = pmkVar2.c(i4);
            iA = iA2;
            entryC = entry;
            i3 = 0;
            abstractMap = this;
        }
        int i12 = iArr[i3];
        int i13 = i12 - i6;
        if (i13 != 0) {
            for (int i14 = i3; i14 <= i6; i14++) {
                iArr[i14] = iArr[i14] - i13;
            }
            int i15 = iArr[i6];
            int i16 = i15 - i6;
            if (b(i, i15)) {
                objArr = new Object[i15];
                System.arraycopy(objArr2, i3, objArr, i3, i6);
            } else {
                objArr = objArr2;
            }
            System.arraycopy(objArr2, i12, objArr, i6, i16);
            objArr2 = objArr;
        }
        abstractMap.q = objArr2;
        int i17 = iArr[i3] + 1;
        abstractMap.t = b(i2, i17) ? Arrays.copyOf(iArr, i17) : iArr;
    }

    public static boolean b(int i, int i2) {
        return i > 16 && i * 9 > i2 * 10;
    }

    public final int a(Map.Entry entry, int i, int i2, Object[] objArr, int[] iArr) {
        omk omkVar = (omk) entry.getValue();
        int iD = omkVar.d() - omkVar.b();
        System.arraycopy(omkVar.t.q, omkVar.b(), objArr, i2, iD);
        objArr[i] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new omk(this, i));
        int i3 = i2 + iD;
        iArr[i + 1] = i3;
        return i3;
    }

    public final Map.Entry c(int i) {
        if (i < this.t[0]) {
            return (Map.Entry) this.q[i];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Integer numValueOf = this.v;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(super.hashCode());
            this.v = numValueOf;
        }
        return numValueOf.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        String str = this.w;
        if (str != null) {
            return str;
        }
        String string = super.toString();
        this.w = string;
        return string;
    }

    public pmk() {
        List list = Collections.EMPTY_LIST;
        this.u = new omk(this, -1);
        this.v = null;
        this.w = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.q = b(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.t = iArr;
                return;
            } else {
                it2.next().getClass();
                w46.o();
                throw null;
            }
        }
        it.next().getClass();
        w46.o();
        throw null;
    }
}
