package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m8e {
    public static final Comparator[] a;
    public static final lnd b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new s7(new s7(i == 0 ? pk5.v : pk5.u, (byte) 26), (byte) 27);
            i++;
        }
        a = comparatorArr;
        b = new lnd((byte) 3);
    }

    public static final void a(d8e d8eVar, ArrayList arrayList, j0 j0Var, z zVar, a3a a3aVar) {
        w7e w7eVar = d8eVar.d;
        Object objG = w7eVar.q.g(i8e.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) zVar.j(d8eVar)).booleanValue()) && ((Boolean) j0Var.j(d8eVar)).booleanValue()) {
            arrayList.add(d8eVar);
        }
        if (zBooleanValue) {
            a3aVar.j(d8eVar.f, b(d8eVar, j0Var, zVar, d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0)));
            return;
        }
        List listI = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            a((d8e) listI.get(i), arrayList, j0Var, zVar, a3aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    public static final ArrayList b(d8e d8eVar, j0 j0Var, z zVar, List list) {
        int i;
        a3a a3aVar = q47.a;
        a3a a3aVar2 = new a3a();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a((d8e) list.get(i2), arrayList, j0Var, zVar, a3aVar2);
        }
        int i3 = 1;
        char c = d8eVar.c.S == eh7.t ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i4 = 0;
            while (true) {
                d8e d8eVar2 = (d8e) arrayList.get(i4);
                if (i4 == 0) {
                    i = i3;
                    arrayList2.add(new k3b(d8eVar2.h(), bn1.R(d8eVar2)));
                    break;
                }
                float f = d8eVar2.h().b;
                float f2 = d8eVar2.h().d;
                int i5 = f >= f2 ? i3 : 0;
                int size3 = arrayList2.size() - i3;
                if (size3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        b1d b1dVar = (b1d) ((k3b) arrayList2.get(i6)).q;
                        float f3 = b1dVar.b;
                        i = i3;
                        float f4 = b1dVar.d;
                        int i7 = f3 >= f4 ? i : 0;
                        if (i5 == 0 && i7 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i6, new k3b(new b1d(Math.max(b1dVar.a, 0.0f), Math.max(b1dVar.b, f), Math.min(b1dVar.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((k3b) arrayList2.get(i6)).t));
                            ((List) ((k3b) arrayList2.get(i6)).t).add(d8eVar2);
                            break;
                        }
                        if (i6 != size3) {
                            i6++;
                            i3 = i;
                        }
                    }
                } else {
                    i = i3;
                }
                arrayList2.add(new k3b(d8eVar2.h(), bn1.R(d8eVar2)));
                break;
                if (i4 == size2) {
                    break;
                }
                i4++;
                i3 = i;
            }
        }
        ul2.w0(arrayList2, pk5.w);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i8 = 0; i8 < size4; i8++) {
            k3b k3bVar = (k3b) arrayList2.get(i8);
            ul2.w0((List) k3bVar.t, comparator);
            arrayList3.addAll((Collection) k3bVar.t);
        }
        ul2.w0(arrayList3, new jt((byte) 3));
        int size5 = 0;
        while (size5 <= arrayList3.size() - 1) {
            List list2 = (List) a3aVar2.b(((d8e) arrayList3.get(size5)).f);
            if (list2 != null) {
                if (((Boolean) zVar.j(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
